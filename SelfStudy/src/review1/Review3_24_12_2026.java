package review1;
import java.util.Scanner;
import java.util.Random;
public class Review3_24_12_2026 {
	public static void main (String [] args) {
		Scanner scanner = new Scanner (System.in);
		Random random =new Random();
		String nameItem;
		double price;
		int quantity;
	
		System.out.print("Enter name of item :");
		nameItem= scanner.nextLine();
		System.out.print("Enter price of item :");
		price=scanner.nextDouble();
		System.out.print("Enter quantity of item :");
		quantity=scanner.nextInt();
		int discount = random.nextInt(5,31);
		double unitPrice = price*quantity;
		double discountAmount = unitPrice*(discount/100.0);
		double Amount = unitPrice-discountAmount;
		System.out.printf( "Name item: %s\nPrice: %.2f\nQuantity: %d\nSubtotal: %.2f\nDiscount (%d%%): -%.2f\nAmount: %.2f VND\n", nameItem, price, quantity, unitPrice, discount, discountAmount, Amount);
		scanner.close();
		
	}

}
