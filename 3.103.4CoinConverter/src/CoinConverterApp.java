import java.util.Scanner;
public class CoinConverterApp {

  public static String convertCoins(double amount, int dollars, int quarters, int dimes, int nickels, int pennies) {
    // TODO write code to determine how many dollars, quarters, dimes, nickels, and pennies.
    
    // If the ammount is 2.44, then it should return "2 dollars, 1 quarters, 1 dimes, 1 nickels, 4 pennies"
    // Your return statement should be `return dollars + "dollars, " + quarters + " quarters, " + dimes + " dimes, " + nickels + " nickels, " + pennies + " pennies";`
    return dollars + "dollars, " + quarters + " quarters, " + dimes + " dimes, " + nickels + " nickels, " + pennies + " pennies";
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the amount to convert to coins in dollars and cents (for example, 3.41): ");
    double amount = scanner.nextDouble();
    int dollars = (int) amount;
    int cents = (int) Math.round((amount - dollars) * 100); 
    int quarters = cents / 25;
    cents = cents % 25;
    int dimes = cents / 10;
    cents = cents % 10;
    int nickels = cents / 5;
    cents = cents % 5;
    int pennies = cents;
    String result = convertCoins(amount, dollars, quarters, dimes, nickels, pennies);
    System.out.println(result);
    scanner.close()
    // TODO Complete the main method using Scanner to collect keyboard input
    // TODO use the convertCoins method to perform the calculation

    // TODO print the result
  }
}