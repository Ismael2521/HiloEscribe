import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner leer;
	    leer = new Scanner(System.in);
	    Posicion p = new Posicion();
	    HiloEscribe h = new HiloEscribe(p);
	    int op=0;
	    int idx= 0;
            do{
	            /*try{*/
	               System.out.println("---Menú---");
	        System.out.println("1. Crear Hilo\n2. Pausar\n3. Continuar\n4. Terminar\n5. Mostrar Arreglo\n6. Mostrar estado de Hilo\n7. Salir");
	        System.out.print("Seleccione una opción: ");
	        op = leer.nextInt();
	        leer.nextLine();
	        switch(op){
	            case 1: 
	                System.out.println("\nCrear hilo ");
	                idx++;
	                System.out.println("Hilo " +idx+ " creado");
	                break;
	            case 2:
	                System.out.println("\nPausar");
	                break;
	             case 3:
	                 System.out.println("\nContinuar");
	                break;
	            case 4:
	                System.out.println("\nTerminar");
	                break;
	            case 5:
	                System.out.println("\nArreglo");
	                System.out.println("Tienes "+ idx+ " hilos");
	                
	                break;
	            case 6:
	              System.out.println("\nEstado de los Hilos");
                    /*if (h == 0) {
                        System.out.println("No se ha creado ningún hilo.");
                        } else { for (int i = 0; i < idx; i++) {
                                System.out.println((i + 1) + ". " + h[i].getName() + " - Estado: " + h[i].getState() );
                            }
                        }*/
	            case 7:
	                System.out.println("\nSaliendo del Programa...");
	                break;
	           default:
	           System.out.println("Opción no disponible");
	        }
	       /* }catch(InterruptedException e){
	        System.out.println("Interrupcion");
	                }*/
	    } while (op!=0);
	    

	}
}
