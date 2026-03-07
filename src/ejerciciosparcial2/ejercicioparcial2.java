package ejerciciosparcial2;
import java.util.Scanner;
public class ejercicioparcial2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Ingrese un número: ");
        n = sc.nextInt();

        if (n % 7 == 0 || n % 11 == 0) {
            System.out.println("El número es múltiplo de 7 o de 11");
        } else {
            System.out.println("El número NO es múltiplo de 7 ni de 11");
        }

    }

}
