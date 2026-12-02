package school.sptech;

import school.sptech.exception.DadoInvalidoException;
import school.sptech.exception.EmprestavelIndisponivelException;
import school.sptech.exception.NaoEncontradoException;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nome;
    private final List<Item> itens;
    private final List<Usuario> usuarios;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void adicionarItem(Item item) {
        for (Item itemAtual : itens) {
            if (itemAtual.getTitulo().equalsIgnoreCase(item.getTitulo())) {
                throw new DadoInvalidoException();
            }
        }

        itens.add(item);
    }

    public List<Emprestavel> buscarDisponiveis() {
        List<Emprestavel> disponiveis = new ArrayList<>();

        for (Item item : itens) {
            if (item instanceof Emprestavel emprestavel) {
                if (!emprestavel.estaEmprestado()) {
                    disponiveis.add(emprestavel);
                }
            }
        }

        return disponiveis;
    }

    public List<Item> ordenarPorPrecoFinal() {
        List<Item> ordenados = new ArrayList<>(itens);

        for (int i = 1; i < ordenados.size(); i++) {
            Item itemX = ordenados.get(i);
            Integer j = i - 1;

            while (j >= 0 && ordenados.get(j).calcularPrecoFinal() > itemX.calcularPrecoFinal()) {
                ordenados.set(j + 1, ordenados.get(j));
                j--;
            }

            ordenados.set(j + 1, itemX);
        }

        return ordenados;
    }

    public Boolean emprestar(String titulo, String nomeUsuario) {
        Integer usuarioEncontrado = -1;
        Integer itemEncontrado = -1;

        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getNome().equalsIgnoreCase(nomeUsuario)) {
                usuarioEncontrado = i;
            }
        }

        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getTitulo().equalsIgnoreCase(titulo)) {
                itemEncontrado = i;
            }
        }

        if (usuarioEncontrado < 0 || itemEncontrado < 0) {
            throw new NaoEncontradoException();
        }

        Double totalEmprestado = 0.0;

        for (Emprestavel itemEmprestado : usuarios.get(usuarioEncontrado).getItensEmprestados()) {
            Double valorReposicaoItemEmprestado = ((Item) itemEmprestado).calcularValorReposicao();
            totalEmprestado += valorReposicaoItemEmprestado;
        }

        Item item = itens.get(itemEncontrado);
        Usuario usuario = usuarios.get(usuarioEncontrado);

        if (totalEmprestado >= 300 || !(item instanceof Emprestavel)) {
            throw new DadoInvalidoException();
        }

        try {
            ((Emprestavel) item).emprestar();
        } catch (EmprestavelIndisponivelException e) {
            return false;
        }
        usuario.adicionarEmprestimo((Emprestavel) item);
        return true;
    }

    public List<Item> gerarRankingFaturamento() {
        List<Item> ranking = new ArrayList<>();

        for (Item item : itens) {
            if (item instanceof Emprestavel) {
                ranking.add(item);
            }
        }

        for (int i = 1; i < ranking.size(); i++) {
            Item itemX = ranking.get(i);
            Double valorTotalX = ((Emprestavel) itemX).getTotalEmprestimos() * itemX.calcularPrecoFinal();
            Integer j = i - 1;

            while (j >= 0 && (((Emprestavel) ranking.get(j)).getTotalEmprestimos() * ranking.get(j).calcularPrecoFinal()) < valorTotalX) {
                ranking.set(j + 1, ranking.get(j));
                j--;
            }

            while (j >= 0
                    && ((Double) (((Emprestavel) ranking.get(j)).getTotalEmprestimos() * ranking.get(j).calcularPrecoFinal())).equals(valorTotalX)
                    && ranking.get(j).getTitulo().compareToIgnoreCase(itemX.getTitulo()) > 0) {
                ranking.set(j + 1, ranking.get(j));
                j--;
            }

            ranking.set(j + 1, itemX);
        }

        return ranking;
    }

    public String getNome() {
        return nome;
    }

    public List<Item> getItens() {
        return itens;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }
}
