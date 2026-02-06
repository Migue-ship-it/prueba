package CalificacionPromedio;
import java.util.Scanner;
import static java.lang.String.format;
public class NotaEstudiante_ {
	public static void main(String[] args) {
		try (Scanner lector = new Scanner(System.in)) {
			//double primeranota = 0, segundanota = 0, terceranota = 0, promedio; 
			//variables usadas durante el programa (declaradas sin aplicar la construccion var
			System.out.println("Su edad: ");
			var edad = lector.nextInt();
			System.out.println("Digite sus 3 calificaciones para mostrar su nota definitiva en Tecnologia (pulse enter para cada nota): ");
			var primeranota = lector.nextDouble();
			System.out.print("");
			var segundanota = lector.nextDouble();
			System.out.print("");
			var terceranota = lector.nextDouble();
			var promedio = (primeranota + segundanota + terceranota) / 3;
			var calificacion = promedio >= 350 ? "aprobo" : "desaprobo";
			var mensaje = format("Digito que su edad es %d años, su nota es: %.2f, signfica que %s Tecnologia", edad, promedio, calificacion); 
			System.out.println(mensaje);//donde la nota muestra 2 floats y el mensaje de la variable String "clasificacion";
		}
	}
}