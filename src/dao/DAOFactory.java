
package dao;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class DAOFactory {
    
    private static final SetorDAO setorDAO = new SetorDAO();
   
    public static SetorDAO getSetorDAO(){
        return setorDAO;
    }//fecha método setor
    
    private static final ChamadoDAO chamadoDAO = new ChamadoDAO();
    public static ChamadoDAO getChamadoDAO(){
        return chamadoDAO;
    }//fecha método setor
    
    private static final TecnicoDAO tecnicoDAO = new TecnicoDAO();
    public static TecnicoDAO getTecnicoDAO(){
        return tecnicoDAO;
    }//fecha método setor
    
    private static final FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
    public static FuncionarioDAO getFuncionarioDAO(){
        return funcionarioDAO;
    }//fecha método setor
  
}//fecha método setor

