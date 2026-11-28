import java.beans.PropertyVetoException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JDesktopPane;
import javax.swing.JOptionPane;

public class Tela extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Tela.class.getName());
    private JDesktopPane desktop = new JDesktopPane();
    
    public Tela() {
        initComponents();
        setContentPane(desktop);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        btnCadastrarVeiculos = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        btnGerarBancoDeDados = new javax.swing.JMenuItem();
        btnGerarTabelas = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        btnSair = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jMenu1.setText("Cadastrar");

        btnCadastrarVeiculos.setText("Veiculos");
        btnCadastrarVeiculos.addActionListener(this::btnCadastrarVeiculosActionPerformed);
        jMenu1.add(btnCadastrarVeiculos);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Geracao do Banco de Dados");

        btnGerarBancoDeDados.setText("Gerar banco de dados");
        btnGerarBancoDeDados.addActionListener(this::btnGerarBancoDeDadosActionPerformed);
        jMenu2.add(btnGerarBancoDeDados);

        btnGerarTabelas.setText("Gerar tabelas");
        btnGerarTabelas.addActionListener(this::btnGerarTabelasActionPerformed);
        jMenu2.add(btnGerarTabelas);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Saida do Sistema");

        btnSair.setText("Sair");
        btnSair.addActionListener(this::btnSairActionPerformed);
        jMenu3.add(btnSair);

        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 994, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 729, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCadastrarVeiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarVeiculosActionPerformed
        abrirCadastroVeiculos();
    }//GEN-LAST:event_btnCadastrarVeiculosActionPerformed

    private void btnGerarBancoDeDadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarBancoDeDadosActionPerformed
        gerarBancoDeDados();
    }//GEN-LAST:event_btnGerarBancoDeDadosActionPerformed

    private void btnGerarTabelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarTabelasActionPerformed
        gerarTabelaVeiculos();
    }//GEN-LAST:event_btnGerarTabelasActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSairActionPerformed
    
    // Metodos AUX
     
    public void gerarBancoDeDados() {
        Connection connection = null;
        Statement statement = null;
        try {
            Class.forName(BD.DRIVER);
            connection = DriverManager.getConnection(BD.URL, "root", "");
            statement = connection.createStatement();
            statement.executeUpdate("CREATE DATABASE LocadoraVeiculos");
            JOptionPane.showMessageDialog(null, "Banco de dados LocadoraVeiculos criado com sucesso!");
        } catch (ClassNotFoundException erro) {
            JOptionPane.showMessageDialog(null, "Driver JDBC não encontrado!");
            erro.printStackTrace();
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Não foi possível criar o banco de dados: " + erro.getMessage());
            erro.printStackTrace();
        } finally {
            try {
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException erro) {
                erro.printStackTrace();
            }
        }
    }
    

    public void gerarTabelaVeiculos() {
        Connection connection = null;
        Statement statement = null;
        String url = "jdbc:mysql://localhost:3306/LocadoraVeiculos";
        String sql = "CREATE TABLE Veiculos ("
                   + "Codigo INT PRIMARY KEY, "
                   + "Modelo VARCHAR(50), "
                   + "Ano INT, "
                   + "ValorCarro REAL, "
                   + "CotacaoDolar REAL)";
        try {
            Class.forName(BD.DRIVER);
            connection = DriverManager.getConnection(url, "root", "");
            statement = connection.createStatement();
            statement.executeUpdate(sql);
            JOptionPane.showMessageDialog(null, "Tabela Veiculos criada com sucesso!");
        } catch (ClassNotFoundException erro) {
            JOptionPane.showMessageDialog(null, "Driver JDBC não encontrado!");
            erro.printStackTrace();
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Não foi possível criar a tabela: " + erro.getMessage());
            erro.printStackTrace();
        } finally {
            try {
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException erro) {
                erro.printStackTrace();
            }
        }
    }
    
    protected void abrirCadastroVeiculos() {
        CadastroVeiculos frame = new CadastroVeiculos();
        frame.setClosable(true);
        frame.setVisible(true);
        desktop.add(frame);
        try {
            frame.setSelected(true);
        } catch (PropertyVetoException erro) {
            erro.printStackTrace();
        }
    }
    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new Tela().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem btnCadastrarVeiculos;
    private javax.swing.JMenuItem btnGerarBancoDeDados;
    private javax.swing.JMenuItem btnGerarTabelas;
    private javax.swing.JMenuItem btnSair;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    // End of variables declaration//GEN-END:variables
}
