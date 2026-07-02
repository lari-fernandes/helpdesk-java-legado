
package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import modelo.FuncionarioVO;
import modelo.SetorVO;
import persistencia.ConexaoBanco;

/**
 * @author Larissa Santos Fernandes
 * @since 07/04/2018
 * @version 1.0
 */
public class FuncionarioDAO {
      public void cadastrarFuncionario(FuncionarioVO sVO) throws SQLException {
        
        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        try {
            
            String sql;

            sql = "insert into funcionario (matriculafuncionario ,nome, idsetor, ramal)"
                    + "values(null,'" + sVO.getNome() + "'," + sVO.getSetor().getIdSetor() + "," + sVO.getRamal() + ")";

   
            stat.execute(sql);

        } catch (SQLException se) {
            throw new SQLException("Erro ao inserir AQUI TB dados no Banco de Dados! " + se.getMessage());
        } finally {
            con.close();
        }//fecha finally
    }//fecha método cadastrar
     
     
    public ArrayList<FuncionarioVO> buscarFuncionarios() throws SQLException {

        
        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        try {
            
            String sql;
            sql = "select * from funcionario";
            
            ResultSet rs = stat.executeQuery(sql);

            ArrayList<FuncionarioVO> funcionarios = new ArrayList<>();

            while (rs.next()) {

                FuncionarioVO sVO = new FuncionarioVO();
                SetorVO set = new SetorVO();
                sVO.setMatriculaFuncionario(rs.getLong("matriculafuncionario"));
                sVO.setNome(rs.getString("nome"));
                set.setIdSetor(rs.getLong("idsetor"));
                sVO.setRamal(rs.getInt("ramal"));

                funcionarios.add(sVO);

            }//Fecha while

            return funcionarios;

        } catch (SQLException se) {
            throw new SQLException("Erro ao buscar dados do Banco! " + se.getMessage());
        } finally {
            stat.close();
            con.close();
        }//fecha finally
    }//fecha método buscar
    
    
    public void deletarFuncionario (long id) throws SQLException{
         Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        
        try {
           String sql= "";
           sql = "delete from funcionario where matriculafuncionario = " +id;
           
           stat.execute(sql);
        } catch (SQLException e) {
            throw new SQLException("Erro ao deletar! "+e.getMessage());
        } finally{
            stat.close();
            con.close();
        }
    }//fecha método deletar
    
        public ArrayList<FuncionarioVO> filtrar(String query) throws SQLException {

        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();

        try {
            String sql;

            //Montando o sql            
            sql = "select * from funcionario " +query;

            ResultSet rs = stat.executeQuery(sql);

            
            ArrayList<FuncionarioVO> fun = new ArrayList<>();

            
            while (rs.next()) {
                FuncionarioVO sVO = new FuncionarioVO();
                SetorVO seto = new SetorVO();
                
                sVO.setMatriculaFuncionario(rs.getLong("matriculafuncionario"));
                sVO.setNome(rs.getString("nome"));
                seto.setIdSetor(rs.getLong("idsetor"));
                sVO.setRamal(rs.getInt("ramal"));

                /* Inserindo o objeto pVO no ArrayList */
                fun.add(sVO);
            }//fecha while

            //Retornando o ArrayList com todos objetos
            return fun;

        } catch (SQLException e) {
            throw new SQLException("Erro ao filtrar funcionarios! " + e.getMessage());
        } finally {
            con.close();
            stat.close();
        }//fecha finally
    }//fecha método filtrar        
        
        
        public void alterarFuncionario(FuncionarioVO sVO) throws SQLException {

        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();

        try {
            String sql;

            sql = "update funcionario set "
                    + "nome='" + sVO.getNome() + "', idsetor=" +sVO.getSetor().getIdSetor() + ", ramal=" + sVO.getRamal() + " "
                    + "where matriculafuncionario=" + sVO.getMatriculaFuncionario() + "";

            stat.executeUpdate(sql);

        } catch (SQLException se) {
            throw new SQLException("Erro ao alterar funcionario! " + se.getMessage());
        } finally {
            con.close();
            stat.close();
        }//fecha finally
    }//fecha alterar  
}
