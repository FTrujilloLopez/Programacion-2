public abstract class Piloto
{
    private String nombreApellido;
    private int ranking;
    private int posicion;
    
    public Piloto(String nombreApellido,int ranking,int posicion){
        this.nombreApellido = nombreApellido;
        this.ranking = ranking;
        this.posicion = posicion;
    }
    
    public int getPosicion(){
        return this.posicion;
    }
    
    public abstract int puntajePiloto();
    
    public String toString(){
        String aux = "Nombre y apellido: " + this.nombreApellido + "\n" +
                     "Ranking : " + this.ranking + "\n" + 
                     "Posicion : " + this.posicion + "\n";
        return aux;
    }
    
    
}