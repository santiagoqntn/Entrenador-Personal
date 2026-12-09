import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {


    /**
     * @param teclado la cadena que lee
     * @param s el mensaje que devuelve
     * @return la línea leída
     */
    public static String leerCadena(Scanner teclado, String s) {
        // Muestra un mensaje y lee una cadena (línea completa) por teclado
        System.out.print(s);
        return teclado.nextLine();
    }

    /**
     * @param teclado lee entrada
     * @param mensaje mensaje que se muestra en cada intento
     * @param minimo valor mínimo permitido
     * @param maximo valor máximo permitido
     * @return el entero leído
     */
    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        // Muestra un mensaje y lee un número por teclado (si no es un número o está fuera de rango, vuelve a
        // solicitarlo)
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

    /**
     * @param teclado lee la entrada
     * @param mensaje mensaje que se muestra en cada intento
     * @return la posición del día de la semana
     */
    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        // Muestra un mensaje, lee un día de la semana por teclado (L, M, X, J, V, S, D) y devuelve su posición
        // dentro de la semana (0-6). Si la entrada no es válida, vuelve a solicitarla
        int posicion;
        do {
            System.out.print(mensaje);
            posicion = diaSemanaAPosicion(teclado.nextLine());
        } while (posicion == -1);
        return posicion;
    }

    /**
     * @param dia letra del día
     * @return la posición del día
     */
    public static int diaSemanaAPosicion(String dia) {
        // Devuelve la posición de un día de la semana (L, M, X, J, V, S, D) dentro de la semana (0-6),
        // o -1 si no es un día válido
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

    /**
     * @param pos posición dentro de la semana
     * @return el nombre del día o "Desconocido"
     */
    public static String posicionADiaSemana(int pos) {
        // Devuelve el día de la semana (Lunes, Martes, Miércoles, Jueves, Viernes, Sábado, Domingo)
        // correspondiente a una posición dentro de la semana (0-6), o "Desconocido" si no es válida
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
}

