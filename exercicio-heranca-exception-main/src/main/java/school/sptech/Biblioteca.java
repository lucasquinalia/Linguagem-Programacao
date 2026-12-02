package school.sptech;

import school.sptech.exceptions.DadoInvalidoException;
import school.sptech.exceptions.ItemIndisponivelException;
import school.sptech.exceptions.ItemNaoEncontradoException;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nome;
    private List<ItemBiblioteca> itens;

    public Biblioteca(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new DadoInvalidoException();
        }

        this.nome = nome;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemBiblioteca item) {
        if (item == null) {
            throw new DadoInvalidoException();
        }

        this.itens.add(item);
    }

    public ItemBiblioteca buscarPorTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new DadoInvalidoException();
        }

        for (ItemBiblioteca item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                return item;
            }
        }

        throw new ItemNaoEncontradoException();
    }

    public void emprestarItem(String titulo, Usuario usuario) {
        if (titulo == null || titulo.isBlank() || usuario == null) {
            throw new DadoInvalidoException();
        }

        for (ItemBiblioteca item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                try {
                    item.emprestar(usuario);
                    return;
                } catch (ItemIndisponivelException e) {
                    System.out.println("Esse item já está emprestado para outro usuário.");
                    return;
                }
            }
        }

        throw new ItemNaoEncontradoException();
    }

    public void devolverItem(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new DadoInvalidoException();
        }

        for (ItemBiblioteca item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                item.devolver();
                return;
            }
        }

        throw new ItemNaoEncontradoException();
    }

    public Boolean possuiItemDisponivel(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new DadoInvalidoException();
        }

        for (ItemBiblioteca item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                if (item.getEmprestadoPara() == null) {
                    return true;
                }

                return false;
            }
        }

        throw new ItemNaoEncontradoException();
    }

    public List<ItemBiblioteca> listarDisponiveis() {
        List<ItemBiblioteca> lista = new ArrayList<>();

        for (ItemBiblioteca item : itens) {
            if (item.getEmprestadoPara() == null) {
                lista.add(item);
            }
        }

        return lista;
    }

    public Integer contarPorTipo(String tipo) {
        if (tipo == null || tipo.isBlank() || (!tipo.equalsIgnoreCase("dvd") && !tipo.equalsIgnoreCase("livro"))) {
            throw new DadoInvalidoException();
        }

        Integer contador = 0;

        for (ItemBiblioteca item : itens) {
            if (tipo.equalsIgnoreCase("dvd")) {
                if (item instanceof Dvd) {
                    contador++;
                }
            } else if (tipo.equalsIgnoreCase("livro")) {
                if (item instanceof Livro) {
                    contador++;
                }
            }
        }

        return contador;
    }

    public Integer calcularPrazoMedioEmprestimo() {
        if (itens == null || itens.isEmpty()) {
            return 0;
        }

        Integer soma = 0;

        for (ItemBiblioteca item : itens) {
            soma += item.getPrazoEmprestimoDias();
        }

        return soma / itens.size();
    }

    public Integer calcularPrazoMedioPorTipo(String tipo) {
        if (tipo == null || tipo .isBlank() || (!tipo.equalsIgnoreCase("dvd") && !tipo.equalsIgnoreCase("livro"))) {
            throw new DadoInvalidoException();
        }

        Integer soma = 0;
        Integer contador = 0;

        for (ItemBiblioteca item : itens) {
            if (tipo.equalsIgnoreCase("dvd")) {
                if (item instanceof Dvd) {
                    soma += item.getPrazoEmprestimoDias();
                    contador++;
                }
            } else if (tipo.equalsIgnoreCase("livro")) {
                if (item instanceof Livro) {
                    soma += item.getPrazoEmprestimoDias();
                    contador++;
                }
            }
        }

        if (contador == 0) {
            return 0;
        }

        return soma / contador;
    }

    public List<ItemBiblioteca> listarEmprestadosPara(Usuario usuario) {
        if (usuario == null) {
            throw new DadoInvalidoException();
        }

        List<ItemBiblioteca> lista = new ArrayList<>();

        for (ItemBiblioteca item : itens) {
            if (item.getEmprestadoPara() != null && item.getEmprestadoPara().getNome().equalsIgnoreCase(usuario.getNome())) {
                lista.add(item);
            }
        }

        return lista;
    }

    public void devolverTodosDoUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new DadoInvalidoException();
        }

        List<ItemBiblioteca> lista = listarEmprestadosPara(usuario);

        for (ItemBiblioteca item : lista) {
            item.devolver();
        }
    }

    public void emprestarVarios(List<String> titulos, Usuario usuario) {
        if (titulos == null || titulos.isEmpty() || usuario == null) {
            throw new DadoInvalidoException();
        }

        for (int i = 0; i < titulos.size(); i++) {
            if (titulos.get(i) == null || titulos.get(i).isBlank()) {
                throw new DadoInvalidoException();
            }

            for (int j = 1 + i; j < titulos.size(); j++) {
                if (titulos.get(i).equalsIgnoreCase(titulos.get(j))) {
                    throw new DadoInvalidoException();
                }
            }
        }

        for (String titulo : titulos) {
            buscarPorTitulo(titulo);
        }

        for (int i = 0; i < titulos.size(); i++) {
            if (buscarPorTitulo(titulos.get(i)).getEmprestadoPara() != null) {
                System.out.printf("Não foi possível emprestar o lote: o item '%s' está indisponível.", titulos.get(i));
                return;
            }
        }

        for (String titulo : titulos) {
            emprestarItem(titulo, usuario);
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<ItemBiblioteca> getItens() {
        return itens;
    }

    public void setItens(List<ItemBiblioteca> itens) {
        this.itens = itens;
    }
}