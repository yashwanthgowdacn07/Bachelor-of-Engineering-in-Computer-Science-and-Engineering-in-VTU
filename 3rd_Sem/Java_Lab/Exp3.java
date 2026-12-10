package OOPS;
import java.util.Scanner;

class Student{
	String usn;
	String name;
	String branch;
	String phone;
	
	Student(String usn,	String name, String branch,	String phone){
		this.usn=usn;
		this.name=name;
		this.branch=branch;
		this.phone=phone;
	}
	
	void display() {
		System.out.println(usn+"\t"+name+"\t"+branch+"\t"+phone);
	}
}

public class Exp3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number of Students: ");
		int n=sc.nextInt();
		Student[] student=new Student[n];
		for(int i=0;i<n;i++) {
			System.out.println("\nEnter details of Student"+(i+1));
			System.out.print("USN: ");
			String usn=sc.next();
			System.out.print("Name: ");
			String name=sc.next();
			System.out.print("Branch: ");
			String branch=sc.next();
			System.out.print("Phone: ");
			String phone=sc.next();
			
			student[i]=new Student(usn,name,branch,phone);
		}
		System.out.println("\nStudent Details");
		System.out.println("USN\tName\tBranch\tPhone");
		System.out.println("-----------------------------");
		for(int i=0;i<n;i++) {
			student[i].display();
		}
		sc.close();

	}

}
