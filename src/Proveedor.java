import java.util.ArrayList;
public class Proveedor {
	private String nombre;
	private String telefono;
	private ArrayList<Producto> productos;
	
	public Proveedor(String nombre, String telefono) {
		this.nombre = nombre;
		this.telefono = telefono;
		this.productos = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public ArrayList<Producto> getProductos() {
		return productos;
	}

	public void setProductos(ArrayList<Producto> productos) {
		this.productos = productos;
	}
	
	public void agregarProducto(Producto p) {
		this.productos.add(p);
	}
	
	public void mostrarProductos() {
		System.out.println("Producto de proveedor: "+this.nombre);
		if(this.productos.isEmpty()) {
			System.out.println("Sin productos registrados");
		}else {
			for(Producto p: productos) {//RECORRE EL ARRAY
				p.mostrar();	
		}
		}
	}
	public Producto Buscarproducto(String nombre) {
		for(Producto p: productos) {//RECORRE EL ARRAY
		if(p.getNombre().equalsIgnoreCase(nombre)) {//SI SON IGUALES LO DEVUELVE
			return p;//ACA LO DEVUELVE
		}
	}
	return null;//SI TERMINA EL BUCLE DEL FOR SIN ENCONTRAR LO QUE SE BUSCABA DEVUELVE NULL
}
	public void Modificarprecio(String nombre,double precio) {
		Producto productoencontrado = Buscarproducto(nombre);
		if(productoencontrado !=null) {
			System.out.println("producto encontrado");
			productoencontrado.setPrecio(precio);
		}else {
			System.out.println("el producto no fue encontrado");
		}
		
	}
	public void Eliminarproducto(String nombre) {
		Producto eliminar= Buscarproducto(nombre);
		if(eliminar !=null) {
			System.out.println("producto "+nombre+" encontrado y eliminado");
			this.productos.remove(eliminar);
		}else {
			System.out.println("el producto "+nombre+" no fue encontrado");
		}
		
	}
}
