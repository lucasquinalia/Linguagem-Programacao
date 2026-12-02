package school.sptech;

import school.sptech.exceptions.DocumentoInvalidoException;
import school.sptech.exceptions.RequisicaoDeFinanciamentoInvalidaException;
import school.sptech.exceptions.ValorInexistenteException;
import school.sptech.financiamento.Financiamento;
import school.sptech.financiamento.FinanciamentoPF;
import school.sptech.financiamento.FinanciamentoPJ;

import java.util.ArrayList;
import java.util.List;

public class Concessionaria {
    private String nome;
    private List<Financiamento> financiamentos;

    public Concessionaria(String nome) {
        this.nome = nome;
        this.financiamentos = new ArrayList<>();
    }

    public void financiarVeiculo(Pessoa pessoa, Veiculo veiculo, Integer parcelas) {
        if (pessoa == null || veiculo == null || parcelas == null) {
            throw new ValorInexistenteException();
        }

        if (parcelas <= 0 || parcelas > 600) {
            throw new RequisicaoDeFinanciamentoInvalidaException();
        }

        if (pessoa.getCpf() == null || pessoa.getCpf().length() != 11) {
            throw new DocumentoInvalidoException();
        }

        FinanciamentoPF financiamento = new FinanciamentoPF(veiculo, parcelas, pessoa);
        financiamentos.add(financiamento);
    }

    public void financiarVeiculo(Empresa empresa, Veiculo veiculo, Integer parcelas) {
        if (empresa == null || veiculo == null || parcelas == null) {
            throw new ValorInexistenteException();
        }

        if (parcelas <= 0 || parcelas > 600) {
            throw new RequisicaoDeFinanciamentoInvalidaException();
        }

        if (empresa.getCnpj() == null || empresa.getCnpj().length() != 14) {
            throw new DocumentoInvalidoException();
        }

        FinanciamentoPJ financiamento = new FinanciamentoPJ(veiculo, parcelas, empresa);
        financiamentos.add(financiamento);
    }

    public List<Financiamento> buscarPorCpf(String cpfBuscado) {
        List<Financiamento> financiamentosFiltrados = new ArrayList<>();

        for (Financiamento financiamento : financiamentos) {
            if (financiamento instanceof FinanciamentoPF) {
                FinanciamentoPF financiamentoPF = (FinanciamentoPF) financiamento;
                if (financiamentoPF.getPessoa().getCpf().equals(cpfBuscado)) {
                    financiamentosFiltrados.add(financiamentoPF);
                }
            }
        }

        return financiamentosFiltrados;
    }

    public List<Financiamento> buscarPorNomeOuRazaoSocial(String textoBuscado) {
        List<Financiamento> financiamentosFiltrados = new ArrayList<>();

        for (Financiamento financiamento : financiamentos) {
            if (financiamento instanceof FinanciamentoPJ) {
                if (((FinanciamentoPJ)financiamento).getEmpresa().getRazaoSocial().toLowerCase().contains(textoBuscado.toLowerCase())) {
                    financiamentosFiltrados.add(financiamento);
                }
            } else if (financiamento instanceof FinanciamentoPF) {
                if (((FinanciamentoPF)financiamento).getPessoa().getNome().toLowerCase().contains(textoBuscado.toLowerCase())) {
                    financiamentosFiltrados.add(financiamento);
                }
            }

        }

        return financiamentosFiltrados;
    }

    public void pagarParcela(Double valor, String placa) {
        if (valor == null || placa == null) {
            throw new ValorInexistenteException();
        }

        for (Financiamento financiamento : financiamentos) {
            if (financiamento.getVeiculo().getPlaca().equalsIgnoreCase(placa)) {
                financiamento.pagarParcela(valor);
                return;
            }
        }

        throw new ValorInexistenteException();
    }

    public Double totalValorPago() {
        Double total = 0.0;

        if (financiamentos.isEmpty()) {
            return total;
        }

        for (Financiamento financiamento : financiamentos) {
            total += financiamento.calcularValorPago();
        }

        return total;
    }

    public Double totalValorAPagar() {
        Double total = 0.0;

        if (financiamentos.isEmpty()) {
            return total;
        }

        for (Financiamento financiamento : financiamentos) {
            total += financiamento.calcularValorAPagar();
        }

        return total;
    }

    public String getNome() {
        return nome;
    }

    public List<Financiamento> getFinanciamentos() {
        return financiamentos;
    }
}
