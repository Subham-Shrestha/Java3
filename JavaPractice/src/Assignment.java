import java.util.Scanner;

public class Assignment {
        public static void CheckOddOrEven(){
            Scanner number1 = new Scanner(System.in);

            System.out.println("Enter first number : ");
            String num1 = number1.nextLine();

            System.out.println("Enter second number : ");
            String num2 = number1.nextLine();

            if(Integer.parseInt(num1) % 2 == 0){
                System.out.println("The number is even.");
            }
            else{
                System.out.println("The number is odd.");
            }

            if(Integer.parseInt(num2) % 2 == 0){
                System.out.println("The numbner is even.");
            }
            else{
                System.out.println("The number is odd.");
            }
        }


        public static void main(String[] args){
            Scanner Integer = new Scanner(System.in);

            System.out.println("Enter first numbner : ");
            Integer Num1 = Integer.nextInt();

            System.out.println("Enter second number : ");
            Integer Num2 = Integer.nextInt();

            if (Num1 > Num2){
                System.out.println("First number is greater than Second number.");
            }
            else if(Num2 > Num1){
                System.out.println("Second number is greater than first number.");
            }
            else{
                System.out.println("The numbers both are equal.");
            }





            Scanner Marks = new Scanner(System.in);

            System.out.println("Enter marks : ");
            Integer marksA = Marks.nextInt();


            if (marksA > 100){
                System.out.println("There is error in marks as it cannot exceed 100.");
            }
            else if (marksA >= 90){
                System.out.println("A");
            }
            else if (marksA < 90 && marksA >= 80){
                System.out.println("B");
            }
            else if (marksA < 80 && marksA >= 70){
                System.out.println("C");
            }
            else if (marksA < 70 && marksA >= 60){
                System.out.println("D");
            }
            else{
                System.out.println("E");

            }


            Scanner myCalculator = new Scanner(System.in);

            System.out.println("Enter first number : ");
            Integer num1 = myCalculator.nextInt();

            System.out.println("Enter second number : ");
            Integer num2 = myCalculator.nextInt();


            System.out.println(num1 + num2 + " is the addition of the numbers.");

            System.out.println(num1 - num2 + " is the subtraction of the numbers.");

            System.out.println(num1 * num2 + " is the multiplication of the numbers.");

            System.out.println(num1 / num2 + " is the divide form of the numbers.3");


            System.out.println("Enter marks for English : ");
            Integer English = Marks.nextInt();

            System.out.println("ENter marks for nepali : ");
            Integer Nepali = Marks.nextInt();

            System.out.println("Enter marks for Maths : ");
            Integer Maths = Marks.nextInt();

            System.out.println("Enter the number of subjects (be honest) : ");
            Integer Sub = Marks.nextInt();

            int avg = (English + Nepali + Maths)/Sub;
            System.out.println("The average is " + avg);

            if (avg >= 90){
                System.out.println("A+");
            }
            else if (avg >= 80){
                System.out.println("A");
            }
            else if (avg >= 70){
                System.out.println("B+");
            }
            else if (avg >= 60){
                System.out.println("B");
            }
            else if (avg >= 50){
                System.out.println("C+");
            }
            else if (avg >= 40){
                System.out.println("C");
            }
            else{
                System.out.println("You are fail. Better luck next time.");
            }
        }
}