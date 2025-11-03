
/*CABECERA*/
package Jflex;
import Paquete_Token.*;
import java.util.ArrayList;

%%
/*CONFIGURACIONES*/
%class Lexer
%public
%unicode
%line
%column
%type Token

/*CODIGO JAVA*/
%{
    private ArrayList<Token> tokens = new ArrayList<>();
    private ArrayList<Token> listaErrores = new ArrayList<>();
    private ArrayList<Token> listaValidos = new ArrayList<>();

    public Lexer() {
    }

    public void guardarToken(Token t) {
        tokens.add(t);
        if (t.getTipoToken().name().equals("ERROR")) {
            listaErrores.add(t);
        }

        if (!t.getTipoToken().name().equals("ESPACIO") && !t.getTipoToken().name().equals("SALTO_LINEA")) {
            listaValidos.add(t);
        }
    }

    public ArrayList<Token> getTokens() {
        return tokens;
    }

    public ArrayList<Token> getListaErrores() {
        return listaErrores;
    }

    public void setListaTokens(ArrayList<Token> lista) {
        this.tokens = lista;
    }

    public void setListaErrores(ArrayList<Token> lista) {
        this.listaErrores = lista;
    }

    public ArrayList<Token> getListaValidos() {
        return listaValidos;
    }
    
    public void setListaValidos(ArrayList<Token> lista) {
        this.listaValidos = lista;
    }




%}

/*EXPRESIONES REGULARES*/
LETRA = [A-Za-z]

DIGITO = [0-9]
NUMERO = 0 | [1-9]{DIGITO}*|[1-9]{DIGITO}*[ ]
DECIMAL = {DIGITO}+(\.{DIGITO}+)
PUNTUACION = [.|,|;|:]
OPERADOR = [+|-|*|/|%|=]
AGRUPACION = [(|)|[|]|{|}]
IDENTIFICADOR = {LETRA}+({LETRA}|{NUMERO})*


CADENA = \"([^\"\n])*\" 
CADENA_SIN_CERRAR = \"([^\"\n])* 
COMENT_LINEA = "//"[^\n]*
COMENT_BLOQUE = "/*"([^*]|\*+[^*/])*\*+"/"
COMENT_SIN_CERRAR = "/*"([^*]|\*+[^*/])*|"/*"([^*]|\*+[^*/])*\*|"/*"([^*]|\*+[^*/])*"/"
LineTerminator = \r|\n|\r\n
WhiteSpace     = {LineTerminator} | [ \t\f]

NumMal =  {DIGITO}+{LETRA}+                   // número seguido de letras (585f)
  | {DIGITO}+(\.{DIGITO}+)(\.{DIGITO}+)*         
  | {DIGITO}+\.(({LETRA})|[^0-9 \t\r\n+\-*/%=\(\)\[\]{};])  
  | \.{DIGITO}+ 

%%
/*ACCIONES*/
"+"                 {guardarToken(new Token(yytext(),TipoToken.MAS,(yyline+1),(yycolumn+1)));}
"-"                 {guardarToken(new Token(yytext(),TipoToken.MENOS,(yyline+1),(yycolumn+1)));}
"="                 {guardarToken(new Token(yytext(),TipoToken.IGUAL,(yyline+1),(yycolumn+1)));}
"*"                 {guardarToken(new Token(yytext(),TipoToken.POR,(yyline+1),(yycolumn+1)));}
"/"                 {guardarToken(new Token(yytext(),TipoToken.DIVISION,(yyline+1),(yycolumn+1)));}
"("                 {guardarToken(new Token(yytext(),TipoToken.PARENTESIS_AB,(yyline+1),(yycolumn+1)));}
")"                 {guardarToken(new Token(yytext(),TipoToken.PARENTESIS_CE,(yyline+1),(yycolumn+1)));}
";"                 {guardarToken(new Token(yytext(),TipoToken.PCOMA,(yyline+1),(yycolumn+1)));}

"SI"                {guardarToken(new Token(yytext(),TipoToken.SI,(yyline+1),(yycolumn+1)));}
"si"                {guardarToken(new Token(yytext(),TipoToken.si,(yyline+1),(yycolumn+1)));}
"ENTONCES"          {guardarToken(new Token(yytext(),TipoToken.ENTONCES,(yyline+1),(yycolumn+1)));}
"entonces"          {guardarToken(new Token(yytext(),TipoToken.entonces,(yyline+1),(yycolumn+1)));}
"entero"            {guardarToken(new Token(yytext(),TipoToken.entero,(yyline+1),(yycolumn+1)));}
"numero"            {guardarToken(new Token(yytext(),TipoToken.numero,(yyline+1),(yycolumn+1)));}
"cadena"            {guardarToken(new Token(yytext(),TipoToken.cadena,(yyline+1),(yycolumn+1)));}
"ESCRIBIR"          {guardarToken(new Token(yytext(),TipoToken.ESCRIBIR,(yyline+1),(yycolumn+1)));}
"escribir"          {guardarToken(new Token(yytext(),TipoToken.escribir,(yyline+1),(yycolumn+1)));}
"DEFINIR"           {guardarToken(new Token(yytext(),TipoToken.DEFINIR,(yyline+1),(yycolumn+1)));}
"COMO"              {guardarToken(new Token(yytext(),TipoToken.COMO,(yyline+1),(yycolumn+1)));}

{PUNTUACION}        {guardarToken(new Token(yytext(),TipoToken.PUNTUACION,(yyline+1),(yycolumn+1)));}
{OPERADOR}          {guardarToken(new Token(yytext(),TipoToken.OPERADOR,(yyline+1),(yycolumn+1)));}
{AGRUPACION}        {guardarToken(new Token(yytext(),TipoToken.AGRUPACION,(yyline+1),(yycolumn+1)));}
{IDENTIFICADOR}     {guardarToken(new Token(yytext(),TipoToken.IDENTIFICADOR,(yyline+1),(yycolumn+1)));}
{NUMERO}            {guardarToken(new Token(yytext(),TipoToken.ENTERO,(yyline+1),(yycolumn+1)));}
{DECIMAL}           {guardarToken(new Token(yytext(),TipoToken.DECIMAL,(yyline+1),(yycolumn+1)));}

{NumMal}           {guardarToken(new Token(yytext(),TipoToken.ERROR,(yyline+1),(yycolumn+1)));}
{CADENA}            {guardarToken(new Token(yytext(),TipoToken.CADENA,(yyline+1),(yycolumn+1)));}
{COMENT_LINEA}      {guardarToken(new Token(yytext(),TipoToken.COMENTARIO_LINEA,(yyline+1),(yycolumn+1)));}
{COMENT_BLOQUE}     {guardarToken(new Token(yytext(),TipoToken.COMENTARIO_BLOQUE,(yyline+1),(yycolumn+1)));}
{CADENA_SIN_CERRAR} {guardarToken(new Token(yytext(),TipoToken.ERROR,(yyline+1),(yycolumn+1)));}
{COMENT_SIN_CERRAR} {guardarToken(new Token(yytext(),TipoToken.ERROR,(yyline+1),(yycolumn+1)));}
{LineTerminator}    {guardarToken(new Token(yytext(),TipoToken.SALTO_LINEA,(yyline+1),(yycolumn+1)));}
{WhiteSpace}        {guardarToken(new Token(yytext(),TipoToken.ESPACIO,(yyline+1),(yycolumn+1)));}
[^]                 {guardarToken(new Token(yytext(),TipoToken.ERROR,(yyline+1),(yycolumn+1)));}