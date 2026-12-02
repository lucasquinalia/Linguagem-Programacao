package school.sptech;

import school.sptech.exceptions.DadoInvalidoException;
import school.sptech.exceptions.ItemIndisponivelException;

public class ItemBiblioteca {
    private String titulo;
    private Usuario emprestadoPara;

    public ItemBiblioteca(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new DadoInvalidoException();
        }

        this.titulo = titulo;
    }

    public void emprestar(Usuario usuario) throws ItemIndisponivelException {
        if (usuario == null) {
            throw new DadoInvalidoException();
        }

        if (this.emprestadoPara != null) {
            throw new ItemIndisponivelException();
        }

        this.emprestadoPara = usuario;
    }

    public void devolver() {
        this.emprestadoPara = null;
    }

    public Integer getPrazoEmprestimoDias() {
        return 7;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Usuario getEmprestadoPara() {
        return emprestadoPara;
    }

    public void setEmprestadoPara(Usuario emprestadoPara) {
        this.emprestadoPara = emprestadoPara;
    }
}