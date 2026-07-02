package modelo;

/**
 * @author Larissa Santos Fernandes
 * @since 03/04/2018
 * @version 1.0
 */
public class SetorVO {
    private long idSetor;
    private String nome;
    private int andar;
    private int sala;

    public SetorVO() {
    }

    public SetorVO(long idSetor, String nome, int andar, int sala) {
        this.idSetor = idSetor;
        this.nome = nome;
        this.andar = andar;
        this.sala = sala;
    }

    public long getIdSetor() {
        return idSetor;
    }

    public void setIdSetor(long idSetor) {
        this.idSetor = idSetor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }

    public int getSala() {
        return sala;
    }

    public void setSala(int sala) {
        this.sala = sala;
    }

    @Override
    public String toString() {
        return idSetor + " - " + nome;
    }
}
