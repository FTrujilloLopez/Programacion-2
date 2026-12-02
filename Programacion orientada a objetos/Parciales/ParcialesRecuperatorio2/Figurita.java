public abstract class  Figurita
{
  private int codigoE;
  private int codigoJ;
  private String seleccion;
  private String nombreApellido;
  private Fecha fecha;
  
  public Figurita(int codigoE,int codigoJ,String seleccion,String nombreApellido,Fecha fecha){
      this.codigoE = codigoE;
      this.codigoJ = codigoJ;
      this.seleccion = seleccion;
      this.nombreApellido = nombreApellido;
      this.fecha = fecha;
  }
  
  public int getCodigoE(){
      return this.codigoE;
  }
  
  public int getCodigoJ(){
      return this.codigoJ;
  }
  
  public String getSeleccion(){
      return this.seleccion;
  }
  
  public String getNombreApellido(){
      return this.nombreApellido;
  }
  
  public Fecha getFecha(){
      return this.fecha;
  }
  
  public abstract boolean getRendimiento();
  
  public String toString() {
    return "Codigo Equipo: " + this.codigoE + "\n" +
           "Codigo Jugador: " + this.codigoJ + "\n" +
           "Seleccion: " + this.seleccion + "\n" +
           "Nombre y Apellido: " + this.nombreApellido + "\n" +
           "Fecha de nacimiento: " + this.fecha.toString() + "\n";
}
}