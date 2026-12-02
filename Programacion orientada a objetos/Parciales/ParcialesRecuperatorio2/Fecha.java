public class Fecha
{
    private int dia;
    private int mes;
    private int anio;
    
    public Fecha(int dia,int mes, int anio){
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }
    
    public String toString(){
        String aux = this.dia + "/" + this.mes + "/" + this.anio;
        return aux;
    }
    
    public int getEdad(){
       int edad = 2026 - this.anio;
       if (this.mes > 6 || (this.mes == 6 && this.dia > 11)) {
         edad--;
       }
       return edad;
    }
}