package paquete.proyecto_2_lenguajes;

import java.util.*;
import Paquete_Token.*;
import static Paquete_Token.TipoToken.FIN;

public class AutomataPila {

    private List<Token> tokens;
    private int index = 0;
    private boolean sinError = true;

    private final String[] noTerminales = {"P", "L", "S", "T", "D", "A", "E", "EX", "EX'", "TER", "TER'", "F"};
    private final String[] terminales = {"IDENTIFICADOR", "=", "ENTERO", "DECIMAL", "+", "-", "*", "/", ";", "$",
        "(", ")", "CADENA", "numero", "cadena", "entero", "ESCRIBIR", "DEFINIR", "COMO"};
    private ArrayList<Variable> variables = new ArrayList<>();
    private ArrayList<String> errores = new ArrayList<>();
    private boolean estaDefiniendo = false;
    private boolean estaAsignando = false;
    private String idVariable;
    //Esta variable sirve para guardar el nombre de una variable a la que se le quiere asignar un valor

    private final String[][] tabla = new String[noTerminales.length][terminales.length];

    public AutomataPila(List<Token> tokens) {
        this.tokens = tokens;
        inicializarTabla();
    }

    private void inicializarTabla() {

        // Inicializar todo con ERROR
        for (int i = 0; i < noTerminales.length; i++) {
            Arrays.fill(tabla[i], "ERROR");
        }

        // P → L
        set("P", "DEFINIR", "L");
        set("P", "IDENTIFICADOR", "L");
        set("P", "ESCRIBIR", "L");
        set("P", "$", "ε");

        // L → S L | ε
        set("L", "DEFINIR", "S L");
        set("L", "IDENTIFICADOR", "S L");
        set("L", "ESCRIBIR", "S L");
        set("L", "$", "ε");

        // S → D | A | E
        set("S", "DEFINIR", "D");
        set("S", "IDENTIFICADOR", "A");
        set("S", "ESCRIBIR", "E");

        // D → DEFINIR IDENTIFICADOR COMO T ;
        set("D", "DEFINIR", "DEFINIR IDENTIFICADOR COMO T ;");

        // T → entero | numero | cadena
        set("T", "numero", "numero");
        set("T", "cadena", "cadena");
        set("T", "entero", "entero");

        // A → INDENTIFICADOR = EX ;
        set("A", "IDENTIFICADOR", "IDENTIFICADOR = EX ;");

        // E → ESCRIBIR ( EX ) ;
        set("E", "ESCRIBIR", "ESCRIBIR ( EX ) ;");

        // EX → TER EX'
        set("EX", "IDENTIFICADOR", "TER EX'");
        set("EX", "(", "TER EX'");
        set("EX", "DECIMAL", "TER EX'");
        set("EX", "CADENA", "TER EX'");
        set("EX", "ENTERO", "TER EX'");

        // EX' → + TER EX' | - TER EX' | ε
        set("EX'", "+", "+ TER EX'");
        set("EX'", "-", "- TER EX'");
        set("EX'", ")", "ε");
        set("EX'", ";", "ε");

        // TER → F TER'
        set("TER", "IDENTIFICADOR", "F TER'");
        set("TER", "(", "F TER'");
        set("TER", "DECIMAL", "F TER'");
        set("TER", "CADENA", "F TER'");
        set("TER", "ENTERO", "F TER'");

        // TER' → * F TER' | / F TER' | ε
        set("TER'", "+", "ε");
        set("TER'", "-", "ε");
        set("TER'", "*", "* F TER'");
        set("TER'", "/", "/ F TER'");
        set("TER'", ")", "ε");
        set("TER'", ";", "ε");

        // F → ENTERO | DECIMAL | CADENA | IDENTIFICADOR | ( EX )
        set("F", "IDENTIFICADOR", "IDENTIFICADOR");
        set("F", "(", "( EX )");
        set("F", "DECIMAL", "DECIMAL");
        set("F", "CADENA", "CADENA");
        set("F", "ENTERO", "ENTERO");

    }

    private void set(String noTerminal, String terminal, String produccion) {
        int i = obtenerIndice(noTerminales, noTerminal);
        int j = obtenerIndice(terminales, terminal);
        if (i != -1 && j != -1) {
            tabla[i][j] = produccion;
        }

    }

    private int obtenerIndice(String[] arr, String val) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(val)) {
                return i;
            }
        }
        return -1;
    }

    private String obtenerTipoToken() {
        if (index < tokens.size()) {
            return devolverTipoToken(tokens.get(index).getTipoToken());
        }
        return "$";
    }

    private String devolverTipoToken(TipoToken tipo) {
        return switch (tipo) {
            case IDENTIFICADOR ->
                "IDENTIFICADOR";
            case IGUAL ->
                "=";
            case ENTERO ->
                "ENTERO";
            case DECIMAL ->
                "DECIMAL";
            case PCOMA ->
                ";";
            case MAS ->
                "+";
            case MENOS ->
                "-";
            case POR ->
                "*";
            case DIVISION ->
                "/";
            case FIN ->
                "$";
            case PARENTESIS_AB ->
                "(";
            case PARENTESIS_CE ->
                ")";
            case CADENA ->
                "CADENA";
            case numero ->
                "numero";
            case cadena ->
                "cadena";
            case entero ->
                "entero";
            case ESCRIBIR ->
                "ESCRIBIR";
            case escribir ->
                "ESCRIBIR";
            case DEFINIR ->
                "DEFINIR";
            case COMO ->
                "COMO";
            default ->
                "ERROR";
        };
    }

    public boolean leer() {

        Stack<String> pila = new Stack<>();
        pila.push("$");
        pila.push("P");

        System.out.printf("%-45s %-20s %-30s%n", "PILA", "ENTRADA", "ACCIÓN");
        System.out.println("--------------------------------------------------------------------------------------");

        while (!pila.isEmpty() && sinError) {

            String cima = pila.peek();
            String tokenActual = obtenerTipoToken();

            if (cima.equals("D")) {
                System.out.println("SE ESTA DEFINIENDO UNA VARIABLE");
                estaDefiniendo = true;
            }

            if (cima.equals("A")) {
                System.out.println("SE ESTA ASIGNANDO UN VALOR A UNA VARIABLE");
                estaAsignando = true;

            }

            if (cima.equals("E")) {
                System.out.println("SE ESTA ESCRIBIENDO...");
            }

            if (estaDefiniendo) {
                if (tokenActual.equals("IDENTIFICADOR")) {
                    if (buscarVariableExistente(tokens.get(index).getLexema())) {
                        String error = "Error: variable " + tokens.get(index).getLexema() + " duplicada";
                        errores.add(error);
                        sinError = false;
                    } else {
                        Variable nuevaVariable = new Variable(tokens.get(index).getLexema());
                        variables.add(nuevaVariable);
                    }

                }

                if (tokenActual.equals("entero") || tokenActual.equals("numero") || tokenActual.equals("cadena")) {
                    variables.get(variables.size() - 1).setTipo(tokens.get(index).getTipoToken());
                    estaDefiniendo = false;//marca el final de la definicion de una variable
                }
            }

            if (estaAsignando) {
                if (tokenActual.equals("IDENTIFICADOR")) {
                    if (!buscarVariableExistente(tokens.get(index).getLexema())) {//si la variable no esxiste
                        String error = "Error: variable " + tokens.get(index).getLexema() + " inexistente";
                        errores.add(error);
                        sinError = false;
                    }
                    idVariable = tokens.get(index).getLexema();//guardo la variable que se usara despues
                }

                if (tokens.get(index - 1).getLexema().equals("=")) {//verifica si el token anterior era un igual
                    asignarValor(tokens.get(index));
                }
            }

            System.out.printf("%-45s %-20s ", pila.toString(), tokenActual);

            if (esTerminal(cima)) {
                if (cima.equals(tokenActual)) {
                    pila.pop();
                    index++;
                    System.out.println("match(" + tokenActual + ")");
                } else {
                    String error = "Error en (" + tokens.get(index).getPosicion() + "): cerca de '" + tokens.get(index).getLexema() + "' se esperaba: '" + cima + "'";
                    System.out.println(error);
                    errores.add(error);
                    sinError = false;

                }
            } else {
                int i = obtenerIndice(noTerminales, cima);
                int j = obtenerIndice(terminales, tokenActual);
                if (i == -1 || j == -1) {
                    System.out.println(" Error: símbolo no reconocido");
                    sinError = false;

                }

                String produccion = tabla[i][j];
                if (produccion.equals("ERROR")) {
                    System.out.println("Error: no hay regla para [" + cima + ", " + tokenActual + "]");
                    sinError = false;

                }

                pila.pop();

                if (!produccion.equals("ε")) {
                    String[] simbolos = produccion.trim().split("\\s+");
                    for (int k = simbolos.length - 1; k >= 0; k--) {
                        pila.push(simbolos[k]);
                    }
                }

                System.out.println(cima + " -> " + produccion);
            }
        }

        if (sinError) {
            System.out.println("\n Análisis sintáctico exitoso");

        } else {
            variables.clear();
            return true;
        }

        //System.out.println("Variables: " +variables.getLast().getId());
        return false;
    }

    private boolean esTerminal(String simbolo) {
        return Arrays.asList("IDENTIFICADOR", "=", "ENTERO", "DECIMAL", "+", "-", "*", "/", ";", "$",
                "(", ")", "CADENA", "numero", "cadena", "entero", "ESCRIBIR", "DEFINIR", "COMO").contains(simbolo);
    }

    public ArrayList<Variable> getVariables() {
        return variables;
    }

    public void setVariables(ArrayList<Variable> variables) {
        this.variables = variables;
    }

    public List<Token> getTokens() {
        return tokens;
    }

    public void setTokens(List<Token> tokens) {
        this.tokens = tokens;
    }

    public ArrayList<String> getErrores() {
        return errores;
    }

    private boolean buscarVariableExistente(String id) {

        for (Variable v : variables) {
            if (v.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private Variable obtenerVarible(String id) {

        for (Variable v : variables) {
            if (v.getId().equals(id)) {
                return v;
            }
        }
        return null;
    }

    private void asignarValor(Token token) {
        System.out.println("se quiere asignar el valor " + token.getLexema() + " a la variable " + idVariable);

        Variable var = obtenerVarible(idVariable);
        String tipoVar = var.getTipo().name();
        String tipoVar2 = token.getTipoToken().name();

        if ("IDENTIFICADOR".equals(tipoVar2)) {
            if (buscarVariableExistente(token.getLexema())) {
                Variable var2 = obtenerVarible(token.getLexema());

                if (var.getTipo().numero.equals(var2.getTipo().name())) {//si las dos variables son del mismo tipo
                    var.setValor(var2.getValor());
                    estaAsignando = false;
                }
            }
        } else if (tipoVar.equalsIgnoreCase(tipoVar2)) {//si es una cadena o entero
            var.setValor(token.getLexema());
            estaAsignando = false;

        } else if (tipoVar.equals("numero") && (tipoVar2.equals("DECIMAL") || tipoVar2.equals("ENTERO"))) {
            var.setValor(token.getLexema());
            estaAsignando = false;

        } else {
            String error = "ERROR al asignar el valor "+token.getLexema()+" a la variable "+idVariable;
            System.out.println(error);
            errores.add(error);
            sinError = false;
        }

    }
}
