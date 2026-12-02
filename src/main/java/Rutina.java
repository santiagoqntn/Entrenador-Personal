public class Rutina {
    private String nombre;
    private String[] ejercicios;
    private String[] estiramientos;
    private int numEjercicios;
    private int numEstiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre = nombre;
        this.ejercicios = new String[Math.max(0, maxEjercicios)];
        this.estiramientos = new String[Math.max(0, maxEstiramientos)];
        this.numEjercicios = 0;
        this.numEstiramientos = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String[] getEjercicios() {
        String[] copia = new String[numEjercicios];
        for (int i = 0; i < numEjercicios; i++) {
            copia[i] = ejercicios[i];
        }
        return copia;
    }

    public String[] getEstiramientos() {
        String[] copia = new String[numEstiramientos];
        for (int i = 0; i < numEstiramientos; i++) {
            copia[i] = estiramientos[i];
        }
        return copia;
    }

    public boolean agregarEjercicio(String ejercicio) {
        if (ejerciciosCompletos()) {
            System.out.println("No se pueden añadir más ejercicios.");
            return false;
        }
        ejercicios[numEjercicios] = ejercicio;
        numEjercicios++;
        return true;
    }

    public boolean agregarEstiramiento(String estiramiento) {
        if (estiramientosCompletos()) {
            System.out.println("No se pueden añadir más estiramientos.");
            return false;
        }
        estiramientos[numEstiramientos] = estiramiento;
        numEstiramientos++;
        return true;
    }

    public boolean ejerciciosCompletos() {
        return numEjercicios >= ejercicios.length;
    }

    public boolean estiramientosCompletos() {
        return numEstiramientos >= estiramientos.length;
    }

    public int numEjercicios() {
        return numEjercicios;
    }

    public int numEstiramientos() {
        return numEstiramientos;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rutina: ").append(nombre).append("\n");
        sb.append("Ejercicios:\n");
        for (int i = 0; i < numEjercicios; i++) {
            sb.append("- ").append(ejercicios[i]).append("\n");
        }
        sb.append("Estiramientos:\n");
        for (int i = 0; i < numEstiramientos; i++) {
            sb.append(i + 1).append(". ").append(estiramientos[i]).append("\n");
        }
        return sb.toString();
    }

    public String toRawString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append("\n");
        for (int i = 0; i < numEjercicios; i++) {
            sb.append(ejercicios[i]).append("\n");
        }
        sb.append("ESTIRAMIENTOS\n");
        for (int i = 0; i < numEstiramientos; i++) {
            sb.append(estiramientos[i]).append("\n");
        }
        sb.append("=====\n");
        return sb.toString();
    }

    public int getMaxEjercicios() {
        return ejercicios.length;
    }

    public int getMaxEstiramientos() {
        return estiramientos.length;
    }
}
