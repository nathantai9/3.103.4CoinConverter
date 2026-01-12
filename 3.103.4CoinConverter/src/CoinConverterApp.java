import java.util.Scanner;
public class CoinConverterApp {

  public static String convertCoins(double amount) {
    int dollars = (int) amount;
    int cents = (int) Math.round((amount - dollars) * 100);
    int quarters = cents / 25;
    cents = cents % 25;
    int dimes = cents / 10;
    cents = cents % 10;
    int nickels = cents / 5;
    cents = cents % 5;
    int pennies = cents;
    return dollars + " dollars, " + quarters + " quarters, " + dimes + " dimes, " + nickels + " nickels, " + pennies + " pennies";
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the amount to convert to coins in dollars and cents (for example, 3.14): ");
    double amount = scanner.nextDouble();
    String result = convertCoins(amount);
    System.out.println(result);
    scanner.close();
  }
}