package ejercicioparcial3;
import java.util.Scanner; 
public class ejercicioparcial3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        int numero;

	        System.out.print("Ingrese un número del 1 al 5: ");
	        numero = sc.nextInt();

	        switch(numero) {

	            case 1:
	                System.out.println("Número romano: I");
	                break;

	            case 2:
	                System.out.println("Número romano: II");
	                break;

	            case 3:
	                System.out.println("Número romano: III");
	                break;

	            case 4:
	                System.out.println("Número romano: IV");
	                break;

	            case 5:
	                System.out.println("Número romano: V");
	                break;

	            default:
	                System.out.println("Número fuera de rango");

	        }

	    }

	}
