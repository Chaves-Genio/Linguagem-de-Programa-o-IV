package ao.universidade.poo.biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Livro> catalogo = new ArrayList<>();
    private List<Aluno> alunos = new ArrayList<>();

    public void adicionarLivro(Livro livro) {
        catalogo.add(livro);
    }

    // procurar aluno por matrícula
    public Aluno buscarAluno(String matricula) {

        for (Aluno a : alunos) {
            if (a.getNumeroMatricula().equals(matricula)) {
                return a;
            }
        }

        return null;
    }

    // criar aluno se não existir
    public Aluno registrarOuObterAluno(String nome, String matricula, String curso) {

        Aluno aluno = buscarAluno(matricula);

        if (aluno == null) {
            aluno = new Aluno(nome, matricula, curso);
            alunos.add(aluno);
        }

        return aluno;
    }

    public Livro buscarPorTitulo(String titulo) {

        for (Livro livro : catalogo) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }

        return null;
    }

    public void listarLivros() {

        System.out.println("\n===== CATÁLOGO =====");

        for (Livro livro : catalogo) {
            System.out.println(livro.info());
        }
    }
}