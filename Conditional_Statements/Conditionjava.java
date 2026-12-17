/* import java.util.Scanner;
public class Conditionjava {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       
        Q1->[Easy] => Read one integer. Print `Positive` if it is greater than zero, `Negative` if it is less than zero, and `Zero` otherwise.

        System.out.print("Enter a Number: ");
        int number = scanner.nextInt();
        if (number>=0) {
            System.out.println(number+" number is positive");
        }else{System.out.println(number+" number is negative");}  

        Q2->[Easy] => Read a person's age. Print whether the person is eligible to vote using the legal age of 18.
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        if (age>=18) {
            System.out.println("This "+age+" age person is eligible for voting.");
        }else{System.out.println("This "+age+" age person is not eligible for voting.");}

        Q3->[Easy] => Read an integer and decide whether it is even or odd. Print the result.

        System.out.print("Enter the number you want to check: ");
        int checkingNumber = scanner.nextInt();
        if (checkingNumber % 2 == 0) {
            System.out.println("The "+checkingNumber+" is Even number");
        }else{System.out.println("The "+checkingNumber+" is Odd number");}  

        Q4->[Easy] => Read two different integers and print the greater value.

        System.out.print("Enter your first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter your second number: ");
        int num2 = scanner.nextInt();

        if(num1 > num2){
            System.out.println("num1 "+num1+" is greater than num2 "+num2);
        }else if(num2 > num1){
            System.out.println("num2 "+num2+" is greater than num1 "+num1);
        }else{
            int num = num1;
            System.out.println("Numbers are Equal which is "+num);
        }

            System.out.print("Enter your marks: ");
            int mark = scanner.nextInt();

            if (mark >= 40) {
                System.out.println("Your are pass with "+mark+" mark");
            }else{System.out.println("Your are fail with "+mark+" mark");}


    }
}*/
