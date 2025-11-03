package paquete.proyecto_2_lenguajes;

import Paquete_Token.Token;
import java.util.ArrayList;
import java.util.List;

public class GenerarReportes {

    public List<Token> contarTokens(List<Token> tokens) {

        List<Token> copia = new ArrayList<>();

        for (Token t : tokens) {//Crea una copia de la lista de tokens
            copia.add(t);
        }

        for (int i = 0; i < copia.size(); i++) {//recorre la lista copiada
            int cantidad = 0;
            for (int j = 0; j < tokens.size(); j++) {//compara la lista original con la copiada

                if (copia.get(i).getLexema().equals(tokens.get(j).getLexema())) {
                    cantidad++;
                    tokens.get(i).setCantidad(cantidad);
                    //va contando cuantas veces aparece el lexema en el textoy lo guarda 
                }

            }
        }
        return tokens;
    }

}
