package review1;
import java.util.Scanner;
public class Review_24_12_2026 {
	public static void main (String [] args) {
		Scanner scanner = new Scanner (System.in);
		int age;
		String name;
		double mathScore;
		double englishScore;
		double GPA;
		boolean learnJava;
		System.out.print("Enter your age :");
		age=scanner.nextInt();
		scanner.nextLine();
		System.out.print("Enter your Name :");
		name=scanner.nextLine();
		System.out.print("Enter your math Score :");
		mathScore=scanner.nextDouble();
		System.out.print("Enter your english Score :");
		englishScore=scanner.nextDouble();
		GPA = (mathScore+englishScore)/2;
		System.out.print("Do you learn java (true/false) :");
		learnJava=scanner.nextBoolean();
		scanner.close();
		System.out.printf("your name is:%s\nyour age is:%d\nyour GPA is:%.2f point\nyou learn java:%b",name,age,GPA,learnJava);
		
	}

}
