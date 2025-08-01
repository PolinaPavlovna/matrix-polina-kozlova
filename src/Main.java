import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /* 3456
        int first = number / 1000;
        //System.out.println(first);
        int second = number / 100 % 10;
        //System.out.println(second);
        int third = number % 100 / 10;
        //System.out.println(third);
        int fouth = number % 10;
        //System.out.println(fouth);

        if (first == fouth && second == third) {
            System.out.println("Это число - палиндром");
        } else {
            System.out.println("Не палиндром");
        }*/

        System.out.println("Введите число: ");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        int ourNumber = number;
        int returnedNumber = 0;
        int digit;
        boolean isReturn;

        while (number != 0) {
           digit = number%10;// получаем последнюю цифру
           returnedNumber = (returnedNumber*10) + digit; // добаляем ее к перевернутому числу, оставляя новый разряд для след. цифры
           number = number/10; // обрезаем наше число
        }
        if (ourNumber == returnedNumber || ourNumber == 0) {
            isReturn = true;
            System.out.println("Это палиндром");
        } else {
            isReturn = false;
            System.out.println("Не палиндром");
        }
        sc.close();
    }
}