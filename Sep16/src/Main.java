/*WAP that demonstrate the following concepts :
- OOP, - Inheritence, - Should have 5 class (interrelated), Inheritence at least 2 classes, - Getter, Setter, Constructor in each class
- 3 custom methods, - should be based on real world example.
 */
import Models.*;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner takeInput = new Scanner(System.in);
//        Drinks
        Drinks pepsi = new Drinks("Pepsi");
        Drinks coke = new Drinks("Coke");
        Drinks dew = new Drinks("Dew");
        Drinks sprite = new Drinks("Sprite");
        System.out.println(" - " + pepsi.drinks + " - " + coke.drinks + " - " + dew.drinks + " - " + sprite.drinks);
        System.out.println("Enter a drink from above : ");
        String drinkInput = takeInput.nextLine();
        if (drinkInput.equalsIgnoreCase(pepsi.drinks) || drinkInput.equalsIgnoreCase(coke.drinks) || drinkInput.equalsIgnoreCase(dew.drinks) || drinkInput.equalsIgnoreCase(sprite.drinks)) {
            System.out.println("You ordered " + drinkInput);
        }else {
            System.out.println("The drink is not sold here.");
        }

//        Snacks
        Snacks fries = new Snacks("Fries");
        Snacks burger = new Snacks("Burger");
        Snacks pizza = new Snacks("Pizza");
        Snacks sausage = new Snacks("Sausage");
        System.out.println(" - " + fries.snacks + " - " + burger.snacks + " - " + pizza.snacks + " - " + sausage.snacks);
        System.out.println("Enter a snack from above : ");
        String snackInput = takeInput.nextLine();
        if(snackInput.equalsIgnoreCase(fries.snacks) || snackInput.equalsIgnoreCase(burger.snacks) || snackInput.equalsIgnoreCase(pizza.snacks) || snackInput.equalsIgnoreCase(sausage.snacks)){
            System.out.println("You ordered " + snackInput);
        }else{
            System.out.println("The snack you want is not served here.");
        }

//        Special
        Special s1 = new Special("Watermelon juice", "Chicken");
        Special s2 = new Special("Orange juice", "Hot wings");
        Special s3 = new Special("Apple juice", "Buffalo wings");
        Special s4 = new Special("Mango juice", "Fish fried");
        System.out.println(" - " + s1.drinks + " " + s1.getSnacks());
        System.out.println(" - " + s2.drinks + " " + s2.getSnacks());
        System.out.println(" - " + s3.drinks + " " + s3.getSnacks());
        System.out.println(" - " + s4.drinks + " " + s4.getSnacks());
        System.out.println("Enter the special dish : ");
        String specialInput = takeInput.nextLine();
        if(specialInput.equalsIgnoreCase(s1.drinks) && specialInput.equalsIgnoreCase(s1.getSnacks()) || specialInput.equalsIgnoreCase(s2.drinks) && specialInput.equalsIgnoreCase(s2.getSnacks())|| specialInput.equalsIgnoreCase(s3.drinks) && specialInput.equalsIgnoreCase(s3.getSnacks()){
            System.out.println("You ordered " + specialInput);
        }else{
            System.out.println("The special dish you input is not served here");
        }
    }
}