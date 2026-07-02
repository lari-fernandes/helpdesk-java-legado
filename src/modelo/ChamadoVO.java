package modelo;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class ChamadoVO {
    private long solicitacao;
    private String prioridade;
    private FuncionarioVO funcionario; 
    private String grupo;
    private String resumo;
    private TecnicoVO tecnico;

    public ChamadoVO() {
    }

    public ChamadoVO(long solicitacao, String prioridade, FuncionarioVO funcionario, String grupo, String resumo, TecnicoVO tecnico) {
        this.solicitacao = solicitacao;
        this.prioridade = prioridade;
        this.funcionario = funcionario;
        this.grupo = grupo;
        this.resumo = resumo;
        this.tecnico = tecnico;
    }

    public long getSolicitacao() {
        return solicitacao;
    }

    public void setSolicitacao(long solicitacao) {
        this.solicitacao = solicitacao;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public FuncionarioVO getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(FuncionarioVO funcionario) {
        this.funcionario = funcionario;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }

    public TecnicoVO getTecnico() {
        return tecnico;
    }

    public void setTecnico(TecnicoVO tecnico) {
        this.tecnico = tecnico;
    }

    @Override
    public String toString() {
        return "ChamadoVO{" + "solicitacao=" + solicitacao + ", prioridade=" + prioridade + ", funcionario=" + funcionario + ", grupo=" + grupo + ", resumo=" + resumo + ", tecnico=" + tecnico + '}';
    }
    
    
}