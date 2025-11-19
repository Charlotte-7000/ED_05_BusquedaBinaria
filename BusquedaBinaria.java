import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class BusquedaBinaria {

    public static void main(String[] args) {
        Path archivoEntrada = Paths.get("input.txt");
        Path archivoSalida = Paths.get("output.txt");

        try {

            List<String> lineas = Files.readAllLines(archivoEntrada);

            if (lineas.size() < 2) {
                throw new IOException("El archivo input.txt debe tener al menos 2 líneas (array y objetivo).");
            }
            String lineaArray = lineas.get(0);
            String lineaObjetivo = lineas.get(1);

            int[] numeros = parsearNumeros(lineaArray);
            int objetivo = Integer.parseInt(lineaObjetivo.trim());

            int indiceEncontrado = busquedaBinaria(numeros, objetivo);
            String resultado;
            if (indiceEncontrado == -1) {
                resultado = "Elemento " + objetivo + " no encontrado en el array:\n" +
                            Arrays.toString(numeros);
            } else {
                resultado = "Elemento " + objetivo + " encontrado en el índice " + indiceEncontrado + "\n" +
                            "Array: " + Arrays.toString(numeros);
            }
            escribirDatos(archivoSalida, resultado);

            System.out.println("¡Proceso Búsqueda Binaria completado! Revisa 'output.txt'");

        } catch (IOException e) {
            System.err.println("Error al manejar archivos: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error: Asegúrate de que los datos en input.txt sean números válidos.");
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
        }
    }
    private static int busquedaBinaria(int[] arr, int objetivo) {
        int izq = 0;
        int der = arr.length - 1;

        while (izq <= der) {
            int medio = izq + (der - izq) / 2;
            if (arr[medio] == objetivo) {
                return medio;
            }
            if (arr[medio] < objetivo) {
                izq = medio + 1;
            }
            else {
                der = medio - 1;
            }
        }
        return -1;
    }
    private static void escribirDatos(Path archivo, String contenido) throws IOException {
        Files.write(archivo, contenido.getBytes());
    }
    private static int[] parsearNumeros(String str) {
        if (str.isEmpty()) {
            return new int[0];
        }    
        String[] partes = str.split(",");
        int[] numeros = new int[partes.length];
        
        for (int i = 0; i < partes.length; i++) {
            String parteLimpia = partes[i].trim();
            if (parteLimpia.isEmpty()) {
                throw new NumberFormatException("Se encontró un valor vacío entre comas.");
            }
            numeros[i] = Integer.parseInt(parteLimpia);
        }
        return numeros;
    }
}