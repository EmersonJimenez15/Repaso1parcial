package ejercicioparcial5;
import java.util.Scanner;
public class ejercicioparcial5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Ingrese un número: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            int multiplo = i * 6;
            System.out.println(multiplo);

        }

    }

}


