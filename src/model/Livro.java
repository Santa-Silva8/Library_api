package model;

public class Livro{

    private int id;
    private String titulo;
    private String autor;
    private String editora;
    private String codigo;
    private int idCategoria;
    private int anoPublicacao;
    private int quantidadeTotal;
    private int quantidadeDisponivel;

    // Construtor vazio
    public Livro() {
    }

    public Livro(
        int id, 
        String titulo, 
        String autor, 
        String editora, 
        String codigo, 
        int idCategoria, 
        int anoPublicacao, 
        int quantidadeTotal,
        int quantidadeDisponivel
    ){
        this.id= id;
        this.titulo= titulo;
        this.autor= autor;
        this.editora= editora;
        this.codigo= codigo;
        this.idCategoria= idCategoria;
        this.anoPublicacao= anoPublicacao;
        this.quantidadeTotal= quantidadeTotal;
        this.quantidadeDisponivel= quantidadeDisponivel;

    }
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getEditora() { return editora; }
    public String getCodigo() { return codigo; }
    public int getIdCategoria() { return idCategoria; }
    public int getAnoPublicacao() { return anoPublicacao; }
    public int getQuantidadeTotal() { return quantidadeTotal; }
    public int getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public void setId(int id) { this.id = id; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setEditora(String editora) { this.editora = editora; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }
    public void setAnoPublicacao(int anoPublicacao) { this.anoPublicacao = anoPublicacao; }
    public void setQuantidadeTotal(int quantidadeTotal) { this.quantidadeTotal = quantidadeTotal; }
    public void setQuantidadeDisponivel(int quantidade) { this.quantidadeDisponivel = quantidade; }

    @Override
    public String toString() {
        return id + " - " + titulo + " (" + autor + "), disponíveis: "
                + quantidadeDisponivel + "/" + quantidadeTotal;
    }
}