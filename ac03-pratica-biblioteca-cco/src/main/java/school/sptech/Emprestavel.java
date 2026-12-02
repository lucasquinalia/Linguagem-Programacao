package school.sptech;

import school.sptech.exception.EmprestavelIndisponivelException;

public interface Emprestavel {

    String getTitulo();

    Integer getTotalEmprestimos();

    Boolean estaEmprestado();

    void emprestar() throws EmprestavelIndisponivelException;
}
