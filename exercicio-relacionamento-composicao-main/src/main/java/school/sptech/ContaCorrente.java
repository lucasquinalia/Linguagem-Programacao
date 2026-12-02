package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class ContaCorrente {
    private String titular;
    private String agencia;
    private String numero;
    private List<Operacao> operacoes = new ArrayList<>();

    public void adicionarOperacao(String categoria, String descricao, Double valor) {
        if (categoria == null || categoria.isBlank() || descricao == null || descricao.isBlank() || valor == null || valor == 0) {
            return;
        }

        Operacao operacao = new Operacao();
        operacao.setCategoria(categoria);
        operacao.setDescricao(descricao);
        operacao.setValor(valor);

        operacoes.add(operacao);
    }

    public Double obterSaldo() {
        if (operacoes == null || operacoes.isEmpty()) {
            return 0.0;
        }

        Double saldo = 0.0;

        for (Operacao operacao : operacoes) {
            saldo += operacao.getValor();
        }

        return saldo;
    }

    public List<Operacao> buscarOperacoesPorCategoria(String categoria) {
        List<Operacao> operacoesBuscadas = new ArrayList<>();

        if (categoria == null || categoria.isBlank() || categoria.equals("")) {
            return operacoesBuscadas;
        }

        for (Operacao operacao : operacoes) {
            if (operacao.getCategoria().toLowerCase().equals(categoria.toLowerCase())) {
                operacoesBuscadas.add(operacao);
            }
        }

        return operacoesBuscadas;
    }

    public List<Operacao> buscarOperacoesPorValor(Double valor) {
        List<Operacao> operacoesBuscadas = new ArrayList<>();

        if (valor == null) {
            return operacoesBuscadas;
        }

        for (Operacao operacao : operacoes) {
            if (operacao.getValor().equals(valor)) {
                operacoesBuscadas.add(operacao);
            }
        }

        return operacoesBuscadas;
    }

    public List<Operacao> buscarOperacoesSaida() {
        List<Operacao> operacoesBuscadas = new ArrayList<>();

        for (Operacao operacao : operacoes) {
            if (operacao.getValor() < 0) {
                operacoesBuscadas.add(operacao);
            }
        }

        return operacoesBuscadas;
    }

    public List<Operacao> buscarOperacoesPorDescricao(String descricao) {
        List<Operacao> operacoesBuscadas = new ArrayList<>();

        if (descricao == null || descricao.isBlank() || descricao.equals("")) {
            return operacoesBuscadas;
        }

        for (Operacao operacao : operacoes) {
            if (operacao.getDescricao().toLowerCase().contains(descricao.toLowerCase())) {
                operacoesBuscadas.add(operacao);
            }
        }

        return operacoesBuscadas;
    }

    public Double buscarMenorValor() {
        if (operacoes == null || operacoes.isEmpty()) {
            return 0.0;
        }

        Integer menor = 0;

        for (int i = 0; i < operacoes.size(); i++) {
            if (operacoes.get(i).getValor() < operacoes.get(menor).getValor()) {
                menor = i;
            }
        }

        return operacoes.get(menor).getValor();
    }

    public Double obterSaldoPorCategoria(String categoria) {
        if (operacoes == null || operacoes.isEmpty() ||  categoria == null || categoria.isBlank() || categoria.equals("")) {
            return 0.0;
        }

        Double saldo = 0.0;

        for (Operacao operacao : operacoes) {
            if (operacao.getCategoria().toLowerCase().equals(categoria.toLowerCase())) {
                saldo += operacao.getValor();
            }
        }

        return saldo;
    }

    public String buscarCategoriaComMaiorGasto() {
        if (operacoes == null || operacoes.isEmpty()) {
            return null;
        }

        List<String> categorias = new ArrayList<>();
        List<Double> valores = new ArrayList<>();

        for (Operacao operacao : operacoes) {
            if (!categorias.contains(operacao.getCategoria())) {
                categorias.add(operacao.getCategoria());
            }
        }

        for (String categoria : categorias) {
            Double gasto = 0.0;

            for (Operacao operacao : operacoes) {
                if (operacao.getCategoria().equalsIgnoreCase(categoria) && operacao.getValor() < 0) {
                    gasto += operacao.getValor();
                }
            }

            valores.add(gasto);
        }

        Integer menor = 0;

        for (int i = 0; i < valores.size(); i++) {
            if (valores.get(i) < valores.get(menor)) {
                menor = i;
            }
        }

        if (valores.get(menor) == 0.0 || valores.isEmpty()) {
            return null;
        }

        return categorias.get(menor);
    }

    public List<Operacao> buscarOperacoesDuplicadas() {
        List<Operacao> operacoesDuplicadas = new ArrayList<>();

        for (Operacao operacao : operacoes) {
            for (Operacao outra : operacoes) {
                if (operacao != outra
                && operacao.getCategoria().toLowerCase().equals(outra.getCategoria().toLowerCase())
                && operacao.getDescricao().toLowerCase().equals(outra.getDescricao().toLowerCase())
                && operacao.getValor().equals(outra.getValor())
                && !operacoesDuplicadas.contains(operacao)) {
                   operacoesDuplicadas.add(operacao);
                }
            }
        }

        return operacoesDuplicadas;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public List<Operacao> getOperacoes() {
        return operacoes;
    }
}
