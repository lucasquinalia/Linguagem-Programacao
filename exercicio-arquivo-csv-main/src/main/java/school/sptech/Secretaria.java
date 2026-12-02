package school.sptech;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Secretaria {
    public List<Aluno> importarAlunos(String caminho) {
        List<Aluno> alunos = new ArrayList<>();

        try (
            InputStream inputStream = new FileInputStream(caminho);
        ) {

           alunos = importarAlunos(inputStream);
        } catch (IOException e) {
            return alunos;
        }

        return alunos;
    }

    public List<Aluno> importarAlunos(InputStream entrada) {
        List<Aluno> alunos = new ArrayList<>();

        try (
                InputStreamReader inputStreamReader = new InputStreamReader(entrada, StandardCharsets.UTF_8);
                BufferedReader reader = new BufferedReader(inputStreamReader);
        ) {
            String linha;
            reader.readLine();
            while ((linha = reader.readLine()) != null) {
                String[] colunas = linha.split(";");

                if (linha.isBlank() || colunas.length != 5) {
                    continue;
                }

                Double nota1 = 0.0;
                Double nota2 = 0.0;
                Integer frequencia = 0;

                try {
                    nota1 = Double.valueOf(colunas[2].trim());
                    nota2 = Double.valueOf(colunas[3].trim());
                    frequencia = Integer.valueOf(colunas[4].trim());
                } catch (NumberFormatException e) {
                    continue;
                }

                String ra = colunas[0].trim();
                String nome = colunas[1].trim();

                Aluno aluno = new Aluno(ra, nome, nota1, nota2, frequencia);
                alunos.add(aluno);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo");
            return alunos;
        }

        return alunos;
    }

    public void exportarAlunos(List<Aluno> alunos, String caminho) {
        try (
            FileOutputStream outputStream = new FileOutputStream(caminho, false);
            OutputStreamWriter streamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
            BufferedWriter bufferedWriter = new BufferedWriter(streamWriter);
        ) {
            String cabecalho = "ra;nome;nota1;nota2;frequencia";
            bufferedWriter.write(cabecalho);
            bufferedWriter.newLine();

            for (Aluno aluno : alunos) {
                String linha = "%s;%s;%s;%s;%s"
                        .formatted(
                                aluno.getRa(),
                                aluno.getNome(),
                                String.format(Locale.US, "%.2f", aluno.getNota1()),
                                String.format(Locale.US, "%.2f", aluno.getNota2()),
                                String.format(Locale.US, "%d", aluno.getFrequencia())
                        );
                bufferedWriter.write(linha);
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao escrever o arquivo");
        }
    }

    public void exportarRelatorio(List<Aluno> alunos, String caminho) {
        try (
            FileOutputStream outputStream = new FileOutputStream(caminho, false);
            OutputStreamWriter streamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
            BufferedWriter bufferedWriter = new BufferedWriter(streamWriter);
        ) {
            String cabecalho = "ra;nome;media;situacao";
            bufferedWriter.write(cabecalho);
            bufferedWriter.newLine();

            for (Aluno aluno : alunos) {
                String linha = "%s;%s;%s;%s"
                        .formatted(
                                aluno.getRa(),
                                aluno.getNome(),
                                String.format(Locale.US, "%.2f", aluno.calcularMedia()),
                                aluno.calcularSituacao()
                        );
                bufferedWriter.write(linha);
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao escrever o arquivo");
        }
    }

    public void exportarPorSituacao(List<Aluno> alunos, String diretorio) {
        try (
            FileOutputStream outputStream = new FileOutputStream(diretorio + "/aprovados.csv", false);
            OutputStreamWriter streamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
            BufferedWriter bufferedWriter = new BufferedWriter(streamWriter);
        ) {
            String cabecalho = "ra;nome;media;situacao";
            bufferedWriter.write(cabecalho);
            bufferedWriter.newLine();

            for (Aluno aluno : alunos) {
                if (aluno.calcularSituacao() != "APROVADO") {
                    continue;
                }

                String linha = "%s;%s;%s;%s"
                        .formatted(
                                aluno.getRa(),
                                aluno.getNome(),
                                String.format(Locale.US, "%.2f", aluno.calcularMedia()),
                                aluno.calcularSituacao()
                        );
                bufferedWriter.write(linha);
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao escrever o arquivo de aprovados");
        }

        try (
                FileOutputStream outputStream = new FileOutputStream(diretorio + "/recuperacao.csv", false);
                OutputStreamWriter streamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
                BufferedWriter bufferedWriter = new BufferedWriter(streamWriter);
        ) {
            String cabecalho = "ra;nome;media;situacao";
            bufferedWriter.write(cabecalho);
            bufferedWriter.newLine();

            for (Aluno aluno : alunos) {
                if (aluno.calcularSituacao() != "RECUPERACAO") {
                    continue;
                }

                String linha = "%s;%s;%s;%s"
                        .formatted(
                                aluno.getRa(),
                                aluno.getNome(),
                                String.format(Locale.US, "%.2f", aluno.calcularMedia()),
                                aluno.calcularSituacao()
                        );
                bufferedWriter.write(linha);
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao escrever o arquivo de alunos da recuperação");
        }

        try (
                FileOutputStream outputStream = new FileOutputStream(diretorio + "/reprovados.csv", false);
                OutputStreamWriter streamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
                BufferedWriter bufferedWriter = new BufferedWriter(streamWriter);
        ) {
            String cabecalho = "ra;nome;media;situacao";
            bufferedWriter.write(cabecalho);
            bufferedWriter.newLine();

            for (Aluno aluno : alunos) {
                if (aluno.calcularSituacao() != "REPROVADO") {
                    continue;
                }

                String linha = "%s;%s;%s;%s"
                        .formatted(
                                aluno.getRa(),
                                aluno.getNome(),
                                String.format(Locale.US, "%.2f", aluno.calcularMedia()),
                                aluno.calcularSituacao()
                        );
                bufferedWriter.write(linha);
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao escrever o arquivo de reprovados");
        }
    }

    public void processarRecuperacao(InputStream alunos, InputStream notas, String caminhoSaida) {
        List<Aluno> alunosRecebidos = new ArrayList<>();
        List<String> notasRecebidas = new ArrayList<>();

        alunosRecebidos = importarAlunos(alunos);

        Turma turma = new Turma();

        for (Aluno aluno : alunosRecebidos) {
            turma.adicionarAluno(aluno);
        }

        try (
                InputStreamReader inputStreamReader = new InputStreamReader(notas, StandardCharsets.UTF_8);
                BufferedReader reader = new BufferedReader(inputStreamReader);
        ) {
            String linha;
            reader.readLine();
            while ((linha = reader.readLine()) != null) {
                String[] colunas = linha.split(";");

                if (linha.isBlank() || colunas.length != 2) {
                    continue;
                }

                Double notaRecuperacao = 0.0;

                try {
                    notaRecuperacao = Double.valueOf(colunas[1].trim());
                } catch (NumberFormatException e) {
                    continue;
                }

                String ra = colunas[0].trim();

                notasRecebidas.add(ra);
                notasRecebidas.add(notaRecuperacao.toString());
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo de notas");
        }

        List<Aluno> alunosRecuperacao = turma.filtrarPorSituacao("RECUPERACAO");

        try (
                FileOutputStream outputStream = new FileOutputStream(caminhoSaida, false);
                OutputStreamWriter streamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
                BufferedWriter bufferedWriter = new BufferedWriter(streamWriter);
        ) {
            String cabecalho = "ra;nome;media;notaRecuperacao;mediaFinal;situacao";
            bufferedWriter.write(cabecalho);
            bufferedWriter.newLine();

            for (Aluno aluno : alunosRecuperacao) {
                Double notaRecuperacao = 0.0;

                if (notasRecebidas.contains(aluno.getRa())) {
                    Integer indiceAluno = notasRecebidas.indexOf(aluno.getRa());
                    notaRecuperacao = Double.valueOf(notasRecebidas.get(indiceAluno + 1));
                }

                Double mediaFinal = (aluno.calcularMedia() + notaRecuperacao) / 2;

                String situacao = "";

                if (mediaFinal >= 6) {
                    situacao = "APROVADO";
                } else {
                    situacao = "REPROVADO";
                }

                String linha = "%s;%s;%s;%s;%s;%s"
                        .formatted(
                                aluno.getRa(),
                                aluno.getNome(),
                                String.format(Locale.US, "%.2f", aluno.calcularMedia()),
                                String.format(Locale.US, "%.2f", notaRecuperacao),
                                String.format(Locale.US, "%.2f", mediaFinal),
                                situacao
                        );
                bufferedWriter.write(linha);
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao escrever o arquivo de reprovados");
        }
    }
}
