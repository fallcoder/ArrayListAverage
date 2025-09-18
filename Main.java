import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> evennums = new ArrayList<Integer>();

        int sum = 0;

        System.out.println("Saisissez des entiers (nombres pairs) : ");

        while (evennums.size() < 3) {
            System.out.println("Entier : ");
            if (!sc.hasNextInt()) {
                System.out.println("Entrée invalide - entrez un entier");
                sc.next();
                continue;
            }
            int num = sc.nextInt();
            if (num % 2 == 0) {
                evennums.add(num);
                sum += num;                
            }
            else {
                System.out.println("Nombre impair - il ne sera compté");
            }            
        }

        double average = (double) sum / evennums.size();
        System.out.printf("Moyenne = %.2f%n", average);
    }
}
