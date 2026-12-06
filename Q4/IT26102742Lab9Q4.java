import java.util.Scanner;
public class IT26102742Lab9Q4{
	public static void main(String[] args){
		String Names[] = new String[5];
		double assignmentM[] = new double[5];
		double paperMark[] = new double[5]; 
		double finalM[] = new double[5];
		char grade[] = new char[5];
		Scanner input = new Scanner(System.in);
		for (int i = 0; i<5;i++){
			System.out.print("\nEnter Name of Student "+(i+1)+": ");
			Names[i] =  input.next();
			System.out.print("Enter Assignment Mark (out of 100) for "+Names[i]+": ");
			assignmentM[i] = input.nextDouble();
			System.out.print("Enter Exam Paper Mark (out of 100) for "+Names[i]+": ");
			paperMark[i] = input.nextDouble();
			finalM[i] = calcFinalMark(assignmentM[i],paperMark[i]);
			grade[i] = findGrades(finalM[i]);
		}
		printDetails(Names,finalM,grade);
	}
	public static double calcFinalMark(double mark1, double mark2){
	   return (mark1/100)*30 + (mark2/100)*70;
	}
	public static char findGrades(double finalMark){
		if (finalMark>=75){
			return 'A';
		}
		else if(finalMark<75 && finalMark>=60){
			return 'B';
		}
		else if(finalMark<60 && finalMark>=50){
			return 'C';
		}
		else{
			return 'F';
		}
	}
	public static void printDetails(String names[], double finalMark[], char Grade[]){
		System.out.println("\nName\t\tFinal Mark\tGrade");
		for (int j = 0; j<5;j++){
			System.out.println(names[j]+"\t\t"+finalMark[j]+"\t\t"+Grade[j]);
		}
	}
}