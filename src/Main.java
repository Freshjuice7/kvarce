import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double ax;
        double b;
        double c;
        boolean a = false;

        // while(a==false) {
        for (; ; ) {
            try {
                System.out.println("ZADEJ Číslo, které bude reprezentovat ax v rce");
                ax = sc.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! neni Číslo! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }

        for (; ; ) {
            try {
                System.out.println("ZADEJ Číslo, které bude reprezentovat b v rce");
                b = sc.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! neni Číslo! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }

        for (;; ) {
            try {
                System.out.println("ZADEJ Číslo, které bude reprezentovat C v rce");
                c = sc.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! neni Číslo! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }

        if(ax==0){
            if((b==0)&&(c==0)) {
                System.out.println("výsledek je nekonečno");
            } else if (b==0) {
                System.err.println("Rce nemá řešení");
            } else{
                double vysledek = (b * (-1) / ax);
                System.out.println("Výsledek je: "+vysledek);
            }
        }
        else{
            double D =(b*b)-(4*ax*c);
            if(D<0){
                System.out.println("Výsledek není v R");
            }
            else{
               double neco1 = (-b+Math.sqrt(D))/(2*ax);
               double neco2 = (-b-Math.sqrt(D))/(2*ax);
               System.out.println("výsledek x1 je: " + neco1);
               System.out.println("výsledek x2 je: " + neco2);
            }

        }







        //   }



    }
}