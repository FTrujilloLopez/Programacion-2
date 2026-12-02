import java.util.Scanner;
public class Principal
{
  public static void main(String[] args){
      Album panini = new Album();

        // --- SELECCIÓN 1: ARGENTINA (Código 1) ---
        
        // Caso 1: Estándar que CUMPLE (26 años, IMC = 71 / (1.70 * 1.70) = 24.56)
        Estandar arg1 = new Estandar(1, 1, "Argentina", "Julián Álvarez", new Fecha(31, 1, 2000), 71.0, 1.70);
        panini.agregarFigurita(arg1);

        // Caso 2: Estándar que NO cumple por edad (38 años)
        Estandar arg2 = new Estandar(1, 2, "Argentina", "Nicolás Otamendi", new Fecha(12, 2, 1988), 81.0, 1.83);
        panini.agregarFigurita(arg2);

        // Caso 3: Especial que CUMPLE con club actual en 2026 (28 años, se ignora club 0)
        Especial arg3 = new Especial(1, 3, "Argentina", "Lautaro Martínez", new Fecha(22, 8, 1997));
        arg3.agregarClub(new Estadistica("Real Madrid", 5, 2026));  // Se ignora por ser 2026
        arg3.agregarClub(new Estadistica("Inter", 108, 2020));      // 2026 - 2020 = 6 años -> 108/6 = 18 goles/año (CUMPLE)
        arg3.agregarClub(new Estadistica("Racing", 32, 2018));      // 2020 - 2018 = 2 años -> 32/2 = 16 goles/año (CUMPLE)
        panini.agregarFigurita(arg3);

        // --- SELECCIÓN 2: BRASIL (Código 2) ---

        // Caso 4: Especial que CUMPLE evaluando los 3 clubes (25 años)
        Especial bra1 = new Especial(2, 1, "Brasil", "Vinícius Júnior", new Fecha(12, 7, 2000));
        bra1.agregarClub(new Estadistica("Real Madrid", 90, 2021)); // 2026 - 2021 = 5 años -> 90/5 = 18 goles/año (CUMPLE)
        bra1.agregarClub(new Estadistica("Flamengo", 34, 2019));    // 2021 - 2019 = 2 años -> 34/2 = 17 goles/año (CUMPLE)
        bra1.agregarClub(new Estadistica("Sub-20", 16, 2018));      // 2019 - 2018 = 1 año  -> 16/1 = 16 goles/año (CUMPLE)
        panini.agregarFigurita(bra1);

        // Caso 5: Estándar que NO cumple por IMC alto (24 años, IMC = 95 / (1.75 * 1.75) = 31.02)
        Estandar bra2 = new Estandar(2, 2, "Brasil", "Jugador Prueba", new Fecha(10, 5, 2002), 95.0, 1.75);
        panini.agregarFigurita(bra2);

        // 2. Imprimir toda la información de la empresa y sus figuritas (Inciso c)
        System.out.println(panini.toString());

        // 3. Imprimir la selección con mejor rendimiento (Inciso b)
        System.out.println("Selección con mejor rendimiento: " + panini.obtenerMejorSeleccion());
      
      
      
  }
}