import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {
    public static String leerCadena(Scanner teclado, String s) {
        // Muestra un mensaje y lee una cadena (línea completa) por teclado
        return null; // @todo MODIFICAR PARA DEVOLVER LA CADENA LEÍDA
    }

    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        // Muestra un mensaje y lee un número por teclado (si no es un número o está fuera de rango, vuelve a
        // solicitarlo)
        return 0; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO LEÍDO
    }

    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        // Muestra un mensaje, lee un día de la semana por teclado (L, M, X, J, V, S, D) y devuelve su posición
        // dentro de la semana (0-6). Si la entrada no es válida, vuelve a solicitarla
        return 0; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA LEÍDO
    }

    public static int diaSemanaAPosicion(String dia) {
        // Devuelve la posición de un día de la semana (L, M, X, J, V, S, D) dentro de la semana (0-6),
        // o -1 si no es un día válido
        return 0; // @todo MODIFICAR PARA DEVOLVER LA POSICIÓN DEL DÍA DE LA SEMANA
    }

    public static String posicionADiaSemana(int pos) {
        // Devuelve el día de la semana (Lunes, Martes, Miércoles, Jueves, Viernes, Sábado, Domingo)
        // correspondiente a una posición dentro de la semana (0-6), o "Desconocido" si no es válida
        return null; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA
    }
}



import java.util.Scanner;
public class Utilidades {
    public static String leerCadena(Scanner teclado, String s) {
        System.out.print(s);
        return teclado.nextLine();
    }


    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo){
        while (true) {
            System.out.print(mensaje);
            String linea = teclado.nextLine();
            try {
                int numero = Integer.parseInt(linea);
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            } catch (NumberFormatException e) {
            }
        }
    }


    public static int diaSemanaAPosicion(String dia){
        if (dia == null || dia.length() != 1) {
            return -1;
        }
        switch (Character.toUpperCase(dia.charAt(0))) {
            case 'L': return 0;
            case 'M': return 1;
            case 'X': return 2;
            case 'J': return 3;
            case 'V': return 4;
            case 'S': return 5;
            case 'D': return 6;
            default:  return -1;
        }
    }

    public static String posicionADiaSemana(int pos){
        if (pos < 0 || pos > 6) {
            return "Desconocido";
        }
        switch (pos) {
            case 0: return "Lunes";
            case 1: return "Martes";
            case 2: return "Miércoles";
            case 3: return "Jueves";
            case 4: return "Viernes";
            case 5: return "Sábado";
            case 6: return "Domingo";
            default: return "Desconocido";
        }
    }

    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        int posicion;
        do {
            System.out.print(mensaje);
            posicion = diaSemanaAPosicion(teclado.nextLine());
        } while (posicion == -1);
        return posicion;
    }
}
