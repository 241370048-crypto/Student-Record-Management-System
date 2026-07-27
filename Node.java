public class Node{
	String name;
	int marks;
	String department;
	String address;
	String phoneNumber;
	String gender;
	int rollNo;
	char section;
	Node left;
	Node right;
	int height;
	Node(String name,int marks,String department, String address, String phoneNumber,String gender,int rollNo,char section){
		this.name= name;
		this.marks= marks;
		this.department=department;
		this.address=address;
		this.phoneNumber=phoneNumber;
		this.gender=gender;
		this.rollNo=rollNo;
		this.section=section;
		this.left=null;
		this.right=null;
		this.height=1;
	}//Node

}//class