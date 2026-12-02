public class Estadistica
{
  private String nombreClub;
  private int goles;
  private int anioIngreso;
  
  public Estadistica(String nombreClub,int goles,int anioIngreso){
      this.nombreClub = nombreClub;
      this.goles = goles;
      this.anioIngreso = anioIngreso;
  }
  
  public String getNombreClub(){
      return this.nombreClub;
  }
  
  public int getGoles(){
      return this.goles;
  }
  
  public int getAnioIngreso(){
      return this.anioIngreso;
  }
  
  public String toString(){
      String aux = "Nombre Club " + this.nombreClub + "\n" +
                   "Goles " + this.goles + "\n" +
                   "Anio ingreso " + this.anioIngreso;
      return aux; 
  }
}