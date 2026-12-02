public class Especial extends Figurita
{
    private Estadistica[] estClub;
    private int dimL;
    
    public Especial(int codigoE,int codigoJ,String seleccion,String nombreApellido,
                   Fecha fecha){
       super(codigoE,codigoJ,seleccion,nombreApellido,fecha);
       this.estClub = new Estadistica[3];
       this.dimL = 0; 
    }
    
    public void agregarClub(Estadistica datosClub){ 
          this.estClub[this.dimL] = datosClub; 
          dimL++;
    }
    
    public boolean getRendimiento(){
       boolean cumple = true;
       
       if(super.getFecha().getEdad() > 30){
         cumple = false;
         return cumple;
       }
       
       int inicio;
       if(estClub[0].getAnioIngreso() == 2026){
           inicio = 1;
       }else{
           inicio = 0;
       }
       
       int anioSalida;
       for(int i = inicio;i < 3;i++){
           if(i == 0){
              anioSalida = 2026;
           }else{
               anioSalida = estClub[i - 1].getAnioIngreso();
           }
           
           int cantAnio = anioSalida - estClub[i].getAnioIngreso();
           
           double promedio = estClub[i].getGoles()/cantAnio ;
           if(promedio < 15 || promedio > 20){
               cumple = false;
           }
        }
        
       return cumple;
    
    }
    
    public String toString() {
      String aux = super.toString();
      for (int i = 0; i < this.dimL; i++) {
         aux += estClub[i].toString() + "\n";
      }
      return aux;
    }
}
    
    
    
    
    
    
    
    
    
    
    
    
    