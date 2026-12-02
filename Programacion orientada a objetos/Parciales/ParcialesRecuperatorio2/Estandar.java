public class Estandar extends Figurita
{
   private double peso;
   private double altura;
   
   public Estandar(int codigoE,int codigoJ,String seleccion,String nombreApellido,
                   Fecha fecha,double peso,double altura){
       super(codigoE,codigoJ,seleccion,nombreApellido,fecha);
       this.peso = peso;
       this.altura = altura;
       
   }
   
   public double getPeso(){
       return peso;
   }
   
   public double getAltura(){
       return altura;
   }
   
   public boolean getRendimiento(){
       boolean cumple = true;
       
       if(super.getFecha().getEdad() > 30){
         cumple = false;
         return cumple;
       }
       
       double aux = this.peso/(altura * altura);
       if(aux < 18.5 || aux > 24.9){
           cumple = false;
       }
       return cumple;
   }
   
   public String toString() {
    return super.toString() +
           "Peso: " + this.peso + "\n" +
           "Altura: " + this.altura;
   }
}