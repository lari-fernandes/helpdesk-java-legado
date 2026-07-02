
package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class ConexaoBanco {
    
        private static final String URL="jdbc:mysql://localhost:3306/ti";
    private static final String USUARIO="root";
    private static final String SENHA="root";

    public static Connection getConexao() throws SQLException{
        
        Connection c = null;
        try {
            c = DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException se) { 
            throw new SQLException("Erro ao conectar no Banco de Dados! "+se.getMessage());
        }
        
        return c;
    }//fecha método
}
