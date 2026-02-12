import java.util.Scanner;

public class Opgave3 {

	void main(){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Skriv basispris uden moms: ");
		double price = scanner.nextDouble();
		double discountPercent;
		System.out.println("Er du student eller senior? (skriv student, senior, eller nej)");
		String input = scanner.next();
		switch (input){
			case "student":
				discountPercent = 30;
				break;
			case "senior":
				discountPercent = 20;
				break;
			case "nej":
				discountPercent = 10;
				break;
			default:
				discountPercent = 0;
		}
		System.out.println("Pris uden moms: " + price + "kr");
		System.out.println("Pris med " + discountPercent + "% rabat: " + applyDiscount(price, discountPercent) + "kr");
		System.out.println("Total pris med moms: " + calculateFinalPrice(price, discountPercent) + "kr");
	}

	double applyDiscount(double price, double discountPercent){
		return price - (price * (discountPercent / 100));
	}

	double addTax(double price){
		return price * 1.25;
	}

	double calculateFinalPrice(double basePrice, double discount){
		double price = applyDiscount(basePrice, discount);
		price = addTax(price);
		return price;
	}

}
