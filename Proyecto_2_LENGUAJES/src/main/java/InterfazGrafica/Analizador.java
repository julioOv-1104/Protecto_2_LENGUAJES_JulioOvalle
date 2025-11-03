package InterfazGrafica;

import Paquete_Token.Token;
import Jflex.*;
import Paquete_Token.Variable;
import java.awt.Color;
import java.io.StringReader;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.JTextPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import paquete.proyecto_2_lenguajes.*;

public class Analizador extends javax.swing.JFrame {
    
    private StyledDocument documento;
    private StyledDocument documentoBusqueda;
    private Lexer analizadorFlex = new Lexer();
    private boolean actualizando = false;
//sirve para decirle al document listener que ya se está analizando el texto y que no lo haga otra vez

    //Estilos
    private SimpleAttributeSet colorNumeros;
    private SimpleAttributeSet colorDecimales;
    private SimpleAttributeSet colorReservadas;
    private SimpleAttributeSet colorIdentificadores;
    private SimpleAttributeSet colorComentarios;
    private SimpleAttributeSet colorOperdaores;
    private SimpleAttributeSet colorAgrupacion;
    private SimpleAttributeSet colorError;
    private SimpleAttributeSet colorDefalult;
    
    private ArrayList<Variable> variablesEncontradas = new ArrayList<>();
    
    public Analizador() {
        initComponents();
        areaTexto.addCaretListener(e -> obtenerPosicionPuntero());
        setTitle("Analizador");
        
        setLocationRelativeTo(null);
        setResizable(false);
        documento = areaTexto.getStyledDocument();
        documentoBusqueda = segundaArea.getStyledDocument();
        prepararColores();
        
        areaTexto.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                analizar();
            }
            
            @Override
            public void removeUpdate(DocumentEvent e) {
                analizar();
            }
            
            @Override
            public void changedUpdate(DocumentEvent e) {
                analizar();
            }
            
        });
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        vistaEscritorio = new javax.swing.JDesktopPane();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        txtAreaErrores = new javax.swing.JTextArea();
        textBusqueda = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        btnEscribir = new javax.swing.JButton();
        btnAnalizar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        areaTexto = new javax.swing.JTextPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        segundaArea = new javax.swing.JTextPane();
        lblPosicion = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtAreaVariables = new javax.swing.JTextArea();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuCargar = new javax.swing.JMenu();
        itemCargar = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Errores sintacticos");

        txtAreaErrores.setColumns(20);
        txtAreaErrores.setRows(5);
        jScrollPane8.setViewportView(txtAreaErrores);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnEscribir.setText("Escribir");
        btnEscribir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEscribirActionPerformed(evt);
            }
        });

        btnAnalizar.setText("Analizar");
        btnAnalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnalizarActionPerformed(evt);
            }
        });

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        jScrollPane1.setViewportView(areaTexto);

        jScrollPane2.setViewportView(segundaArea);

        lblPosicion.setText("Posicion del puntero: ");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Variables");

        txtAreaVariables.setColumns(20);
        txtAreaVariables.setRows(5);
        jScrollPane3.setViewportView(txtAreaVariables);

        vistaEscritorio.setLayer(jLabel3, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(jScrollPane8, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(textBusqueda, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnBuscar, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnEscribir, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnAnalizar, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnGuardar, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(jScrollPane1, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(jScrollPane2, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(lblPosicion, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(jLabel1, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(jScrollPane3, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout vistaEscritorioLayout = new javax.swing.GroupLayout(vistaEscritorio);
        vistaEscritorio.setLayout(vistaEscritorioLayout);
        vistaEscritorioLayout.setHorizontalGroup(
            vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vistaEscritorioLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(vistaEscritorioLayout.createSequentialGroup()
                                .addComponent(textBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnBuscar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnEscribir)
                                .addGap(18, 18, 18)
                                .addComponent(lblPosicion, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(btnGuardar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnAnalizar))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, vistaEscritorioLayout.createSequentialGroup()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 519, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 282, Short.MAX_VALUE))))
                        .addGap(0, 11, Short.MAX_VALUE))
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 518, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(vistaEscritorioLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(0, 158, Short.MAX_VALUE))
                            .addComponent(jScrollPane8))))
                .addContainerGap())
        );
        vistaEscritorioLayout.setVerticalGroup(
            vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vistaEscritorioLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(textBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscar)
                            .addComponent(btnEscribir)
                            .addComponent(lblPosicion)))
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAnalizar)
                            .addComponent(btnGuardar))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3)))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(vistaEscritorio)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(vistaEscritorio)
        );

        menuCargar.setText("Cargar Texto");

        itemCargar.setText("Cargar Archivo");
        itemCargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemCargarActionPerformed(evt);
            }
        });
        menuCargar.add(itemCargar);

        jMenuBar1.add(menuCargar);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemCargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCargarActionPerformed
        
        IFCargarArchivo cargar = new IFCargarArchivo(this);
        vistaEscritorio.add(cargar);
        cargar.show();

    }//GEN-LAST:event_itemCargarActionPerformed

    private void btnAnalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnalizarActionPerformed
        analizar();
        mostrarReportes();
    }//GEN-LAST:event_btnAnalizarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        ExportarTexto exportar = new ExportarTexto();
        try {
            String texto = documento.getText(0, documento.getLength());
            
            if (texto.isBlank()) {
                JOptionPane.showMessageDialog(null, "No hay texto para guardar",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                exportar.guardarTextoEnArchivo(texto);
            }
            
        } catch (Exception e) {
            System.out.println("ERROR AL OBTENER TEXTO PARA IMPORTAR");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String textoBuscado = textBusqueda.getText();
        analizarTextoEntrada();
        buscarPatron(textoBuscado);
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEscribirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEscribirActionPerformed

    }//GEN-LAST:event_btnEscribirActionPerformed
    
    private void analizarTextoEntrada() {
        
        analizadorFlex.getTokens().clear();//limpiar las listas antes de analizar
        analizadorFlex.getListaErrores().clear();
        analizadorFlex.getListaValidos().clear();
        String textoEscrito = "";
        try {
            textoEscrito = documento.getText(0, documento.getLength());//obtiene el texto ingresado

            if (textoEscrito.isBlank()) {
                JOptionPane.showMessageDialog(null, "No hay texto para analizar",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                
                Lexer analizadorTemporal = new Lexer(new StringReader(textoEscrito));
                analizadorTemporal.yylex();//analiza con la logica generada en el archivo .flex
                analizadorFlex.setListaTokens(analizadorTemporal.getTokens());
                analizadorFlex.setListaErrores(analizadorTemporal.getListaErrores());
                analizadorFlex.setListaValidos(analizadorTemporal.getListaValidos());
            }
        } catch (Exception e) {
            System.out.println("ERROR AL ANALIZAR TEXTO INGRESADO");
            e.printStackTrace();
        }
        
    }
    
    private void mostrarReportes() {
        
        if (analizadorFlex.getListaErrores().isEmpty()) {
            //si la lista de errores está vacia muestra el reporte de tokens
            ReporteTokens tokens = new ReporteTokens(analizadorFlex.getTokens());
            tokens.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            tokens.setVisible(true);
            AutomataPila automata = new AutomataPila(analizadorFlex.getListaValidos());
            
            automata.leer();
            
            variablesEncontradas.clear();
            variablesEncontradas.addAll(automata.getVariables());
            
            mostrarInformacionSintactica(variablesEncontradas, automata.getErrores());
            
        } else {
            //si la lista no está vacia muestra el reporte de errores
            ReporteErrores errores = new ReporteErrores(analizadorFlex.getListaErrores());
            errores.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            errores.setVisible(true);
        }
        
        analizadorFlex.getListaErrores().clear();
        analizadorFlex.getTokens().clear();
        
    }
    
    private void mostrarInformacionSintactica(ArrayList<Variable> variables, ArrayList<String> errores) {
        txtAreaVariables.setText("");
        txtAreaErrores.setText("");
        
        if (!variables.isEmpty()) {
            
            for (Variable v : variables) {
                txtAreaVariables.append("Variable: '" + v.getId() + "', Valor: '" + v.getValor() + "'\n");
                System.out.println("Variable: '" + v.getId() + "', Valor: '" + v.getValor() + "'\n");
            }
            
        }
        
        if (!errores.isEmpty()) {
     
            for (String e : errores) {
                txtAreaErrores.append(e + "\n");
            }
        }
        
    }
    
    private void analizar() {
        
        if (actualizando) {
            return;
        }
        actualizando = true;
        
        try {

            analizarTextoEntrada();
            escribirTextoAnalizado();

        } catch (Exception e) {
            System.out.println("ERROR AL ANALIZAR EL TEXTO EN TIEMPO REAL");
            e.printStackTrace();
        }
        
        actualizando = false;

    }
    
    private void buscarPatron(String texto) {
        
        ArrayList<Token> lista = new ArrayList<>();
        lista = analizadorFlex.getTokens();
        
        try {
            
            documentoBusqueda.remove(0, documentoBusqueda.getLength());
            
            for (Token token : lista) {
                
                if (texto.trim().equals(token.getLexema().trim())) {//el .trim es para borrar espacios al principio o al finalS
                    documentoBusqueda.insertString(documentoBusqueda.getLength(), token.getLexema(), colorError);
                    //pinta de rojo si encuentra el texto 
                } else {
                    documentoBusqueda.insertString(documentoBusqueda.getLength(), token.getLexema(), colorDecimales);
                }
                
            }
        } catch (Exception e) {
            System.out.println("ERROR AL REESCRIBIR EL TEXTO");
        }
        
    }
    
    private void prepararColores() {
        Color cafe = new Color(111, 78, 55);
        Color verdeOscuro = new Color(28, 86, 49);
        Color morado = new Color(160, 32, 240);
        
        colorReservadas = new SimpleAttributeSet();
        StyleConstants.setForeground(colorReservadas, Color.BLUE);
        
        colorIdentificadores = new SimpleAttributeSet();
        StyleConstants.setForeground(colorIdentificadores, cafe);
        
        colorNumeros = new SimpleAttributeSet();
        StyleConstants.setForeground(colorNumeros, Color.GREEN);
        
        colorDecimales = new SimpleAttributeSet();
        StyleConstants.setForeground(colorDecimales, Color.BLACK);
        
        colorDefalult = new SimpleAttributeSet();
        StyleConstants.setForeground(colorDefalult, Color.BLACK);
        
        colorComentarios = new SimpleAttributeSet();
        StyleConstants.setForeground(colorComentarios, verdeOscuro);
        
        colorOperdaores = new SimpleAttributeSet();
        StyleConstants.setForeground(colorOperdaores, Color.YELLOW);
        
        colorAgrupacion = new SimpleAttributeSet();
        StyleConstants.setForeground(colorAgrupacion, morado);
        
        colorError = new SimpleAttributeSet();
        StyleConstants.setForeground(colorError, Color.RED);
        
    }
    
    private void obtenerPosicionPuntero() {
        
        try {
            int posicion = areaTexto.getCaretPosition();//obtiene la posicion del puntero

            //la fila es la cantidad de saltos de linea antes de "posicion"
            int fila = areaTexto.getDocument().getDefaultRootElement().getElementIndex(posicion) + 1;
            
            int inicioLinea = areaTexto.getDocument().getDefaultRootElement().getElement(fila - 1).getStartOffset();
            int columna = posicion - inicioLinea + 1;
            
            lblPosicion.setText("Posicion del puntero: (" + fila + "," + columna + ")");
            
        } catch (Exception e) {
            System.out.println("ERROR AL OBTENER LA POSICION DEL PUNTERO");
            e.printStackTrace();
        }
        
    }
    
    private void escribirTextoAnalizado() {
        
        ArrayList<Token> lista = new ArrayList<>(analizadorFlex.getTokens());
        // lista = analizadorFlex.getTokens();

        StyledDocument doc = (StyledDocument) areaTexto.getDocument();
        String texto = areaTexto.getText();
        
        try {

            //documento.remove(0, documento.getLength());//limpia el documento
            doc.setCharacterAttributes(0, texto.length(), colorDefalult, true);
            
            int posicion = 0;//marca la posicion en donde está el token que se está coloreando
            for (Token token : lista) {
                
                SimpleAttributeSet color = pintarTexto(token);
                doc.setCharacterAttributes(posicion, token.getLexema().length(), color, false);
                posicion += token.getLexema().length();
                
            }
        } catch (Exception e) {
            System.out.println("ERROR AL REESCRIBIR EL TEXTO");
            //e.printStackTrace();
        }
        
    }
    
    private SimpleAttributeSet pintarTexto(Token token) {
        
        String tipo = token.getTipoToken().name();
        SimpleAttributeSet color = colorDefalult;//lo pinta de negro por defecto

        try {
            
            if ("ENTERO".equals(tipo)) {
                color = colorNumeros;
                
            } else if (token.verificarPalabraReservada(tipo)) {//verifica si el token es alguno de las palabras reservadas
                color = colorReservadas;
                
            } else if ("IDENTIFICADOR".equals(tipo)) {
                color = colorIdentificadores;
                
            } else if ("DECIMAL".equals(tipo)) {
                color = colorDecimales;
                
            } else if ("COMENTARIO_LINEA".equals(tipo) || "COMENTARIO_BLOQUE".equals(tipo)) {
                color = colorComentarios;
                
            } else if ("OPERADOR".equals(tipo) || "MAS".equals(tipo) || "MENOS".equals(tipo) || "POR".equals(tipo)
                    || "DIVISION".equals(tipo) || "IGUAL".equals(tipo)) {
                color = colorOperdaores;
                
            } else if ("AGRUPACION".equals(tipo) || "PARENTESIS_AB".equals(tipo) || "PARENTESIS_CE".equals(tipo)) {
                color = colorAgrupacion;
                
            } else if ("ERROR".equals(tipo)) {
                color = colorError;
                
            }
            return color;

            //documento.insertString(documento.getLength(), token.getLexema(), color);
        } catch (Exception e) {
            System.out.println("ERROR AL PINTAR TOKENS");
            e.printStackTrace();
        }
        return color;
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextPane areaTexto;
    private javax.swing.JButton btnAnalizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEscribir;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JMenuItem itemCargar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JLabel lblPosicion;
    private javax.swing.JMenu menuCargar;
    private javax.swing.JTextPane segundaArea;
    private javax.swing.JTextField textBusqueda;
    private javax.swing.JTextArea txtAreaErrores;
    private javax.swing.JTextArea txtAreaVariables;
    private javax.swing.JDesktopPane vistaEscritorio;
    // End of variables declaration//GEN-END:variables

    public JTextPane getAreaTexto() {
        return areaTexto;
    }
    
    public void setTextA(JTextPane TextA) {
        this.areaTexto = TextA;
    }
    
    public JTextPane getSegundaArea() {
        return segundaArea;
    }
    
    public void setSegundaArea(JTextPane segundaArea) {
        this.segundaArea = segundaArea;
    }
    
}
