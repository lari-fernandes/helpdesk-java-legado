/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servicos;

import dao.DAOFactory;
import dao.FuncionarioDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.FuncionarioVO;



/**
 *
 * @author larissa
 */
public class FuncionarioServicos {
    
    public void cadastrarFuncionario(FuncionarioVO sVO) throws SQLException {        
        FuncionarioDAO pDAO = DAOFactory.getFuncionarioDAO();        
        pDAO.cadastrarFuncionario(sVO);
    }//fecha método cadastrar
        
    public ArrayList<FuncionarioVO> buscarFuncionarios() throws SQLException {
        FuncionarioDAO pDAO = DAOFactory.getFuncionarioDAO();
        return pDAO.buscarFuncionarios();
    }//fecha método buscar
    
    public void deletarFuncionario (long id) throws SQLException{
        FuncionarioDAO pDAO = DAOFactory.getFuncionarioDAO();
        pDAO.deletarFuncionario(id);
    } //fecha método deletar
    
    public ArrayList<FuncionarioVO> filtrar(String query) throws SQLException {
        FuncionarioDAO pDAO = DAOFactory.getFuncionarioDAO();
        return pDAO.filtrar(query);
    }//fecha método filtrar
    
    public void alterarFuncionario(FuncionarioVO pVO) throws SQLException {
        FuncionarioDAO pDAO = DAOFactory.getFuncionarioDAO();
        pDAO.alterarFuncionario(pVO);
    }//fecha método alterar
}
