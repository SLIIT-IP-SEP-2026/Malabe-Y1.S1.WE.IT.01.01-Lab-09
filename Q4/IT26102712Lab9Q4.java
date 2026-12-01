import java.util.Scanner;
public class IT26102712Lab9Q4{
	public static void main (String[] args){
		int i;
		Scanner input=new Scanner(System.in);
	String[] name=new String[5];
	double[] examMarks=new double[5];
	double[] assignMarks=new double[5];
	double[] finalMarks=new double[5];
	char[] grade=new char[5];
		for(i=0;i<5;i++){
			System.out.print("Enter Name of Student "+(i+1)+": ");
				name[i]=input.next();
			System.out.print("Enter Assignment Mark (out of 100) for "+name[i]+":");
				assignMarks[i]=input.nextDouble();
			System.out.print("Enter Exam Paper Mark (out of 100) for "+name[i]+":");
				examMarks[i]=input.nextDouble();
				
			finalMarks[i]=calcFinalMark(examMarks[i],assignMarks[i]);
			grade[i]=finalGrades(finalMarks[i]);
		}
		System.out.println();
		System.out.println("Name\t\t\t\tFinal Mark\t\t\t\tGrade");
		for(i=0;i<5;i++){
			printDetails(name[i],finalMarks[i],grade[i]);
		}
	}
	public static double calcFinalMark(double examMarks,double assignMarks){
		return ((examMarks*((double)70/100))+(assignMarks*((double)30/100)));
	}
	public static char finalGrades(double finalMarks){
		char grade;
		if (finalMarks>=75){
			grade='A';
		}else if(finalMarks<75 && finalMarks>=60){
			grade='B';
		}else if(finalMarks<60 && finalMarks>=50){
			grade='C';
		}else {
			grade='F';
		}
		return grade;
	}
	public static void printDetails(String name,double finalMarks,char grade){
		System.out.println(name+"\t\t\t\t"+finalMarks+"\t\t\t\t"+grade);
		
	}
}