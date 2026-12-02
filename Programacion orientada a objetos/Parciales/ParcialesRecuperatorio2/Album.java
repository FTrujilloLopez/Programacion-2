public class Album
{
  private Figurita[][] album;
  
  public Album(){
     this.album = new Figurita[48][20];
  }   
  
  
  public void agregarFigurita(Figurita fig){
     int fila = fig.getCodigoE() - 1;
     int columna = fig.getCodigoJ() - 1;
     this.album[fila][columna] = fig;  
  }
  
  public String obtenerMejorSeleccion(){
      String aux = null;
      int max = - 1;
      int cant;
      for (int i = 0; i < 48; i++) {
         cant = 0;
         String seleccionActual = null;

         for (int j = 0; j < 20; j++) {
            if (this.album[i][j] != null) {
               seleccionActual = this.album[i][j].getSeleccion();
               if (this.album[i][j].getRendimiento()) {
                   cant++;
               }
            }
         }

         if (seleccionActual != null && cant > max) {
            max = cant;
            aux = seleccionActual;
         } 
      }
      
      return aux;
  }
  
  
  public String toString(){
    String aux = "Album Mundial 2026 \n";
    for (int i = 0;i < 48;i++){
        for (int j = 0; i < 20;i++){
            if(album[i][j] != null){
                aux += album[i][j].toString() + "\n";
            }
        }
    }
    return aux;
  }
}
    
