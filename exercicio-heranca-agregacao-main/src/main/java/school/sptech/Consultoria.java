package school.sptech;

import school.sptech.especialistas.DesenvolvedorMobile;
import school.sptech.especialistas.DesenvolvedorWeb;

import java.util.ArrayList;
import java.util.List;

public class Consultoria {
    private String nome;
    private Integer vagas;
    private List<Desenvolvedor> desenvolvedores = new ArrayList<>();

    public void contratar(Desenvolvedor desenvolvedor) {
        if (desenvolvedor == null) {
            return;
        }

        if (desenvolvedores.size() < vagas) {
            desenvolvedores.add(desenvolvedor);
        }
    }

    public void contratarFullstack(DesenvolvedorWeb desenvolvedor) {
        if (desenvolvedor == null) {
            return;
        }

        if (desenvolvedor.isFullstack()) {
            contratar(desenvolvedor);
        }
    }

    public Double getTotalSalarios() {
        Double soma = 0.0;

        for (Desenvolvedor desenvolvedor : desenvolvedores) {
            soma += desenvolvedor.calcularSalario();
        }

        return soma;
    }

    public Integer qtdDesenvolvedoresMobile() {
        Integer quantidade = 0;

        for (Desenvolvedor desenvolvedor : desenvolvedores) {
            if (desenvolvedor instanceof DesenvolvedorMobile) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public List<DesenvolvedorWeb> getDesenvolvedoresWeb() {
        List<DesenvolvedorWeb> desenvolvedoresWeb = new ArrayList<>();

        for (Desenvolvedor desenvolvedor : desenvolvedores) {
            if (desenvolvedor instanceof DesenvolvedorWeb desenvolvedorWeb) {
                desenvolvedoresWeb.add(desenvolvedorWeb);
            }
        }

        return desenvolvedoresWeb;
    }

    public List<Desenvolvedor> buscarPorSalarioMaiorIgualQue(Double salario) {
        List<Desenvolvedor> desenvolvedoresBuscados = new ArrayList<>();

        for (Desenvolvedor desenvolvedor : desenvolvedores) {
            if (desenvolvedor.calcularSalario() >= salario) {
                desenvolvedoresBuscados.add(desenvolvedor);
            }
        }

        return desenvolvedoresBuscados;
    }

    public Desenvolvedor buscarMenorSalario() {
        if (desenvolvedores.isEmpty()) {
            return null;
        }

        Integer menor = 0;

        for (int i = 1; i < desenvolvedores.size(); i++) {
            if (desenvolvedores.get(menor).calcularSalario() > desenvolvedores.get(i).calcularSalario()) {
                menor = i;
            }
        }

        return desenvolvedores.get(menor);
    }

    public Double calcularMediaSalarial() {
        if (desenvolvedores.isEmpty()) {
            return 0.0;
        }

        Double total = 0.0;

        for (Desenvolvedor desenvolvedor : desenvolvedores) {
            total += desenvolvedor.calcularSalario();
        }

        return total / desenvolvedores.size();
    }

    public List<Desenvolvedor> buscarPorNome(String nome) {
        List<Desenvolvedor> desenvolvedoresBuscados = new ArrayList<>();

        for (Desenvolvedor desenvolvedor : desenvolvedores) {
            if (desenvolvedor.getNome().toLowerCase().contains(nome.toLowerCase())) {
                desenvolvedoresBuscados.add(desenvolvedor);
            }
        }

        return desenvolvedoresBuscados;
    }

    public Double calcularMediaSalarialPorTipo(String tipo) {
        if (desenvolvedores.isEmpty()) {
            return 0.0;
        }

        if (tipo == null
                || tipo.isBlank()
                || !tipo.equals("comum")
                && !tipo.equals("web")
                && !tipo.equals("mobile")) {
            return null;
        }

        Double total = 0.0;
        Integer quantidade = 0;

        for (Desenvolvedor desenvolvedor : desenvolvedores) {
            if (tipo.equals("comum")) {
                if (!(desenvolvedor instanceof DesenvolvedorWeb) && !(desenvolvedor instanceof DesenvolvedorMobile)) {
                    total += desenvolvedor.calcularSalario();
                    quantidade++;
                }
            } else if (tipo.equals("web")) {
                if (desenvolvedor instanceof DesenvolvedorWeb desenvolvedorWeb) {
                    total += desenvolvedorWeb.calcularSalario();
                    quantidade++;
                }
            } else {
                if (desenvolvedor instanceof DesenvolvedorMobile desenvolvedorMobile) {
                    total += desenvolvedorMobile.calcularSalario();
                    quantidade++;
                }
            }
        }

        if (quantidade == 0) {
            return 0.0;
        }

        return total / quantidade;
    }

    public List<Desenvolvedor> buscarPorTecnologia(String tecnologia) {
        if (tecnologia == null || tecnologia.isBlank()) {
            return null;
        }

        List<Desenvolvedor> desenvolvedoresBuscados = new ArrayList<>();

        for (Desenvolvedor desenvolvedor : desenvolvedores) {
            if (desenvolvedor instanceof DesenvolvedorWeb desenvolvedorWeb) {
                if (desenvolvedorWeb.getFrontend().contains(tecnologia)
                        || desenvolvedorWeb.getBackend().contains(tecnologia)
                        || desenvolvedorWeb.getSgbd().contains(tecnologia)) {
                    desenvolvedoresBuscados.add(desenvolvedor);
                }
            } else if (desenvolvedor instanceof DesenvolvedorMobile desenvolvedorMobile) {
                if (desenvolvedorMobile.getPlataforma().contains(tecnologia)
                        || desenvolvedorMobile.getLinguagem().contains(tecnologia)) {
                    desenvolvedoresBuscados.add(desenvolvedor);
                }
            }
        }

        return desenvolvedoresBuscados;
    }

    public Double getTotalSalariosPorTecnologia(String tecnologia) {
        if (tecnologia == null || tecnologia.isBlank()) {
            return null;
        }

        Double total = 0.0;

        for (Desenvolvedor desenvolvedor : desenvolvedores) {
            if (desenvolvedor instanceof DesenvolvedorWeb desenvolvedorWeb) {
                if (desenvolvedorWeb.getFrontend().contains(tecnologia)
                        || desenvolvedorWeb.getBackend().contains(tecnologia)
                        || desenvolvedorWeb.getSgbd().contains(tecnologia)) {
                    total += desenvolvedorWeb.calcularSalario();
                }
            } else if (desenvolvedor instanceof DesenvolvedorMobile desenvolvedorMobile) {
                if (desenvolvedorMobile.getPlataforma().contains(tecnologia)
                        || desenvolvedorMobile.getLinguagem().contains(tecnologia)) {
                    total += desenvolvedorMobile.calcularSalario();
                }
            }
        }

        return total;
    }

    public String buscarTipoComMaiorMediaSalarial() {
        if (desenvolvedores.isEmpty()) {
            return null;
        }

        Double mediaSalarialComum = calcularMediaSalarialPorTipo("comum");
        Double mediaSalarialWeb = calcularMediaSalarialPorTipo("web");
        Double mediaSalarialMobile = calcularMediaSalarialPorTipo("mobile");

        List<Double> mediaSalarial = new ArrayList<>();
        mediaSalarial.add(mediaSalarialComum);
        mediaSalarial.add(mediaSalarialWeb);
        mediaSalarial.add(mediaSalarialMobile);

        Integer indiceMaior = 0;

        for (int i = 1; i < mediaSalarial.size(); i++) {
            if (mediaSalarial.get(i) > mediaSalarial.get(indiceMaior)) {
                indiceMaior = i;
            }
        }

        Integer contador = 0;

        for (int i = 0; i < mediaSalarial.size(); i++) {
            if (mediaSalarial.get(i).equals(mediaSalarial.get(indiceMaior))) {
                contador++;
            }
        }

        if (contador > 1) {
            return null;
        }

        String maior = "";

        if (mediaSalarialComum > mediaSalarialWeb && mediaSalarialComum > mediaSalarialMobile) {
            maior = "comum";
        } else if (mediaSalarialMobile > mediaSalarialComum && mediaSalarialMobile > mediaSalarialWeb) {
            maior = "mobile";
        } else {
            maior = "web";
        }

        return maior;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getVagas() {
        return vagas;
    }

    public void setVagas(Integer vagas) {
        this.vagas = vagas;
    }
}
