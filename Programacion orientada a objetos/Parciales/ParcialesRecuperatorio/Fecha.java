public class Fecha
{
  private int dia;
  private int mes;
  private int anio;
  
  public Fecha(int dia,int mes,int anio){
      this.dia = dia;
      this.mes = mes;
      this.anio = anio;
  }
  
  public int getDia() { 
     return this.dia; 
  }
    
  public int getMes() {
       return this.mes; 
  }
  
  public int getAnio() {
      return this.anio; 
  }
  
  public boolean esFaseDeGrupos() {
      return (this.anio == 2022) && 
        ((this.mes == 11 && this.dia >= 20) || (this.mes == 12 && this.dia <= 2));
  }
  
  public String toString(){
      String aux = this.dia + "/" + this.mes + "/" + this.anio;
      return aux;
  }
}