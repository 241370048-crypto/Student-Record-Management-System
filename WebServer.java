
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class WebServer {
    private static final int PORT = 8765;
    private static final String RECORD_FILE = "record.txt";
    private static Recordmanagement rm = new Recordmanagement();

    public static void main(String[] args) throws Exception {
        loadRecords();
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        server.createContext("/api/students", WebServer::students);
        server.createContext("/api/search", WebServer::search);
        server.createContext("/api/hash-search", WebServer::hashSearch);
        server.createContext("/api/lowest", WebServer::lowest);
        server.createContext("/api/range", WebServer::range);
        server.createContext("/api/successor", WebServer::successor);
        server.createContext("/api/stats", WebServer::stats);
        server.createContext("/api/advanced", WebServer::advanced);
        server.createContext("/api/student", WebServer::studentById);
        server.createContext("/", WebServer::staticFiles);
        server.setExecutor(null);
        server.start();
        System.out.println("Student Record Management System running at http://localhost:" + PORT);
    }

    private static void loadRecords() {
        Path p = Paths.get(RECORD_FILE);
        if (!Files.exists(p)) return;
        try (BufferedReader reader = Files.newBufferedReader(p)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] d = line.split(",", -1);
                if (d.length < 8) continue;
                try {
                    rm.insert(d[0], Integer.parseInt(d[1]), d[2], d[3], d[4], d[5], Integer.parseInt(d[6]), d[7].charAt(0));
                } catch (Exception ignored) {}
            }
        } catch (IOException e) {
            System.err.println("Could not load record.txt: " + e.getMessage());
        }
    }

    private static void students(HttpExchange ex) throws IOException {
        if ("GET".equalsIgnoreCase(ex.getRequestMethod())) {
            sendJson(ex, 200, studentsJson(collectAll()));
            return;
        }
        if ("POST".equalsIgnoreCase(ex.getRequestMethod())) {
            Map<String,String> p = params(ex);
            String name=p.getOrDefault("name","").trim();
            String dept=p.getOrDefault("department","").trim();
            String address=p.getOrDefault("address","").trim();
            String phone=p.getOrDefault("phoneNumber","").trim();
            String gender=p.getOrDefault("gender","").trim();
            int marks=parseInt(p.get("marks"),-1);
            if(name.isEmpty() || dept.isEmpty() || marks<450 || marks>1100) {
                sendJson(ex,400,"{\"error\":\"Name, department and valid marks (450-1100) are required.\"}");
                return;
            }
            char section = sectionFor(dept);
            int roll = rm.insert(name,marks,dept,address,phone,gender,0,section);
            saveRecords();
            Node n = rm.searchUsingHashTable(roll);
            sendJson(ex,200,"{\"message\":\"Student added successfully\",\"student\":"+nodeJson(n)+"}");
            return;
        }
        if ("DELETE".equalsIgnoreCase(ex.getRequestMethod())) {
            Map<String,String> p=params(ex);
            int roll=parseInt(p.get("rollNo"),-1);
            Node n=rm.searchRec(rm.root,roll);
            if(n==null){ sendJson(ex,404,"{\"error\":\"Student not found\"}"); return; }
            rm.deleteRecord(roll); saveRecords();
            sendJson(ex,200,"{\"message\":\"Student deleted successfully\"}");
            return;
        }
        methodNotAllowed(ex);
    }

    private static void studentById(HttpExchange ex) throws IOException {
        Map<String,String> p=params(ex);
        int roll=parseInt(p.get("rollNo"),-1);
        Node n=rm.searchRec(rm.root,roll);
        if(n==null){sendJson(ex,404,"{\"error\":\"Student not found\"}");return;}
        if("GET".equalsIgnoreCase(ex.getRequestMethod())) {sendJson(ex,200,nodeJson(n));return;}
        if("PUT".equalsIgnoreCase(ex.getRequestMethod())) {
            String body=readBody(ex);
            Map<String,String> b=parseForm(body);
            if(b.containsKey("name")) n.name=b.get("name");
            if(b.containsKey("marks")) n.marks=parseInt(b.get("marks"),n.marks);
            if(b.containsKey("department")) n.department=b.get("department");
            if(b.containsKey("address")) n.address=b.get("address");
            if(b.containsKey("phoneNumber")) n.phoneNumber=b.get("phoneNumber");
            if(b.containsKey("gender")) n.gender=b.get("gender");
            if(b.containsKey("section") && !b.get("section").isEmpty()) n.section=b.get("section").charAt(0);
            saveRecords();
            sendJson(ex,200,"{\"message\":\"Student updated successfully\",\"student\":"+nodeJson(n)+"}");
            return;
        }
        methodNotAllowed(ex);
    }

    private static void search(HttpExchange ex) throws IOException {
        int roll=parseInt(params(ex).get("rollNo"),-1);
        Node n=rm.searchRec(rm.root,roll);
        sendJson(ex,200,n==null?"null":nodeJson(n));
    }

    private static void hashSearch(HttpExchange ex) throws IOException {
        int roll=parseInt(params(ex).get("rollNo"),-1);
        Node n=rm.searchUsingHashTable(roll);
        sendJson(ex,200,n==null?"null":nodeJson(n));
    }

    private static void lowest(HttpExchange ex) throws IOException {
        Node n=rm.findLowestMarksStudent();
        sendJson(ex,200,n==null?"null":nodeJson(n));
    }

    private static void range(HttpExchange ex) throws IOException {
        Map<String,String> p=params(ex);
        int min=parseInt(p.get("min"),0), max=parseInt(p.get("max"),1100);
        List<Node> out=new ArrayList<>();
        collectRange(rm.root,min,max,out);
        sendJson(ex,200,studentsJson(out));
    }

    private static void successor(HttpExchange ex) throws IOException {
        int roll=parseInt(params(ex).get("rollNo"),-1);
        Node n=rm.findSuccessor(roll);
        sendJson(ex,200,n==null?"null":nodeJson(n));
    }

    private static void stats(HttpExchange ex) throws IOException {
        ArrayList<Node> list=collectAll();
        int total=list.size(), leaf=rm.countLeafNodes();
        long sum=0; int highest=-1, lowest=Integer.MAX_VALUE;
        Map<String,Integer> depts=new LinkedHashMap<>();
        for(Node n:list){sum+=n.marks;highest=Math.max(highest,n.marks);lowest=Math.min(lowest,n.marks);depts.put(n.department,depts.getOrDefault(n.department,0)+1);}
        double avg=total==0?0:(double)sum/total;
        double load=Recordmanagement.calculateLoadFactor(rm.studentMap, Math.max(16, rm.studentMap.size()));
        String json="{\"total\":"+total+",\"average\":"+round(avg)+",\"highest\":"+Math.max(0,highest)+",\"lowest\":"+Math.max(0,lowest)+",\"leafNodes\":"+leaf+",\"avlBalanced\":"+rm.checkAVLBalance()+",\"loadFactor\":"+round(load)+",\"departments\":"+mapJson(depts)+"}";
        sendJson(ex,200,json);
    }

    private static void advanced(HttpExchange ex) throws IOException {
        Map<String,String> p=params(ex);
        String op=p.getOrDefault("op","");
        ArrayList<Node> list=collectAll();
        switch(op){
            case "bubble":
                Recordmanagement.bubbleSortByMarks(list);
                sendJson(ex,200,studentsJson(list)); return;
            case "top5":
                list.sort((a,b)->Integer.compare(b.marks,a.marks));
                sendJson(ex,200,studentsJson(list.subList(0,Math.min(5,list.size())))); return;
            case "duplicate":
                int roll=parseInt(p.get("rollNo"),-1);
                sendJson(ex,200,"{\"duplicate\":"+rm.isDuplicateRollNumber(rm.root,roll)+"}"); return;
            case "quick":
                if(!list.isEmpty()) rm.quickSort(list,0,list.size()-1);
                sendJson(ex,200,studentsJson(list)); return;
            case "loadFactor":
                int cap=parseInt(p.get("capacity"),16);
                sendJson(ex,200,"{\"loadFactor\":"+round(Recordmanagement.calculateLoadFactor(rm.studentMap,cap))+"}"); return;
            case "copyList":
                Node[] arr=Recordmanagement.copyListToArray(new LinkedList<>(list));
                sendJson(ex,200,studentsJson(Arrays.asList(arr))); return;
            case "mergeLists":
                LinkedList<Node> a=new LinkedList<>(), b=new LinkedList<>();
                for(int i=0;i<list.size();i++) (i%2==0?a:b).add(list.get(i));
                sendJson(ex,200,studentsJson(Recordmanagement.mergeLists(a,b))); return;
            case "reverseList":
                LinkedList<Node> rev=new LinkedList<>(list);
                Recordmanagement.reverseStudentList(rev);
                sendJson(ex,200,studentsJson(rev)); return;
            case "linearProbing":
                int size=Math.max(5,parseInt(p.get("size"),10));
                int value=parseInt(p.get("value"),0);
                int[] table=new int[size]; Arrays.fill(table,-1);
                for(Node n:list) rm.collisionHandlingLinearProbing(table,size,n.rollNo);
                rm.collisionHandlingLinearProbing(table,size,value);
                sendJson(ex,200,intArrayJson(table)); return;
            case "maxHeap":
                int[] heap=new int[list.size()];
                for(int i=0;i<list.size();i++) heap[i]=list.get(i).marks;
                rm.buildMaxHeap(heap,heap.length);
                sendJson(ex,200,intArrayJson(heap)); return;
            case "extractTopper":
                int[] hp=new int[list.size()];
                for(int i=0;i<list.size();i++) hp[i]=list.get(i).marks;
                rm.buildMaxHeap(hp,hp.length); int[] sz={hp.length};
                int topper=rm.extractTopper(hp,sz);
                sendJson(ex,200,"{\"topper\":"+topper+",\"remaining\":"+intArrayJson(Arrays.copyOf(hp,sz[0]))+"}"); return;
            case "leafNodes":
                sendJson(ex,200,"{\"leafNodes\":"+rm.countLeafNodes()+"}"); return;
            case "complete":
                sendJson(ex,200,"{\"complete\":"+rm.isComplete()+"}"); return;
            case "levelOrder":
                List<Node> level=new ArrayList<>(); levelOrder(rm.root,level);
                sendJson(ex,200,studentsJson(level)); return;
            case "avlBalance":
                sendJson(ex,200,"{\"balanced\":"+rm.checkAVLBalance()+"}"); return;
            case "partition":
                if(list.size()>1){int pivot=rm.partition(list,0,list.size()-1); sendJson(ex,200,"{\"pivotIndex\":"+pivot+",\"records\":"+studentsJson(list)+"}");}
                else sendJson(ex,200,"{\"pivotIndex\":0,\"records\":"+studentsJson(list)+"}");
                return;
            default: sendJson(ex,400,"{\"error\":\"Unknown operation\"}");
        }
    }

    private static void staticFiles(HttpExchange ex) throws IOException {
        String path=URLDecoder.decode(ex.getRequestURI().getPath(),StandardCharsets.UTF_8);
        if(path.equals("/")) path="/index.html";
        if(path.contains("..")){sendText(ex,403,"Forbidden","text/plain");return;}
        Path file=Paths.get("frontend",path.substring(1));
        if(!Files.exists(file)||Files.isDirectory(file)){sendText(ex,404,"Not found","text/plain");return;}
        String type=contentType(file.toString());
        byte[] data=Files.readAllBytes(file);
        ex.getResponseHeaders().set("Content-Type",type);
        ex.sendResponseHeaders(200,data.length);
        try(OutputStream os=ex.getResponseBody()){os.write(data);}
    }

    private static ArrayList<Node> collectAll(){ArrayList<Node> l=new ArrayList<>(); collectInorder(rm.root,l); return l;}
    private static void collectInorder(Node n,List<Node> l){if(n==null)return;collectInorder(n.left,l);l.add(n);collectInorder(n.right,l);}
    private static void collectRange(Node n,int min,int max,List<Node> l){if(n==null)return;if(n.marks>=min&&n.marks<=max)l.add(n);collectRange(n.left,min,max,l);collectRange(n.right,min,max,l);}
    private static void levelOrder(Node root,List<Node> out){if(root==null)return;Queue<Node> q=new LinkedList<>();q.add(root);while(!q.isEmpty()){Node n=q.poll();out.add(n);if(n.left!=null)q.add(n.left);if(n.right!=null)q.add(n.right);}}
    private static String studentsJson(List<Node> l){StringBuilder sb=new StringBuilder("[");for(int i=0;i<l.size();i++){if(i>0)sb.append(",");sb.append(nodeJson(l.get(i)));}return sb.append("]").toString();}
    private static String nodeJson(Node n){if(n==null)return"null";return "{\"name\":\""+esc(n.name)+"\",\"marks\":"+n.marks+",\"department\":\""+esc(n.department)+"\",\"address\":\""+esc(n.address)+"\",\"phoneNumber\":\""+esc(n.phoneNumber)+"\",\"gender\":\""+esc(n.gender)+"\",\"rollNo\":"+n.rollNo+",\"section\":\""+esc(String.valueOf(n.section))+"\"}";}
    private static String mapJson(Map<String,Integer> m){StringBuilder s=new StringBuilder("{");int i=0;for(Map.Entry<String,Integer> e:m.entrySet()){if(i++>0)s.append(",");s.append("\"").append(esc(e.getKey())).append("\":").append(e.getValue());}return s.append("}").toString();}
    private static String intArrayJson(int[] a){StringBuilder s=new StringBuilder("[");for(int i=0;i<a.length;i++){if(i>0)s.append(",");s.append(a[i]);}return s.append("]").toString();}
    private static String esc(String s){if(s==null)return"";return s.replace("\\","\\\\").replace("\"","\\\"").replace("\r","\\r").replace("\n","\\n");}
    private static String round(double d){return String.format(Locale.US,"%.3f",d);}
    private static char sectionFor(String d){if(d.equalsIgnoreCase("Medical"))return'A';if(d.equalsIgnoreCase("Engineering"))return'B';if(d.equalsIgnoreCase("ICS"))return'C';return'D';}
    private static int parseInt(String s,int def){try{return Integer.parseInt(s);}catch(Exception e){return def;}}
    private static Map<String,String> params(HttpExchange ex)throws IOException{
        String q=ex.getRequestURI().getRawQuery();
        if("POST".equalsIgnoreCase(ex.getRequestMethod())||"PUT".equalsIgnoreCase(ex.getRequestMethod())) q=readBody(ex);
        return parseForm(q);
    }
    private static Map<String,String> parseForm(String q){
        Map<String,String> m=new LinkedHashMap<>();if(q==null)return m;
        for(String part:q.split("&")){if(part.isEmpty())continue;String[] kv=part.split("=",2);String k=URLDecoder.decode(kv[0],StandardCharsets.UTF_8);String v=kv.length>1?URLDecoder.decode(kv[1],StandardCharsets.UTF_8):"";m.put(k,v);}return m;
    }
    private static String readBody(HttpExchange ex)throws IOException{return new String(ex.getRequestBody().readAllBytes(),StandardCharsets.UTF_8);}
    private static void saveRecords(){
        try(BufferedWriter w=Files.newBufferedWriter(Paths.get(RECORD_FILE))){
            for(Node n:collectAll()) w.write(n.name+","+n.marks+","+n.department+","+n.address+","+n.phoneNumber+","+n.gender+","+n.rollNo+","+n.section+"\n");
        }catch(IOException e){System.err.println("Save failed: "+e.getMessage());}
    }
    private static void sendJson(HttpExchange ex,int code,String json)throws IOException{ex.getResponseHeaders().set("Content-Type","application/json; charset=UTF-8");ex.getResponseHeaders().set("Access-Control-Allow-Origin","*");byte[] b=json.getBytes(StandardCharsets.UTF_8);ex.sendResponseHeaders(code,b.length);try(OutputStream os=ex.getResponseBody()){os.write(b);}}
    private static void sendText(HttpExchange ex,int code,String body,String type)throws IOException{ex.getResponseHeaders().set("Content-Type",type+"; charset=UTF-8");byte[] b=body.getBytes(StandardCharsets.UTF_8);ex.sendResponseHeaders(code,b.length);try(OutputStream os=ex.getResponseBody()){os.write(b);}}
    private static void methodNotAllowed(HttpExchange ex)throws IOException{sendJson(ex,405,"{\"error\":\"Method not allowed\"}");}
    private static String contentType(String p){if(p.endsWith(".html"))return"text/html; charset=UTF-8";if(p.endsWith(".css"))return"text/css; charset=UTF-8";if(p.endsWith(".js"))return"application/javascript; charset=UTF-8";if(p.endsWith(".svg"))return"image/svg+xml";if(p.endsWith(".png"))return"image/png";if(p.endsWith(".jpg")||p.endsWith(".jpeg"))return"image/jpeg";return"application/octet-stream";}
}
