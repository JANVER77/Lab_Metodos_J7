package envios;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean vPeso = false;
        double peso = 0;


        do{
            System.out.println("ingrese el peso del envio");
            peso = input.nextDouble();
            input.nextLine();

            vPeso = Envios.validarPeso(peso);

        }while (!vPeso);


        System.out.println("Ingrese la distancia en Km: ");
        int distancia = input.nextInt();
        input.nextLine();
        System.out.println("Digite su tipo de envio (normal/express/prioritario)");
        String tipoEnvio = input.nextLine();
        String resultadoFinal = Envios.generarResumen(peso, distancia, tipoEnvio);
        System.out.println(resultadoFinal);
    }
}
