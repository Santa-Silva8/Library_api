package model;

public class Funcionario {
   
    // Atributos
    private int idFuncionario;
    private String nome;
    private String cargo;
    private String telefone;
    private String email;
    private String username;
    private String senha;

    // Construtor vazio
    public Funcionario() {
    }

    // Construtor com parâmetros
    public Funcionario(
        int idFuncionario, 
        String nome, 
        String cargo,
        String telefone, 
        String email,
        String username, 
        String senha) 
        {

        this.idFuncionario = idFuncionario;
        this.nome = nome;
        this.cargo = cargo;
        this.telefone = telefone;
        this.email = email;
        this.username = username;
        this.senha = senha;
    }

    // Getters e Setters

    public int getIdFuncionario() {return idFuncionario;}
    public void setIdFuncionario(int idFuncionario) {this.idFuncionario = idFuncionario;}
    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
    public String getCargo() {return cargo;}
    public void setCargo(String cargo) {this.cargo = cargo;}
    public String getTelefone() {return telefone;}
    public void setTelefone(String telefone) {this.telefone = telefone;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public String getSenha() {return senha;}
    public void setSenha(String senha) {this.senha = senha;}
}

