public class Carrera
{
  private String lugar;
  private Piloto[] pilotos;
  private int dimL;
  
  public Carrera(String lugar){
      this.lugar = lugar;
      this.pilotos = new Piloto[10];
      this.dimL = 0;
  }
  
  public void agregarPiloto(Piloto piloto){
      if(this.dimL < 10){
         this.pilotos[this.dimL] = piloto;
         this.dimL++;
     }
  }
  
  public String getLugar(){
      return this.lugar;
  }
  
  public int totalPuntajeCarrera(){
      int total = 0;
      for(int i = 0;i < dimL;i++){
         if(pilotos[i] != null){
            total += pilotos[i].puntajePiloto();
         }

      
         if(this.lugar.equals("Japon") || this.lugar.equals("China")){
           total += 3;
         }else if(this.lugar.equals("Hungria") || this.lugar.equals("Belgica")){
            total++;
         }
      }
      
      return total;
  }
  
  public String toString(){
      String aux = "Lugar : " + this.lugar + "\n";
      for(int i = 0;i < dimL;i++){
         aux += pilotos[i].toString();
      }
      
      return aux;
  }
  
}