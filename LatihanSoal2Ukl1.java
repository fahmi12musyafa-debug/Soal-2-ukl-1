import java.util.Scanner;

public class LatihanSoal2Ukl1 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
    System.out.print("Tentukan bilangan ganjil atau genap:");
        int bilangan = input.nextInt();

        if (bilangan % 2 == 0){
            System.out.print(bilangan + " adalah bilangan genap");
        } else {
            System.out.print(bilangan + " adalah bilangan ganjil");
        }
    }
}