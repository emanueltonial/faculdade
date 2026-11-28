import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class CadastroVeiculos extends javax.swing.JInternalFrame {
    private ArrayList<Veiculo> listaVeiculos = new ArrayList<>();
     
    public CadastroVeiculos() {
        initComponents();
        DefaultTableModel modelo = (DefaultTableModel) tblListaVeiculos.getModel();
        modelo.setRowCount(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDigitacaoVeiculos = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        lblModelo = new javax.swing.JLabel();
        lblAno = new javax.swing.JLabel();
        lblValorEmReais = new javax.swing.JLabel();
        lblCotacaoDoDolar = new javax.swing.JLabel();
        lblValorEmDolares = new javax.swing.JLabel();
        btnAdicionarVeiculoLista = new javax.swing.JButton();
        tfdCodigo = new javax.swing.JTextField();
        tfdModelo = new javax.swing.JTextField();
        tfdAno = new javax.swing.JTextField();
        tfdValorEmReais = new javax.swing.JTextField();
        tfdCotacaoDoDolar = new javax.swing.JTextField();
        tfdValorEmDolares = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblListaVeiculos = new javax.swing.JTable();
        btnGravarListaVeiculos = new javax.swing.JButton();

        setTitle("Cadastro de Lista de Veiculos");

        lblDigitacaoVeiculos.setFont(new java.awt.Font("Adwaita Sans", 0, 18)); // NOI18N
        lblDigitacaoVeiculos.setText("Digitacao dos Veiculos:");

        lblCodigo.setText("Codigo: ");

        lblModelo.setText("Modelo:");

        lblAno.setText("Ano:");

        lblValorEmReais.setText("Valor em reais:");

        lblCotacaoDoDolar.setText("Cotacao do dolar:");

        lblValorEmDolares.setText("Valor em dolares:");

        btnAdicionarVeiculoLista.setText("Adicionar veiculo na lista");
        btnAdicionarVeiculoLista.addActionListener(this::btnAdicionarVeiculoListaActionPerformed);

        tfdCodigo.addActionListener(this::tfdCodigoActionPerformed);

        tfdValorEmReais.addActionListener(this::tfdValorEmReaisActionPerformed);

        tfdCotacaoDoDolar.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfdCotacaoDoDolarFocusLost(evt);
            }
        });

        tfdValorEmDolares.addActionListener(this::tfdValorEmDolaresActionPerformed);

        jLabel1.setFont(new java.awt.Font("Adwaita Sans", 0, 18)); // NOI18N
        jLabel1.setText("Lista de Veiculos:");

        tblListaVeiculos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Codigo", "Modelo do Veiculo", "Ano", "Valores em Reais", "Cotacao do Dolar", "Valor em dolares"
            }
        ));
        jScrollPane1.setViewportView(tblListaVeiculos);

        btnGravarListaVeiculos.setText("Gravar Lista de Veiculos");
        btnGravarListaVeiculos.addActionListener(this::btnGravarListaVeiculosActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnGravarListaVeiculos)
                .addGap(165, 165, 165))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 832, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblValorEmDolares)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(tfdValorEmDolares, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(65, 65, 65)
                                .addComponent(btnAdicionarVeiculoLista))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(lblCotacaoDoDolar)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(tfdCotacaoDoDolar))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(lblValorEmReais)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(tfdValorEmReais))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(lblAno)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(tfdAno))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblModelo)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(tfdModelo))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblCodigo)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(tfdCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblDigitacaoVeiculos))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)))
                .addContainerGap(177, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblDigitacaoVeiculos)
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCodigo)
                    .addComponent(tfdCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblModelo)
                    .addComponent(tfdModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAno)
                    .addComponent(tfdAno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblValorEmReais)
                    .addComponent(tfdValorEmReais, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCotacaoDoDolar)
                    .addComponent(tfdCotacaoDoDolar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblValorEmDolares)
                    .addComponent(tfdValorEmDolares, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdicionarVeiculoLista))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(btnGravarListaVeiculos)
                .addGap(415, 415, 415))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tfdCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfdCodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfdCodigoActionPerformed

    private void tfdValorEmReaisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfdValorEmReaisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfdValorEmReaisActionPerformed

    private void tfdValorEmDolaresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfdValorEmDolaresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfdValorEmDolaresActionPerformed

    private void btnGravarListaVeiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravarListaVeiculosActionPerformed
         if (listaVeiculos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Lista de veiculos sem registros!");
            return;
        }

        if (BD.getConnection()) {
            int quantidadeVeiculos = 0;

            
            for (Veiculo veiculo : listaVeiculos) {
                String sql = "INSERT INTO LocadoraVeiculos.Veiculos "
                           + "(Codigo, Modelo, Ano, ValorCarro, CotacaoDolar) VALUES ("
                           + veiculo.getCodigo() + ", '"
                           + veiculo.getModelo() + "', "
                           + veiculo.getAno() + ", "
                           + veiculo.getValorReais() + ", "
                           + veiculo.getCotacaoDolar() + ")";
                quantidadeVeiculos = quantidadeVeiculos + BD.runSQL(sql);
            }

            BD.close();
            JOptionPane.showMessageDialog(null, quantidadeVeiculos + " veiculo gravado na tabela Veiculos!");

            
            if (quantidadeVeiculos == listaVeiculos.size()) {
                listaVeiculos.clear();
                DefaultTableModel modeloTabela = (DefaultTableModel) tblListaVeiculos.getModel();
                modeloTabela.setRowCount(0);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Nao foi possivel conectar ao banco de dados!");
        }
    }//GEN-LAST:event_btnGravarListaVeiculosActionPerformed

    private void btnAdicionarVeiculoListaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarVeiculoListaActionPerformed
        int codigo = Integer.parseInt(tfdCodigo.getText());
        String modelo = tfdModelo.getText();
        int ano = Integer.parseInt(tfdAno.getText());
        double valorReais = Double.parseDouble(tfdValorEmReais.getText());
        double cotacaoDolar = Double.parseDouble(tfdCotacaoDoDolar.getText());
        double valorDolares = valorReais / cotacaoDolar;

        
        Veiculo veiculo = new Veiculo(codigo, modelo, ano, valorReais, cotacaoDolar, valorDolares);
        listaVeiculos.add(veiculo);
        
        DefaultTableModel modeloTabela = (DefaultTableModel) tblListaVeiculos.getModel();
        modeloTabela.addRow(new Object[]{
            veiculo.getCodigo(),
            veiculo.getModelo(),
            veiculo.getAno(),
            veiculo.getValorReais(),
            veiculo.getCotacaoDolar(),
            veiculo.getValorDolares()
        });
        
        tfdCodigo.setText("");
        tfdModelo.setText("");
        tfdAno.setText("");
        tfdValorEmReais.setText("");
        tfdCotacaoDoDolar.setText("");
        tfdValorEmDolares.setText("");
        tfdCodigo.requestFocus();

    }//GEN-LAST:event_btnAdicionarVeiculoListaActionPerformed

    private void tfdCotacaoDoDolarFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfdCotacaoDoDolarFocusLost
        if (!tfdValorEmReais.getText().isEmpty() && !tfdCotacaoDoDolar.getText().isEmpty()) {
            double valorReais = Double.parseDouble(tfdValorEmReais.getText());
            double cotacaoDolar = Double.parseDouble(tfdCotacaoDoDolar.getText());
            double valorDolares = valorReais / cotacaoDolar;
            tfdValorEmDolares.setText(String.valueOf(valorDolares));
        }
    }//GEN-LAST:event_tfdCotacaoDoDolarFocusLost


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarVeiculoLista;
    private javax.swing.JButton btnGravarListaVeiculos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAno;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblCotacaoDoDolar;
    private javax.swing.JLabel lblDigitacaoVeiculos;
    private javax.swing.JLabel lblModelo;
    private javax.swing.JLabel lblValorEmDolares;
    private javax.swing.JLabel lblValorEmReais;
    private javax.swing.JTable tblListaVeiculos;
    private javax.swing.JTextField tfdAno;
    private javax.swing.JTextField tfdCodigo;
    private javax.swing.JTextField tfdCotacaoDoDolar;
    private javax.swing.JTextField tfdModelo;
    private javax.swing.JTextField tfdValorEmDolares;
    private javax.swing.JTextField tfdValorEmReais;
    // End of variables declaration//GEN-END:variables
}
