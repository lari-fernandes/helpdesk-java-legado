
package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import modelo.ChamadoVO;
import modelo.FuncionarioVO;
import modelo.TecnicoVO;
import persistencia.ConexaoBanco;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class ChamadoDAO {
    
         public void cadastrarChamado(ChamadoVO cVO) throws SQLException {
        
        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        try {
            
            String sql;

            sql = "insert into chamado (solicitacao ,prioridade, matriculafuncionario, grupo, resumo, matriculatecnico)"
                    + "values(null,'" + cVO.getPrioridade() + "','" + cVO.getFuncionario().getMatriculaFuncionario() + "','" + cVO.getGrupo() + "', '" + cVO.getResumo() + "','" + cVO.getTecnico().getMatriculaTecnico() + "')";

   
            stat.execute(sql);

        } catch (SQLException se) {
            throw new SQLException("Erro ao inserir dados no Banco de Dados! " + se.getMessage());
        } finally {
            con.close();
        }//fecha finally
    }//fecha método cadastrar
     
     
    public ArrayList<ChamadoVO> buscarChamados() throws SQLException {

        
        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        try {
            
            String sql;
            sql = "select * from chamado";
            
            ResultSet rs = stat.executeQuery(sql);

            ArrayList<ChamadoVO> chamados = new ArrayList<>();

            while (rs.next()) {

                ChamadoVO cVO = new ChamadoVO();
                
                TecnicoVO tec = new TecnicoVO();                
                FuncionarioVO fun = new FuncionarioVO();
                
                cVO.setSolicitacao(rs.getLong("solicitacao"));
                cVO.setPrioridade(rs.getString("prioridade"));
                fun.setMatriculaFuncionario(rs.getLong("matriculafuncionario"));
                cVO.setGrupo(rs.getString("grupo"));
                cVO.setResumo(rs.getString("resumo"));
                tec.setMatriculaTecnico(rs.getLong("matriculatecnico"));
                chamados.add(cVO);

            }//Fecha while

            return chamados;

        } catch (SQLException se) {
            throw new SQLException("Erro ao buscar dados do Banco! " + se.getMessage());
        } finally {
            stat.close();
            con.close();
        }//fecha finally
    }//fecha método buscar
    
    
    public void deletarChamado (long id) throws SQLException{
         Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();
        
        try {
           String sql= "";
           sql = "delete from chamado where solicitacao = " +id;
           
           stat.execute(sql);
        } catch (SQLException e) {
            throw new SQLException("Erro ao deletar! "+e.getMessage());
        } finally{
            stat.close();
            con.close();
        }
    }//fecha método deletar
    
        public ArrayList<ChamadoVO> filtrar(String query) throws SQLException {

        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();

        try {
            String sql;

            //Montando o sql            
            sql = "select * from chamado " +query;

            ResultSet rs = stat.executeQuery(sql);

            
            ArrayList<ChamadoVO> chamados;
            chamados = new ArrayList<>();

            
            while (rs.next()) {
                //Criando um novo obj. ProdutoVO
                ChamadoVO cVO = new ChamadoVO();
                
                TecnicoVO tec = new TecnicoVO();                
                FuncionarioVO fun = new FuncionarioVO();
                
                cVO.setSolicitacao(rs.getLong("solicitacao"));
                cVO.setPrioridade(rs.getString("prioridade"));
                fun.setMatriculaFuncionario(rs.getLong("matriculafuncionario"));
                cVO.setGrupo(rs.getString("grupo"));
                cVO.setResumo(rs.getString("resumo"));
                tec.setMatriculaTecnico(rs.getLong("matriculatecnico"));
                
                chamados.add(cVO);

            }//fecha while

            return chamados;

        } catch (SQLException e) {
            throw new SQLException("Erro ao filtrar chamados! " + e.getMessage());
        } finally {
            con.close();
            stat.close();
        }//fecha finally
    }//fecha método filtrar        
        
        
        public void alterarChamado(ChamadoVO cVO) throws SQLException {

        Connection con = ConexaoBanco.getConexao();
        Statement stat = con.createStatement();

        try {
            String sql;

            sql = "update setor set "
                    + "prioridade='" + cVO.getPrioridade() + ", funcionario='" + cVO.getFuncionario().getMatriculaFuncionario() + "', grupo='" + cVO.getGrupo() + "', resumo='" + cVO.getResumo() + ", tecnico='"+cVO.getTecnico().getMatriculaTecnico()+"' "
                    + "where isolicitacao=" + cVO.getSolicitacao() + "";

            stat.executeUpdate(sql);

        } catch (SQLException se) {
            throw new SQLException("Erro ao alterar chamado! " + se.getMessage());
        } finally {
            con.close();
            stat.close();
        }//fecha finally
    }//fecha alterar setor  
}
