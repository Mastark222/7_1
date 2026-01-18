import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int suma = 0;
        int licznik = 0;

        while (licznik < 5) {
            System.out.print("Podaj liczbę całkowitą: ");

            if (scanner.hasNextInt()) {
                int liczba = scanner.nextInt();
                suma += liczba;
                licznik++;
            } else {
                System.out.println("Błąd! Musisz podać liczbę całkowitą.");
                scanner.next(); 
            }
        }

        double srednia = suma / 5.0;

        System.out.println("Suma = " + suma);
        System.out.println("Średnia = " + srednia);
    }
}
