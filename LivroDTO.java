package br.com.projeto_avaliacao.dto;


public class LivroDTO {
    private String titulo_livro, isbn_livro, autor_livro;
    private double p_custo_livro, p_venda_livro;
    private int id_livro;

    public String getTitulo_livro() {
        return titulo_livro;
    }

    public void setTitulo_livro(String titulo_livro) {
        this.titulo_livro = titulo_livro;
    }

    public String getIsbn_livro() {
        return isbn_livro;
    }

    public void setIsbn_livro(String isbn_livro) {
        this.isbn_livro = isbn_livro;
    }

    public String getAutor_livro() {
        return autor_livro;
    }

    public void setAutor_livro(String autor_livro) {
        this.autor_livro = autor_livro;
    }

    public double getP_custo_livro() {
        return p_custo_livro;
    }

    public void setP_custo_livro(double p_custo_livro) {
        this.p_custo_livro = p_custo_livro;
    }

    public double getP_venda_livro() {
        return p_venda_livro;
    }

    public void setP_venda_livro(double p_venda_livro) {
        this.p_venda_livro = p_venda_livro;
    }

    public int getId_livro() {
        return id_livro;
    }

    public void setId_livro(int id_livro) {
        this.id_livro = id_livro;
    }

}
