package envios;

public class Envios {
    public static boolean validarPeso(double peso){

        if(peso > 0 && peso <= 50){
            return true;
        }
        return false;
    }

    public static int calcularTarifaBase(double peso){
        int tarifaBase = 0;

        if(peso > 0 && peso <= 1){
            tarifaBase = 5;
        } else if(peso > 1 && peso <= 5){
            tarifaBase = 10;
        } else if(peso > 5 && peso <= 20){
            tarifaBase = 20;
        } else if(peso > 20 && peso <= 50){
            tarifaBase = 50;
        } else{
            System.out.println("opcion no valida");
        }
        return tarifaBase;
    }

    public static int calcularRecargoDistancia(int km){

        int tarifaEnvio = 0;

        if(km > 10 && km <= 50) {
            tarifaEnvio = 5;
        } else if(km > 50 && km <= 200){
            tarifaEnvio = 15;
        } else if(km > 200) {
            tarifaEnvio = 30;
        }
        return tarifaEnvio;
    }

    public static int calcularRecargoTipo(String tipo){
        int tarifaTipo = 0;
        switch (tipo){
            case "normal":
                break;
            case "express":
                tarifaTipo = 15;
                break;
            case "prioritario":
                tarifaTipo = 30;
                break;
            default:
                System.out.println("Opcion no valida");
        }
        return tarifaTipo;
    }

    public static String generarResumen(double peso, int distacia, String tipoDeEnvio){
        int tarifaBase = calcularTarifaBase(peso);
        int recargoDistancia = calcularRecargoDistancia(distacia);
        int recargoTipo = calcularRecargoTipo(tipoDeEnvio);

        int cobroFinal = tarifaBase + recargoDistancia + recargoTipo;

        String guion = "-";

        for (int linea = 0; linea < 85; linea++){
            System.out.print(guion);
        }

        String impresion = """
                                \n\n
                                ************ Resumen de su envio *************
             
                                        Tarifa Base               : $%d
                                        Recargo por distancia     : $%d
                                        Recargo por tipo de envio : $%d
             
                                        Cobro total de su envio   : $%d             
             """;

        String resumen = String.format(impresion, tarifaBase, recargoDistancia, recargoTipo, cobroFinal);

        return resumen;
    }
}
