import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import javax.swing.JOptionPane;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */
public class conectaDAO {

    // Valores padrão, usados quando não existe o arquivo db.properties
    private static final String URL_PADRAO = "jdbc:mysql://localhost/uc11";
    private static final String USUARIO_PADRAO = "root";
    private static final String SENHA_PADRAO = "";

    public Connection connectDB(){
        Connection conn = null;

        // As credenciais ficam em db.properties (fora do Git), na pasta do projeto
        Properties config = new Properties();
        try (InputStream in = new FileInputStream("db.properties")) {
            config.load(in);
        } catch (IOException e) {
            // Sem arquivo de configuração: usa os valores padrão
        }

        try {

            conn = DriverManager.getConnection(
                    config.getProperty("db.url", URL_PADRAO),
                    config.getProperty("db.user", USUARIO_PADRAO),
                    config.getProperty("db.password", SENHA_PADRAO));

        } catch (SQLException erro){
            JOptionPane.showMessageDialog(null, "Erro ConectaDAO" + erro.getMessage());
        }
        return conn;
    }

}
