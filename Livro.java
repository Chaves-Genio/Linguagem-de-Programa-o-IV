package ao.universidade.poo.biblioteca;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Livro {

    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponivel = true;

    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    private static final int PRAZO_DIAS = 7;

    public Livro(String titulo, String autor, String isbn) {
        setTitulo(titulo);
        setAutor(autor);
        setIsbn(isbn);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título inválido");
        }
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("Autor inválido");
        }
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.length() != 13) {
            throw new IllegalArgumentException("ISBN deve conter 13 caracteres");
        }
        this.isbn = isbn;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public boolean emprestar() {
        if (!disponivel) return false;

        disponivel = false;
        dataEmprestimo = LocalDate.now();
        dataDevolucao = null;
        return true;
    }

    public void devolver() {
        disponivel = true;
        dataDevolucao = LocalDate.now();
    }

    public long calcularAtraso() {

        if (dataEmprestimo == null) return 0;

        LocalDate limite = dataEmprestimo.plusDays(PRAZO_DIAS);
        LocalDate fim = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();

        long atraso = ChronoUnit.DAYS.between(limite, fim);

        return Math.max(atraso, 0);
    }

    public String info() {

        String atraso = (!disponivel && calcularAtraso() > 0)
                ? " | ATRASO: " + calcularAtraso() + " dias"
                : "";

        return titulo + " - " + autor +
                " (ISBN: " + isbn + ") | Disponível: " +
                (disponivel ? "Sim" : "Não") + atraso;
    }
}