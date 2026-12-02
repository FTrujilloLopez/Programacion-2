public class Tiempo
{
   private int hora;
   private int minutos;
   
   public Tiempo(int hora,int minutos){
       this.hora = hora;
       this.minutos = minutos;
   }
   
   public int getHora(){
       return this.hora;
   }
   
   public int getMinutos(){
       return this.minutos;
   }
   
   public String toString(){
       String aux = "Hora : " + this.hora + "\n" +
                    "Minutos : " + this.minutos;
       return aux;
   }
}