
package servicos;



/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class ServicosFactory {
    
     private static final SetorServicos setorServicos = new SetorServicos();    
    public static SetorServicos getSetorServicos(){
        return setorServicos;
    }//fecha método setor
    
    private static final ChamadoServicos chamadoServicos = new ChamadoServicos();
    public static ChamadoServicos getChamadoServicos(){
        return chamadoServicos;
    }//fecha método setor
    
    private static final TecnicoServicos tecnicoServicos = new TecnicoServicos();
    public static TecnicoServicos getTecnicoServicos(){
        return tecnicoServicos;
    }//fecha método setor
    
    private static final FuncionarioServicos funcionarioServicos = new FuncionarioServicos();
    public static FuncionarioServicos getFuncionarioServicos(){
        return funcionarioServicos;
    }//fecha método setor

   
}
