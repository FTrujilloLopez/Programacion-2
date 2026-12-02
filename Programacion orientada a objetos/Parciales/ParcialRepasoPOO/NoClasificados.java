public class NoClasificados extends Piloto
{
    private int mejorPuesto;
    
    public NoClasificados(String nombreApellido,int ranking,int posicion,int mejorPuesto){
        super(nombreApellido,ranking,posicion);
        this.mejorPuesto = mejorPuesto;
    }
    
    public int mejorPuesto(){
        return this.mejorPuesto;
    }
    
    public int puntajePiloto(){
        int posicion = super.getPosicion();
        int puntaje = TablaPuntajesF1.obtenerPuntaje(posicion);
        if(this.mejorPuesto <= 5){
            puntaje++;
        }
        
        return puntaje;
    }
    
    public String toString(){
        String aux = super.toString() + "Mejor puesto: " + this.mejorPuesto +  "\n";
        return aux;
    }
}