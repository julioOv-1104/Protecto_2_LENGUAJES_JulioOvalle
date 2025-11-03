package Paquete_Token;

public class Token {

    private String lexema;
    private TipoToken tipoToken;
    private int fila, columna, cantidad;
    private String posicion;
    private TipoToken esperado;
    private String[] PALABRAS_RESERVADAS = {"SI", "si", "ENTONCES", "entonces", "entero", "numero", "cadena", "ESCRIBIR",
        "escribir", "DEFINIR", "COMO",};

    public Token(String lexema, TipoToken tipoToken) {
        this.lexema = lexema;
        this.tipoToken = tipoToken;
    }

    public Token(String lexema, TipoToken tipoToken, int fila, int columna) {
        this.lexema = lexema;
        this.tipoToken = tipoToken;
        this.fila = fila;
        this.columna = columna;
    }

    public void imprimir() {
        System.out.println("Token: " + tipoToken + ", Lexema: '" + lexema + "' (" + fila + "," + columna + ").");

    }

    public boolean verificarPalabraReservada(String tipo) {

        for (String t : PALABRAS_RESERVADAS) {
            if (tipo.equals(t)) {
                return true;
            }
        }
        return false;
    }

    public String getLexema() {
        return lexema;
    }

    public void setLexema(String lexema) {
        this.lexema = lexema;
    }

    public TipoToken getTipoToken() {
        return tipoToken;
    }

    public void setTipoToken(TipoToken tipoToken) {
        this.tipoToken = tipoToken;
    }

    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public TipoToken getEsperado() {
        return esperado;
    }

    public void setEsperado(TipoToken esperado) {
        this.esperado = esperado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getPosicion() {
        posicion = fila +","+columna;
        return posicion;
    }

    
}
