import java.util.ArrayList;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		ArrayList<Proveedor>listaProveedor=new ArrayList<>();
		String nuevoproveedor;
		String telefonoproveedor;
		int opcion = 0;
		do {
			System.out.println("1- Agregar proveedor");
			System.out.println("2- Agregar producto a un proveedor");
			System.out.println("3- Mostrar proveedores y productos");
			System.out.println("4- Buscar producto");
			System.out.println("5- Modificar precio");
			System.out.println("6- Eliminar producto");
			System.out.println("7 salir");
			System.out.println("seleccione una opcion");
			opcion=sc.nextInt();
			sc.nextLine();
			switch(opcion) {
			case 1:
				System.out.println("1- Agregar proveedor");
				System.out.println("ingrese nombre de nuevo proveedor");
				nuevoproveedor=sc.nextLine();
				System.out.println("ingrese telefono de nuevo proveedor");
				telefonoproveedor=sc.nextLine();
				Proveedor proveedornuevo=new Proveedor(nuevoproveedor,telefonoproveedor);
				listaProveedor.add(proveedornuevo);
				break;
			case 2:
				break;
			case 3:
				break;
			case 4:
				break;
			case 5:
				break;
			case 6:
				break;
			case 7:
				break;
			default:
				System.out.println("error. seleccione una de las 7 opciones");
				break;
			}
		}while(opcion!=7);
		sc.close();
	}

	

}
