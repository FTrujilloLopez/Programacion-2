public class Clasificados extends Piloto
{
    private Tiempo tiempo;
    
    public Clasificados(String nombreApellido,int ranking,int posicion,Tiempo tiempo){
        super(nombreApellido,ranking,posicion);
        this.tiempo = tiempo;
    }
    
    public int puntajePiloto(){
        int puntaje = TablaPuntajesF1.obtenerPuntaje(super.getPosicion());
        int hora = this.tiempo.getHora();
        int minutos = this.tiempo.getMinutos();
        
        if(hora == 1 && minutos <= 5){
            puntaje += 2;
        }else if((hora == 1 && minutos > 5 && minutos <= 8)){
            puntaje++;
        }
        
        return puntaje;
    }
    
    public String toString(){
        String aux = super.toString() + this.tiempo.toString() + "\n";
        return aux;
    }
    
    
    
    
    
}