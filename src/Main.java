import java.util.ArrayList;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		ArrayList<Proveedor>listaProveedor=new ArrayList<>();
		String nuevoproveedor;
		String telefonoproveedor;
		String pinturanombre;
		String pinturacolor;
		String productobuscar;
		double pinturaprecio;
		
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
				System.out.println("2- Agregar producto a un proveedor");
				if(listaProveedor.isEmpty()) {
					System.out.println("lista de proveedores esta vacia");
				}else {
					for(Proveedor p :listaProveedor) {
						System.out.println("Lista de proveedores");
						System.out.println("nombre: "+p.getNombre());
					}
					System.out.println("ingrese nombre de proveedor para agregar un producto");
					String nombreproductonuevo=sc.nextLine();
					Proveedor proveedorentontrado=null;
					for(Proveedor pbuscar:listaProveedor) {
						if(pbuscar.getNombre().equalsIgnoreCase(nombreproductonuevo)){
							proveedorentontrado=pbuscar;
							break;	
						}
					}
					if(proveedorentontrado!=null) {
						System.out.println("proveedor "+proveedorentontrado.getNombre()+" encontrado");
						System.out.println("ingrese nombre de pintura");
						pinturanombre=sc.nextLine();
						System.out.println("ingrese color de pintura");
						pinturacolor=sc.nextLine();
						System.out.println("ingrese precio de pintura");
						pinturaprecio=sc.nextDouble();
						sc.nextLine();
						Producto productonuevo = new Producto(pinturanombre,pinturacolor,pinturaprecio);
						proveedorentontrado.agregarProducto(productonuevo);
						System.out.println("producto "+pinturanombre+ " agregado");
					}else {
						System.out.println("proveedor no encontrado");
					}
					}
			case 3:
				System.out.println("3- Mostrar proveedores y productos");
				if(listaProveedor.isEmpty()) {
					System.out.println("lista de proovedor vacia");
				}else {
				
				for(Proveedor p:listaProveedor) {
					System.out.println("Proveedor "+p.getNombre()+" telefono: "+p.getTelefono());
					p.mostrarProductos();
				}
				}
				break;
			case 4:
				System.out.println("4- Buscar producto");
				productobuscar=sc.nextLine();
				if(listaProveedor.isEmpty()) {
					System.out.println("sin proveedores registrados");
				}else {
					boolean encontrado = false;
					for(Proveedor p:listaProveedor) {
						
					Producto productoentontrado =p.Buscarproducto(productobuscar);
					if(productoentontrado!=null) {
						System.out.println("producto encontrado en proveedor "+p.getNombre());
						productoentontrado.mostrar();
						encontrado=true;
						break;
					}
					}
					if(!encontrado) {
						System.out.println("el Producto "+productobuscar+" no se encontro en ningun proveedor");
					}
				}
				break;
			case 5:
				System.out.println("5- Modificar precio");
				String cambiarPproducto=sc.nextLine();
				if(listaProveedor.isEmpty()) {
					System.out.println("sin proveedores registrados");
				}else {
					System.out.println("ingrese precio nuevo de producto");
					double nuevoprecio=sc.nextDouble();
					sc.nextLine();
					boolean preciocambiar=false;
					for(Proveedor p :listaProveedor) {
						Producto productoentontrado =p.Buscarproducto(cambiarPproducto);
						if(productoentontrado!=null) {
							p.Modificarprecio(cambiarPproducto, nuevoprecio);
							preciocambiar=true;
							break;
							
						}
					}
				if(!preciocambiar) {
					System.out.println("el producto "+cambiarPproducto +"no fue encontrado");
					
				}
				}
				break;
			case 6:
				System.out.println("6- Eliminar producto");
				String eliminarProducto=sc.nextLine();
				if(listaProveedor.isEmpty()) {
					System.out.println("sin proveedores registrados. no se puede eliminar el producto");
				}else {
					boolean productoeliminado=false;
					for(Proveedor p :listaProveedor) {
						Producto productoaeliminar =p.Buscarproducto(eliminarProducto);
						if(productoaeliminar!=null) {
							p.Eliminarproducto(eliminarProducto);
							productoeliminado=true;
							break;
							
						}
					}
					if(!productoeliminado) {
						System.out.println("el producto "+eliminarProducto +"no fue encontrado");
						
					}
					}
				break;
				
			case 7:
				System.out.println("saliendo de programa");
				break;
			default:
				System.out.println("error. seleccione una de las 7 opciones");
				}
			}while(opcion!=7);
		}
		
	}

	


