
package servicos;

import dao.DAOFactory;
import dao.SetorDAO;
import dao.TecnicoDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.SetorVO;
import modelo.TecnicoVO;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class TecnicoServicos {
    public void cadastrarTecnico(TecnicoVO sVO) throws SQLException {        
            TecnicoDAO pDAO = DAOFactory.getTecnicoDAO();        
        pDAO.cadastrarTecnico(sVO);
    }//fecha método cadastrar
        
    public ArrayList<TecnicoVO> buscarTecnico() throws SQLException {
        TecnicoDAO pDAO = DAOFactory.getTecnicoDAO();
        return pDAO.buscarTecnicos();
    }//fecha método buscar
    
    public void deletarTecnico (long id) throws SQLException{
        TecnicoDAO pDAO = DAOFactory.getTecnicoDAO();
        pDAO.deletarTecnico(id);
    } //fecha método deletar
    
    public ArrayList<TecnicoVO> filtrar(String query) throws SQLException {
        TecnicoDAO pDAO = DAOFactory.getTecnicoDAO();
        return pDAO.filtrar(query);
    }//fecha método filtrar
    
    public void alterarTecnico(TecnicoVO pVO) throws SQLException {
        TecnicoDAO pDAO = DAOFactory.getTecnicoDAO();
        pDAO.alterarTecnico(pVO);
    }//fecha método alterar
}
