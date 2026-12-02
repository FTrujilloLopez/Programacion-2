public abstract class Compra
{
  private int numeroCompra;
  private int categoria;
  private String nombreEstadio;
  private Fecha fecha;
  private double importe;
  
  public Compra(int numeroCompra,int categoria,String nombreEstadio,
  Fecha fecha,double importe){
    this.numeroCompra = numeroCompra;
    this.categoria = categoria;
    this.nombreEstadio = nombreEstadio;
    this.fecha = fecha;
    this.importe = importe;
  }
  
  public void setNumeroCompra(int numeroCompra){
      this.numeroCompra = numeroCompra;
  }
  
  public void setCategoria(int categoria){
      this.categoria = categoria;
  }
  
  public void setNombreEstadio(String nombreEstadio){
      this.nombreEstadio = nombreEstadio;
  }
  
  public void fecha(Fecha fecha){
      this.fecha = fecha;
  }
  
  public void setImporte(double importe){
    this.importe = importe;
  }
  
  public int getNumeroCompra(){
      return this.numeroCompra;
  }
  
  public int getCategoria(){
      return this.categoria;
  }
  
  public String getNombreEstadio(){
      return this.nombreEstadio;
  }
  
  public Fecha getFecha(){
      return this.fecha;
  }
   
  public double getImporte(){
      return this.importe;
  }
   
  public abstract void aplicarPromocion();
  
  public String toString() {
        return "\nNumero de compra: " + this.numeroCompra +
               "\nCategoria: " + this.categoria +
               "\nEstadio: " + this.nombreEstadio +
               "\nFecha: " + this.fecha.toString();
    }
}