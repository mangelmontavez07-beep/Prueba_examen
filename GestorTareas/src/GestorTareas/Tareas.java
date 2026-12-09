package GestorTareas;

public class Tareas {
	private String titulo;
	private boolean completada;
		
	
	public Tareas(String titulo, boolean completada) {
		titulo = titulo;
		completada = completada;
	}
	
	public void MostrarTarea() {
		if(this.completada)
			System.out.println("La tarea esta completada");
		else
			System.out.println("La tarea esta pendiente");
	}
	
}
