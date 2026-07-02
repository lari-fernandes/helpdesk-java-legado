package modelo;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class TecnicoVO {
    private long matriculaTecnico;
    private String nome;
    private int ramal;
    private int especialidade;

    public TecnicoVO() {
    }

    public TecnicoVO(long matriculaTecnico, String nome, int ramal, int especialidade) {
        this.matriculaTecnico = matriculaTecnico;
        this.nome = nome;
        this.ramal = ramal;
        this.especialidade = especialidade;
    }

    public long getMatriculaTecnico() {
        return matriculaTecnico;
    }

    public void setMatriculaTecnico(long matriculaTecnico) {
        this.matriculaTecnico = matriculaTecnico;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getRamal() {
        return ramal;
    }

    public void setRamal(int ramal) {
        this.ramal = ramal;
    }

    public int getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(int especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public String toString() {
        return matriculaTecnico +" - " +nome + " - " +especialidade  ;
    }
    
    
}
