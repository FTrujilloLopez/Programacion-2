import java.util.Scanner;
public class Mundial
{
    public static void main(String[] args){
       Fecha f1 = new Fecha(25,11,2022);
       Fecha f2 = new Fecha(2,12,2022);
       
       CompraMultiple compraM1 = new CompraMultiple(1,4,"Education City",f1,150000);
           compraM1.agregarAsiento(1);
           compraM1.agregarAsiento(2);
           compraM1.agregarAsiento(3);
           compraM1.agregarAsiento(4);
           compraM1.agregarAsiento(5);
           
       CompraMultiple compraM2 = new CompraMultiple(2,3,"Internacional Khalifa",f2,170000);
           compraM2.agregarAsiento(50);
           compraM2.agregarAsiento(51);
           compraM2.agregarAsiento(52);
           compraM2.agregarAsiento(53);
           compraM2.agregarAsiento(54);
           compraM2.agregarAsiento(55);
           compraM2.agregarAsiento(56);
           compraM2.agregarAsiento(57);
           compraM2.agregarAsiento(58);
           compraM2.agregarAsiento(59);
           
       CompraSimple compraS = new CompraSimple(3,4,"Lusail",f2,180000,96210545,"Felipe","Trujillo",45);
       
       compraM1.aplicarPromocion();
       compraM2.aplicarPromocion();
       compraS.aplicarPromocion();
       
       System.out.print(compraM1.toString());
       System.out.print(compraM2.toString());
       System.out.print(compraS.toString());
    }  
    }
