/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

/**
 * @author Larissa Santos Fernandes
 * @since 07/04/2018
 * @version 1.0
 */
public class FuncionarioVO {
    private long matriculaFuncionario;
    private String nome;
    private SetorVO setor;
    private int ramal;

    public FuncionarioVO() {
    }

    public FuncionarioVO(long matriculaFuncionario, String nome, SetorVO setor, int ramal) {
        this.matriculaFuncionario = matriculaFuncionario;
        this.nome = nome;
        this.setor = setor;
        this.ramal = ramal;
    }

    public long getMatriculaFuncionario() {
        return matriculaFuncionario;
    }

    public void setMatriculaFuncionario(long matriculaFuncionario) {
        this.matriculaFuncionario = matriculaFuncionario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public SetorVO getSetor() {
        return setor;
    }

    public void setSetor(SetorVO setor) {
        this.setor = setor;
    }

    public int getRamal() {
        return ramal;
    }

    public void setRamal(int ramal) {
        this.ramal = ramal;
    }

    @Override
    public String toString() {
        return matriculaFuncionario + " - " + nome;
    }
    
    
}
