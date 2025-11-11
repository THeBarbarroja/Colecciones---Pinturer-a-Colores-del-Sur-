
public class Producto {
	private String nombre;
	private String color;
	private double precio;
	
	public Producto(String nombre, String color, double precio) {
		this.nombre = nombre;
		this.color = color;
		this.precio = precio;
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	public void mostrar() {
		System.out.println("Nombre comercial de la pintura: "+nombre);
		System.out.println("color de la pintura: "+color);
		System.out.println("precio por unidad: "+precio);
	}

}
