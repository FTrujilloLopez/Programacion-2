import java.util.Scanner;
public class Principal
{  
   public static void main(String[] args){
   CentroEstadisticas centro = new CentroEstadisticas();
   
   //1era carrera
   Carrera c1 = new Carrera("Japon");
   c1.agregarPiloto(new Clasificados("Max Verstappen", 1,2,new Tiempo(1, 4)));
   c1.agregarPiloto(new NoClasificados("Felipe",2,6,2));
   centro.agregarCarrera(c1);
   
   Carrera c2 = new Carrera("Hungria");
   c2.agregarPiloto(new Clasificados("Maximiliano", 1,2,new Tiempo(1, 4)));
   c2.agregarPiloto(new NoClasificados("Felipe",2,6,2));
   centro.agregarCarrera(c2);
   
   System.out.print(centro.toString());
   
   System.out.print("Puntaje total de las carreras: ");
   System.out.print(centro.puntajesCarreras());
   
   } 
}