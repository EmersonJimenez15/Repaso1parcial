package ejerciciosparcial1;
import java.util.Scanner;
public class Ejercicioparcial1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


Scanner sc = new Scanner(System.in);

int n;
int suma = 0;

System.out.print("Ingrese un numero: ");
n = sc.nextInt();

for(int i = 1; i <= n; i++) {

    if(i % 4 == 0) {
        suma = suma + i;
    }

}

System.out.println("La suma de los numeros divisibles entre 4 es: " + suma);

}

}