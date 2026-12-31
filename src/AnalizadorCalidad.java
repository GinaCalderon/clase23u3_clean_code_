import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AnalizadorCalidad {
    private static final int MAX_LINEAS_RECOMENDADAS = 20;
    private static final Pattern PATRON_CATCH_VACIO = Pattern.compile("\\bcatch\\s*\\([^)]*\\)\\s*\\{\\s*\\}");
    private static final Pattern PATRON_CATCH_APERTURA = Pattern.compile("\\bcatch\\s*\\([^)]*\\)\\s*\\{\\s*$");
    private static final Pattern PATRON_VARIABLE_UNA_LETRA = Pattern
            .compile("\\b(int|double|String)\\s+([a-zA-Z])\\s*(?:=(?!=)|;)");

    public List<String> analizar(String[] lineas) {
        List<String> alertas = new ArrayList<>();
        if (lineas == null) {
            return alertas;
        }

        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i];
            if (linea == null) {
                continue;
            }
            int numeroLinea = i + 1;

            // Regla 1: Detectar bloques catch vacíos (en una línea o multilínea)
            Matcher matcherCatchVacio = PATRON_CATCH_VACIO.matcher(linea);
            while (matcherCatchVacio.find()) {
                alertas.add("Línea " + numeroLinea + ": Bloque catch vacío detectado.");
            }
            if (PATRON_CATCH_APERTURA.matcher(linea).find()
                    && esCierreInmediato(lineas, i + 1)) {
                alertas.add("Línea " + numeroLinea + ": Bloque catch vacío detectado.");
            }

            // Regla 2: Detectar variables int, double o String con nombre de una sola letra
            Matcher matcherVariable = PATRON_VARIABLE_UNA_LETRA.matcher(linea);
            while (matcherVariable.find()) {
                String tipo = matcherVariable.group(1);
                String nombre = matcherVariable.group(2);
                alertas.add("Línea " + numeroLinea
                        + ": Variable de tipo " + tipo
                        + " con nombre de una sola letra ('" + nombre + "').");
            }
        }

        // Regla 3: Detectar código extenso cuando lineas.length > 20
        if (lineas.length > MAX_LINEAS_RECOMENDADAS) {
            alertas.add("Código extenso: el bloque tiene " + lineas.length
                    + " líneas (máximo recomendado: " + MAX_LINEAS_RECOMENDADAS + ").");
        }

        return alertas;
    }

    private boolean esCierreInmediato(String[] lineas, int indiceInicio) {
        for (int j = indiceInicio; j < lineas.length; j++) {
            String siguiente = lineas[j];
            if (siguiente == null || siguiente.trim().isEmpty()) {
                continue;
            }
            return siguiente.trim().startsWith("}");
        }
        return false;
    }
}
