package GestorTareas;

public class Tareas {
	private String titulo;
	private boolean completada;
		
	
	public Tareas(String titulo, boolean completada) {
		titulo = titulo;
		completada = completada;
	}
	
	public void MostrarTarea() {
		System.out.println("Tarea: " + titulo + " | Estado: " + completada);
	}
	
}
