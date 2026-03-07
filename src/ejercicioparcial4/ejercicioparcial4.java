package ejercicioparcial4;
import java.util.Scanner; 
public class ejercicioparcial4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

        int a, b;
        int mayor, menor, diferencia;

        System.out.print("Ingrese el primer número: ");
        a = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        b = sc.nextInt();

        if (a > b) {
            mayor = a;
            menor = b;
        } else {
            mayor = b;
            menor = a;
        }

        diferencia = Math.abs(a - b);

        System.out.println("El mayor es: " + mayor);
        System.out.println("El menor es: " + menor);
        System.out.println("La diferencia absoluta es: " + diferencia);

    }

}


