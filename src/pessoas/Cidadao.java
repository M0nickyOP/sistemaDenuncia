package pessoas;

import excecoes.DadoInvalidoException;
public class Cidadao{
    
    public Cidadao(String nome, String cpf, String estadoCivil, String genero, String profissao){
        this.nome = nome;
        this.cpf = cpf;
        this.estadoCivil = estadoCivil;
        this.genero = genero;
        this.profissao = profissao;
    }
    private String nome;
    private String cpf;
    private String estadoCivil;
    private String genero;
    private String profissao;
    
    public void setNome(String nome)throws DadoInvalidoException{
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }
}