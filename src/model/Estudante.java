package model;

public class Estudante {

    // Atributos
    private int idEstudante;
    private String nome;
    private String numeroMatricula;
    private String curso;
    private String telefone;
    private String email;

    // Construtor com parâmetros
    public Estudante(
        int idEstudante, 
        String nome, 
        String numeroMatricula,
        String curso, 
        String telefone, 
        String email) 
        {

        this.idEstudante = idEstudante;
        this.nome = nome;
        this.numeroMatricula = numeroMatricula;
        this.curso = curso;
        this.telefone = telefone;
        this.email = email;
    }

    // Getters e Setters

    public int getIdEstudante() {return idEstudante;}
    public void setIdEstudante(int idEstudante) {this.idEstudante = idEstudante;}
    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
    public String getNumeroMatricula() {return numeroMatricula;}
    public void setNumeroMatricula(String numeroMatricula) {this.numeroMatricula = numeroMatricula;}
    public String getCurso() {return curso;}
    public void setCurso(String curso) {this.curso = curso;}
    public String getTelefone() {return telefone;}
    public void setTelefone(String telefone) {this.telefone = telefone;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
}