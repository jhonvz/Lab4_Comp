import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class AnalizadorLexico {
    private String codigoFuente;
    private int indice; 
    private List<String> tokens;

    private static final String PATRON_IDENTIFICADOR = "[a-zA-Z_][a-zA-Z0-9_]*";
    private static final String PATRON_NUMERO = "\\d+(\\.\\d+)?";
    private static final String PATRON_VAL = "\"[^\"]*\"";
    private static final String PATRON_OPERADOR_ARITMETICO = "[+\\-*/^]";
    private static final String PATRON_OPERADOR_LOGICO = "(\\*\\*|==|>=|<=|<>|::)";
    private static final String PATRON_ASIGNACION = "=";
    private static final String PATRON_AGRUPADOR = "[(){};]";
    
    private static final String[] PALABRAS_RESERVADAS = {"if", "else", "return"};

    public AnalizadorLexico(String codigoFuente) {
        this.codigoFuente = codigoFuente;
        this.indice = 0;
        this.tokens = new ArrayList<>();
    }

    private boolean esPalabraReservada(String lexema) {
        for (String palabra : PALABRAS_RESERVADAS) {
            if (palabra.equals(lexema)) {
                return true;
            }
        }
        return false;
    }

    public List<String> analizar() {
        while (indice < codigoFuente.length()) {
            char actual = codigoFuente.charAt(indice);

            if (Character.isWhitespace(actual)) {
                indice++;
                continue;
            }

            Matcher matcherOperadorLogico = Pattern.compile(PATRON_OPERADOR_LOGICO).matcher(codigoFuente.substring(indice));
            if (matcherOperadorLogico.find() && matcherOperadorLogico.start() == 0) {
                tokens.add(matcherOperadorLogico.group() + " - Operador lógico");
                indice += matcherOperadorLogico.group().length();
                continue;
            }
            Matcher matcherIdentificador = Pattern.compile(PATRON_IDENTIFICADOR).matcher(codigoFuente.substring(indice));
            if (matcherIdentificador.find() && matcherIdentificador.start() == 0) {
                String lexema = matcherIdentificador.group();
                if (esPalabraReservada(lexema)) {
                    tokens.add(lexema + " - Palabra reservada");
                } else {
                    tokens.add(lexema + " - Identificador");
                }
                indice += lexema.length();
                continue;
            }

            Matcher matcherNumero = Pattern.compile(PATRON_NUMERO).matcher(codigoFuente.substring(indice));
            if (matcherNumero.find() && matcherNumero.start() == 0) {
                tokens.add(matcherNumero.group() + " - Número");
                indice += matcherNumero.group().length();
                continue;
            }

            Matcher matcherVal = Pattern.compile(PATRON_VAL).matcher(codigoFuente.substring(indice));
            if (matcherVal.find() && matcherVal.start() == 0) {
                tokens.add(matcherVal.group() + " - valor token");
                indice += matcherVal.group().length();
                continue;
            }

            Matcher matcherOperadorAritmetico = Pattern.compile(PATRON_OPERADOR_ARITMETICO).matcher(codigoFuente.substring(indice));
            if (matcherOperadorAritmetico.find() && matcherOperadorAritmetico.start() == 0) {
                tokens.add(matcherOperadorAritmetico.group() + " - Operador aritmético");
                indice++;
                continue;
            }

            Matcher matcherAsignacion = Pattern.compile(PATRON_ASIGNACION).matcher(codigoFuente.substring(indice));
            if (matcherAsignacion.find() && matcherAsignacion.start() == 0) {
                tokens.add(matcherAsignacion.group() + " - Operador de asignación");
                indice++;
                continue;
            }

            Matcher matcherAgrupador = Pattern.compile(PATRON_AGRUPADOR).matcher(codigoFuente.substring(indice));
            if (matcherAgrupador.find() && matcherAgrupador.start() == 0) {
                tokens.add(matcherAgrupador.group() + " - Agrupador");
                indice++;
                continue;
            }

            tokens.add(actual + " - Error léxico");
            indice++;
        }
        return tokens;
    }
}
