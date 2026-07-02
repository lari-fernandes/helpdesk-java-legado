
package servicos;

import dao.DAOFactory;
import dao.SetorDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.SetorVO;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class SetorServicos {
    
    public void cadastrarProduto(SetorVO sVO) throws SQLException {        
            SetorDAO pDAO = DAOFactory.getSetorDAO();        
        pDAO.cadastrarSetor(sVO);
    }//fecha método cadastrar
        
    public ArrayList<SetorVO> buscarSetores() throws SQLException {
        SetorDAO pDAO = DAOFactory.getSetorDAO();
        return pDAO.buscarSetores();
    }//fecha método buscar
    
    public void deletarSetor (long id) throws SQLException{
        SetorDAO pDAO = DAOFactory.getSetorDAO();
        pDAO.deletarSetor(id);
    } //fecha método deletar
    
    public ArrayList<SetorVO> filtrar(String query) throws SQLException {
        SetorDAO pDAO = DAOFactory.getSetorDAO();
        return pDAO.filtrar(query);
    }//fecha método filtrar
    
    public void alterarSetor(SetorVO pVO) throws SQLException {
        SetorDAO pDAO = DAOFactory.getSetorDAO();
        pDAO.alterarSetor(pVO);
    }//fecha método alterar
}//fecha classe        

