
package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import modelo.SetorVO;
import persistencia.ConexaoBanco;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class SetorDAO {
    
     public void cadastrarSetor(SetorVO sVO) throws SQLException {
        
        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        try {
            
            String sql;

            sql = "insert into setor (idsetor ,nome, andar, sala)"
                    + "values(null,'" + sVO.getNome() + "'," + sVO.getAndar() + "," + sVO.getSala() + ")";

   
            stat.execute(sql);

        } catch (SQLException se) {
            throw new SQLException("Erro ao inserir dados no Banco de Dados! " + se.getMessage());
        } finally {
            con.close();
        }//fecha finally
    }//fecha método cadastrar setores
     
     
    public ArrayList<SetorVO> buscarSetores() throws SQLException {

        
        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        try {
            
            String sql;
            sql = "select * from setor";
            
            ResultSet rs = stat.executeQuery(sql);

            ArrayList<SetorVO> setores = new ArrayList<>();

            while (rs.next()) {

                SetorVO sVO = new SetorVO();

                sVO.setIdSetor(rs.getLong("idsetor"));
                sVO.setNome(rs.getString("nome"));
                sVO.setAndar(rs.getInt("andar"));
                sVO.setSala(rs.getInt("sala"));

                setores.add(sVO);

            }//Fecha while

            //Retornando o ArrayList com todos objetos
            return setores;

        } catch (SQLException se) {
            throw new SQLException("Erro ao buscar dados do Banco! " + se.getMessage());
        } finally {
            stat.close();
            con.close();
        }//fecha finally
    }//fecha método buscar setores
    
    
    public void deletarSetor (long id) throws SQLException{
         Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        
        try {
           String sql= "";
           sql = "delete from setor where idsetor = " +id;
           
           stat.execute(sql);
        } catch (SQLException e) {
            throw new SQLException("Erro ao deletar! "+e.getMessage());
        } finally{
            stat.close();
            con.close();
        }
    }//fecha método deletar
    
        public ArrayList<SetorVO> filtrar(String query) throws SQLException {

        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();

        try {
            String sql;

            //Montando o sql            
            sql = "select * from setor " +query;

            ResultSet rs = stat.executeQuery(sql);

            
            ArrayList<SetorVO> set = new ArrayList<>();

            
            while (rs.next()) {
                
                SetorVO sVO = new SetorVO();

                sVO.setIdSetor(rs.getLong("idsetor"));
                sVO.setNome(rs.getString("nome"));
                sVO.setAndar(rs.getInt("andar"));
                sVO.setSala(rs.getInt("sala"));

                /* Inserindo o objeto pVO no ArrayList */
                set.add(sVO);
            }//fecha while

            //Retornando o ArrayList com todos objetos
            return set;

        } catch (SQLException e) {
            throw new SQLException("Erro ao filtrar setores! " + e.getMessage());
        } finally {
            con.close();
            stat.close();
        }//fecha finally
    }//fecha método filtrar        
        
        
        public void alterarSetor(SetorVO sVO) throws SQLException {

        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();

        try {
            String sql;

            sql = "update setor set "
                    + "nome='" + sVO.getNome() + "', andar=" +sVO.getAndar() + ", sala=" + sVO.getSala() + " "
                    + "where idsetor=" + sVO.getIdSetor() + "";

            stat.executeUpdate(sql);

        } catch (SQLException se) {
            throw new SQLException("Erro ao alterar setor! " + se.getMessage());
        } finally {
            con.close();
            stat.close();
        }//fecha finally
    }//fecha alterar setor   
}
