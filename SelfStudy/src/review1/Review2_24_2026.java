package review1;
import java.util.Scanner;
public class Review2_24_2026 {
	public static void main (String [] args) {
		Scanner scanner = new Scanner (System.in);
		double radius;
		double height;
		double area;
		double volume;
		double diagonal;
		System.out.print("Enter the radius :");
		radius=scanner.nextDouble();
		System.out.print("Enter the height :");
		height=scanner.nextDouble();
		scanner.close();
		area=Math.PI*Math.pow(radius, 2);
		volume=area*height;
		diagonal=Math.sqrt(Math.pow(2*radius, 2)+Math.pow(height, 2));
		System.out.printf("area of bottom :%.2fcm2\nvolume of a cylinder :%.2fcm3\ndiagonal :%.2fcm",area,volume,diagonal);
		
	}

}
