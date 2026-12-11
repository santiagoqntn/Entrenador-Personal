import java.io.IOException;

public class CatalogoDeRutinas {
    private Rutina[] rutinas;
    private int numRutinas;

    /**
     * @param maxRutinasEnCatalogo maximo de rutinas del catálogo
     */
    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        this.rutinas = new Rutina[Math.max(0, maxRutinasEnCatalogo)];
        this.numRutinas = 0;
        // Inicialización del catálogo de rutinas
    }

    /**
     * @param rutina rutina a añadir
     * @return true si se añadió y false si no
     */
    public boolean agregarRutina(Rutina rutina) {
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        boolean anadida = false;
        if (rutina != null) {
            if (numRutinas >= rutinas.length) {
                System.out.println("No se pueden añadir más rutinas.");
            } else {
                rutinas[numRutinas] = rutina;
                numRutinas++;
                anadida = true;
            }
        }
        return anadida;
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        String buscado; int coinciden = 0;
        for (int  i = 0; i < numRutinas; i++) {
            if (texto == null) {
                buscado = "";
            } else {
                buscado = texto.toLowerCase();
            }
            if (rutinas[i].getNombre().toLowerCase().contains(texto)) {
                coinciden++;
            }
        }
        Rutina[] rutinasCoinciden = new Rutina[coinciden];
        int posicion = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i].getNombre().toLowerCase().contains(texto)) {
                rutinasCoinciden[posicion] = rutinas[i];
                posicion++;
            }
        }
        return rutinasCoinciden;
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        // Guarda las rutinas en un archivo de texto
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // Carga las rutinas desde un archivo de texto y las añade al catálogo
    }

    public boolean catalogoCompleto() {
        // Comprueba si el catálogo de rutinas está completo
        return numRutinas >= rutinas.length;
    }

    public int numRutinas() {
        // Devuelve el número de rutinas en el catálogo
        return numRutinas;
    }

    public void eliminarRutina(Rutina seleccionada) {
        int posicion = -1;
        for (int i = 0; i <= numRutinas; i++) {
            if (rutinas[i] == seleccionada){
                posicion = i;
            }
        }
        if (posicion != -1) {
            for (int i = numRutinas - 1; i >= posicion; i--) {
                rutinas[i] = rutinas[i - 1];
            }
            rutinas[numRutinas-1] = null;
            numRutinas--;
        }
        // Elimina una rutina del catálogo
    }
}
