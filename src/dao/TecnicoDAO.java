
package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import modelo.TecnicoVO;
import persistencia.ConexaoBanco;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class TecnicoDAO {
          public void cadastrarTecnico(TecnicoVO tVO) throws SQLException {
        
        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        try {
            
            String sql;

            sql = "insert tecnico (matriculaTecnico ,nome, ramal, especialidade)"
                    + "values(null,'"+tVO.getNome()+"',"+tVO.getRamal()+","+ tVO.getEspecialidade()+")";

   
            stat.execute(sql);

        } catch (SQLException se) {
            throw new SQLException("Erro ao inserir dados no Banco de Dados! " + se.getMessage());
        } finally {
            con.close();
        }//fecha finally
    }//fecha método cadastrar
     
     
    public ArrayList<TecnicoVO> buscarTecnicos() throws SQLException {

        
        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        try {
            
            String sql;
            sql = "select * from tecnico";
            
            ResultSet rs = stat.executeQuery(sql);

            ArrayList<TecnicoVO> tecnicos = new ArrayList<>();

            while (rs.next()) {

                TecnicoVO tVO = new TecnicoVO();

                tVO.setMatriculaTecnico(rs.getLong("matriculaTecnico"));
                tVO.setNome(rs.getString("nome"));
                tVO.setRamal(rs.getInt("ramal"));
                tVO.setEspecialidade(rs.getInt("especialidade"));
                tecnicos.add(tVO);

            }//Fecha while

            return tecnicos;

        } catch (SQLException se) {
            throw new SQLException("Erro ao buscar dados do Banco! " + se.getMessage());
        } finally {
            stat.close();
            con.close();
        }//fecha finally
    }//fecha método buscar
    
    
    public void deletarTecnico (long id) throws SQLException{
         Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        
        try {
           String sql= "";
           sql = "delete from tecnico where matriculaTecnico = " +id;
           
           stat.execute(sql);
        } catch (SQLException e) {
            throw new SQLException("Erro ao deletar! "+e.getMessage());
        } finally{
            stat.close();
            con.close();
        }
    }//fecha método deletar
    
        public ArrayList<TecnicoVO> filtrar(String query) throws SQLException {

        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();

        try {
            String sql;

            //Montando o sql            
            sql = "select * from tecnico " +query;

            ResultSet rs = stat.executeQuery(sql);

            
            ArrayList<TecnicoVO> tecnicos;
            tecnicos= new ArrayList<>();

            
            while (rs.next()) {
                //Criando um novo obj. ProdutoVO
                TecnicoVO tVO = new TecnicoVO();

                tVO.setMatriculaTecnico(rs.getLong("matriculaTecnico"));
                tVO.setNome(rs.getString("nome"));
                tVO.setRamal(rs.getInt("ramal"));
                tVO.setEspecialidade(rs.getInt("especialidade"));
                
                tecnicos.add(tVO);

            }//fecha while

            return tecnicos;

        } catch (SQLException e) {
            throw new SQLException("Erro ao filtrar tecnicos! " + e.getMessage());
        } finally {
            con.close();
            stat.close();
        }//fecha finally
    }//fecha método filtrar        
        
        
        public void alterarTecnico(TecnicoVO fVO) throws SQLException {

        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();

        try {
            String sql;

            sql = "update tecnico set "
                    + "nome='" + fVO.getNome() + "', ramal=" + fVO.getRamal() + ", especialidade='" + fVO.getRamal() +"' "
                    + "where matriculaTecnico=" + fVO.getMatriculaTecnico()+ "";

            stat.executeUpdate(sql);

        } catch (SQLException se) {
            throw new SQLException("Erro ao alterar tecnico! " + se.getMessage());
        } finally {
            con.close();
            stat.close();
        }//fecha finally
    }//fecha alterar setor  
}

