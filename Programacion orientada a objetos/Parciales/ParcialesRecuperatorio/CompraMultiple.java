public class CompraMultiple extends Compra
{
  private int numeroAsientos[];
  private int dimL;
  private int gratis;
  
  public CompraMultiple(int numeroCompra,int categoria,String nombreEstadio,
  Fecha fecha,double importe){
      super(numeroCompra,categoria,nombreEstadio,fecha,importe);
      this.numeroAsientos = new int[20];
      this.dimL = 0;
      this.gratis = 0;
  }
  
  public void setGratis(int gratis){
      this.gratis = gratis;
  }
  
  public int getGratis(){
      return this.gratis;
  }
  
  public void agregarAsiento(int asiento){
      if(this.dimL < 20){
          this.numeroAsientos[this.dimL] = asiento;
          this.dimL++;
      }
      
  }
  
  public void aplicarPromocion(){
      double total = super.getImporte();
      if(dimL <= 6 && (super.getNombreEstadio().equals("Internacional Khalifa") || 
        super.getNombreEstadio().equals("Education City"))){
           total = total * 0.925;
           super.setImporte(total);
      }
      
      if (super.getFecha().esFaseDeGrupos()) {
        this.gratis = this.dimL / 10;
      }
      
    }

  public String toString() {
        String asientosStr = "";
        for (int i = 0; i < this.dimL; i++) {
            asientosStr += this.numeroAsientos[i] + " ";
        }

        return super.toString() +
               "\nAsientos: " + asientosStr +
               "\nEntradas gratis: " + this.gratis +
               "\nImporte total: " + super.getImporte() + "\n";
  }
}
