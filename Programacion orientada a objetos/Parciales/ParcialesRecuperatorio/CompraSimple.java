public class CompraSimple extends Compra
{
  private int dni;
  private String nombre;
  private String apellido;
  private int numeroAsiento;
  
  public CompraSimple(int numeroCompra,int categoria,String nombreEstadio,
  Fecha fecha,double importe,int dni,String nombre,String apellido,int numeroAsiento){
      super(numeroCompra,categoria,nombreEstadio,fecha,importe);
      this.dni = dni;
      this.nombre = nombre;
      this.apellido = apellido;
      this.numeroAsiento = numeroAsiento;
  }
  
  public void setDni(int dni){
      this.dni = dni;
  }
  
  public void setNombre(String nombre){
      this.nombre = nombre;
  }
  
  public void setApellido(String apellido){
      this.apellido = apellido;
  }
  
  public void setNumeroAsiento(int numeroAsiento){
      this.numeroAsiento = numeroAsiento;
  }
  
  public int getDni(){
      return this.dni;
  }
  
  public String getNombre (){
      return this.nombre;
  }
  
  public String getApellido(){
      return this.apellido;
  }
  
  public int getNumeroAsiento(){
      return this.numeroAsiento;
  }
  
  public void aplicarPromocion(){
     double total = super.getImporte();
     if(super.getNombreEstadio().equals("Lusail") && (super.getCategoria() == 4)){
        total = total * 0.90; 
     }
     super.setImporte(total);
  }

  public double importeTotal(){
     return super.getImporte();
  }
  
  public String toString() {
        return super.toString() +
               "\nDNI: " + this.dni +
               "\nNombre y apellido: " + this.nombre + " " + this.apellido +
               "\nNumero Asiento: " + this.numeroAsiento +
               "\nImporte total: " + super.getImporte() + "\n";
    }
}