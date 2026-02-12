import java.util.Scanner;

public class Opgave1 {
	double balance = 10000;
	String accountName;

	void main(){
		Scanner scanner = new Scanner(System.in);
		accountName = "Magnus Gunleiksrud";

		System.out.println("Type amount to deposit: ");
		deposit(scanner.nextDouble());

		System.out.println("Type amount to withdraw: ");
		withdraw(scanner.nextDouble());

		printBalance();
	}

	void deposit(double amount){
		balance += amount;
	}

	void withdraw(double amount){
		balance -= amount;
	}

	void printBalance(){
		System.out.println("Account name: " + accountName);
		System.out.println("Account balance: " + balance);
	}
}

