
package servicos;

import dao.ChamadoDAO;
import dao.DAOFactory;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.ChamadoVO;


/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */

public class ChamadoServicos {
        public void cadastrarChamado(ChamadoVO sVO) throws SQLException {        
            ChamadoDAO pDAO = DAOFactory.getChamadoDAO();        
        pDAO.cadastrarChamado(sVO);
    }//fecha método cadastrar
        
    public ArrayList<ChamadoVO> buscarChamados() throws SQLException {
        ChamadoDAO pDAO = DAOFactory.getChamadoDAO();
        return pDAO.buscarChamados();
    }//fecha método buscar
    
    public void deletarChamado (long id) throws SQLException{
        ChamadoDAO pDAO = DAOFactory.getChamadoDAO();
        pDAO.deletarChamado(id);
    } //fecha método deletar
    
    public ArrayList<ChamadoVO> filtrar(String query) throws SQLException {
        ChamadoDAO pDAO = DAOFactory.getChamadoDAO();
        return pDAO.filtrar(query);
    }//fecha método filtrar
    
    public void alterarChamado(ChamadoVO pVO) throws SQLException {
        ChamadoDAO pDAO = DAOFactory.getChamadoDAO();
        pDAO.alterarChamado(pVO);
    }//fecha método alterar
}
