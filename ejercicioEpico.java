
import java.util.Scanner;

public class ejercicio1 {

    public static void main(String[] args) {

        double[] temperaturas = new double[7];
        Scanner teclado = new Scanner(System.in);

        for (int i =0;i<temperaturas.length;i++){
            System.out.println("Ingrese temperatura del dia "+(i+1)+" :");
            temperaturas[i] = teclado.nextDouble();
        }

        almacenarT(temperaturas);

    }

    public  static double[] almacenarT(double[] temperaturas) {
        double promedio,suma=0,alta=temperaturas[0],baja=temperaturas[0],mayor30=0,menor27=0;
        for (int i =0;i< temperaturas.length;i++){
            System.out.println("Temperatura del dia "+(i+1)+" :"+temperaturas[i]);
            suma= temperaturas[i];
        }

        for (int i =0;i< temperaturas.length;i++){
            if (temperaturas[i]>alta){
                alta=temperaturas[i];
            } else if (temperaturas[i]<baja) {
                baja=temperaturas[i];
            }
        }

        for (int i =0;i< temperaturas.length;i++){
            if (temperaturas[i]>=30){
                mayor30++;
            } else if (temperaturas[i]<=27) {
                menor27++;
            }
        }

        promedio = suma/ temperaturas.length;
        System.out.println("Promedio de las temperaturas: "+promedio);
        System.out.println("-------------------------------------");
        System.out.println("La temepratura mas alta: "+alta);
        System.out.println("-------------------------------------");
        System.out.println("La temperatura mas baja: "+baja);
        System.out.println("-------------------------------------");
        System.out.println("Cantidad de dias mayor o igual a 30 grados: "+mayor30);
        System.out.println("-------------------------------------");
        System.out.println("Cantidad de dias menor o igual a 27 grados: "+menor27);
        return temperaturas;
    }

}