import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ConexionAPI conectar = new ConexionAPI();
        System.out.println("******************************");
        System.out.println("Sea bienvenido/a al Conversor de moneda =] ");

        System.out.println("1) Dólar =>> Peso argentino");
        System.out.println("2) Peso argentino =>> Dólar");
        System.out.println("3) Dólar =>> Real brasileño");
        System.out.println("4) Real brasileño =>> Dólar");
        System.out.println("5) Dólar =>> Peso colombiano");
        System.out.println("6) Peso colombiano =>> Dólar");
        System.out.println("7) Salir");

        System.out.println("Elija una opcion valida ");
        System.out.println("******************************");
        String eleccion = scanner.nextLine();

//        System.out.println(eleccion);

        Conversion resultado = null;

        switch (eleccion) {
            case "1":
                resultado = conectar.conexion("USD", "ARS");
                break;
            case "2":
                resultado = conectar.conexion("ARS", "USD");
                break;
            case "3":
                resultado = conectar.conexion("USD", "BRL");
                break;
            case "4":
                resultado = conectar.conexion("BRL", "USD");
                break;
            case "5":
                resultado = conectar.conexion("USD", "COP");
                break;
            case "6":
                resultado = conectar.conexion("COP", "GBP");
                break;
            case "7":
                break;
            default:
                System.out.println("Esta opcion no existe");

                break;
        }

        System.out.println("Ingrese el valor que deseas converter: ");
        double cantidad = scanner.nextDouble();
        double conversion = cantidad * resultado.conversion_rate();
        System.out.println("Respuesta:");
//        System.out.println(resultado);
        System.out.println("El valor " + cantidad + "[" + resultado.base_code() + "] corresponde al valor final de =>>> [" + conversion + "]");



    }
}