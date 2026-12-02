public class CentroEstadisticas
{
   private Carrera[] carreras;
   private int dimL;
      
   public CentroEstadisticas(){
       this.carreras = new Carrera[5];
       this.dimL = 0;
   }
   
   public void agregarCarrera(Carrera carrera){
    if(this.dimL < 5){
      this.carreras[this.dimL] = carrera;
      this.dimL++;
     }
   }
   
   public int puntajesCarreras(){
       int total = 0;
       for(int i = 0;i < dimL;i++){
           if(carreras[i] != null){
               total += this.carreras[i].totalPuntajeCarrera();
           }
       }
       return total;
   }
      
   public String toString(){
       String aux = "Carreras " + "\n" + "\n";
       for(int i = 0;i < dimL;i++){
           aux += (i + 1) + ": " + "\n" + carreras[i].toString();
       }
       return aux;
   }
}
