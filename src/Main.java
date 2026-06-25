import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner yearScanner = new Scanner(System.in);
        Scanner daysScanner = new Scanner(System.in);
        int correctDays;
        int points = 0;
        while (true) {
            System.out.print("Введите год в формате yyyy: ");
            int year = yearScanner.nextInt();
            System.out.print("Введите количество дней   : ");
            int days = daysScanner.nextInt();
            if (year % 400 == 0) {
                correctDays = 366;
            } else if (year % 100 == 0) {
                correctDays = 365;
            } else if (year % 4 == 0) {
                correctDays = 366;
            } else {
                correctDays = 365;
            }
            if (days == correctDays) {
                points++;
            } else {
                System.out.println("Неправильно! В этом году " + correctDays + " дней!");
                System.out.println("Набрано очков: " + points);
                break;
            }
        }
    }
}
