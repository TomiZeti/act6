package actividad6Manu;

import actividad6Lisandro.Estudiante;

public class Main {

	public static void main(String[] args) {

		Estudiante estudiante1 = new Estudiante("Manuel", "Cequeira", "polenta20@gmail.com", 1204527523,
				"Palermo", "23", 2022, "Diseño Grafico", 19);

		System.err.println("------------------");
		estudiante1.mostrarDatos();

	}

}
