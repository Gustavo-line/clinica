package clinica;

import clinica.excecao.AgendamentoException;
import clinica.modelo.Consulta;
import clinica.modelo.Medico;
import clinica.modelo.Paciente;
import clinica.servico.Clinica;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner teclado = new Scanner(System.in);
    static Clinica clinica = new Clinica();

    public static void main(String[] args) {
        String opcao = "";
        while (!opcao.equals("0")) {
            mostrarMenu();
            opcao = ler("Opção: ");

            // try/catch: se der erro, mostra a mensagem e volta ao menu
            try {
                executar(opcao);
            } catch (AgendamentoException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (DateTimeException e) {
                System.out.println("Erro: data ou hora inválida.");
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite apenas números.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Erro: esse número não está na lista.");
            }
        }
    }

    static void mostrarMenu() {
        System.out.println();
        System.out.println("=== CLÍNICA ===");
        System.out.println("Pacientes: 1-Cadastrar  2-Listar  3-Editar  4-Excluir");
        System.out.println("Médicos:   5-Cadastrar  6-Listar  7-Editar  8-Excluir");
        System.out.println("Consultas: 9-Agendar  10-Listar  11-Remarcar  12-Cancelar");
        System.out.println("0-Sair");
    }

    // Chama o método de acordo com a opção digitada
    static void executar(String opcao) {
        if (opcao.equals("1")) {
            cadastrarPaciente();
        } else if (opcao.equals("2")) {
            listarPacientes();
        } else if (opcao.equals("3")) {
            editarPaciente();
        } else if (opcao.equals("4")) {
            excluirPaciente();
        } else if (opcao.equals("5")) {
            cadastrarMedico();
        } else if (opcao.equals("6")) {
            listarMedicos();
        } else if (opcao.equals("7")) {
            editarMedico();
        } else if (opcao.equals("8")) {
            excluirMedico();
        } else if (opcao.equals("9")) {
            agendarConsulta();
        } else if (opcao.equals("10")) {
            listarConsultas();
        } else if (opcao.equals("11")) {
            remarcarConsulta();
        } else if (opcao.equals("12")) {
            cancelarConsulta();
        } else if (opcao.equals("0")) {
            System.out.println("Até logo!");
        } else {
            System.out.println("Opção inválida.");
        }
    }

    // ---------- Pacientes ----------
    static void cadastrarPaciente() {
        String nome = ler("Nome: ");
        String cpf = ler("CPF (11 números): ");
        String email = ler("E-mail: ");
        String telefone = ler("Telefone: ");
        Paciente paciente = new Paciente(nome, cpf, email, telefone);
        clinica.getPacientes().add(paciente);
        System.out.println("Paciente cadastrado!");
    }

    static void listarPacientes() {
        ArrayList<Paciente> lista = clinica.getPacientes();
        if (lista.isEmpty()) {
            System.out.println("Nenhum registro.");
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i).exibir());
        }
    }

    static void editarPaciente() {
        listarPacientes();
        int posicao = lerPosicao("Número do paciente: ");
        Paciente paciente = clinica.getPacientes().get(posicao);
        paciente.setNome(ler("Novo nome: "));
        paciente.setEmail(ler("Novo e-mail: "));
        paciente.setTelefone(ler("Novo telefone: "));
        System.out.println("Paciente atualizado!");
    }

    static void excluirPaciente() {
        listarPacientes();
        int posicao = lerPosicao("Número do paciente: ");
        clinica.excluirPaciente(posicao);
        System.out.println("Paciente excluído!");
    }

    // ---------- Médicos ----------
    static void cadastrarMedico() {
        String nome = ler("Nome: ");
        String cpf = ler("CPF (11 números): ");
        String email = ler("E-mail: ");
        String especialidade = ler("Especialidade: ");
        Medico medico = new Medico(nome, cpf, email, especialidade);
        clinica.getMedicos().add(medico);
        System.out.println("Médico cadastrado!");
    }

    static void listarMedicos() {
        ArrayList<Medico> lista = clinica.getMedicos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum registro.");
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i).exibir());
        }
    }

    static void editarMedico() {
        listarMedicos();
        int posicao = lerPosicao("Número do médico: ");
        Medico medico = clinica.getMedicos().get(posicao);
        medico.setNome(ler("Novo nome: "));
        medico.setEmail(ler("Novo e-mail: "));
        medico.setEspecialidade(ler("Nova especialidade: "));
        System.out.println("Médico atualizado!");
    }

    static void excluirMedico() {
        listarMedicos();
        int posicao = lerPosicao("Número do médico: ");
        clinica.excluirMedico(posicao);
        System.out.println("Médico excluído!");
    }

    // ---------- Consultas ----------
    static void agendarConsulta() {
        listarPacientes();
        int posicaoPaciente = lerPosicao("Número do paciente: ");
        Paciente paciente = clinica.getPacientes().get(posicaoPaciente);

        listarMedicos();
        int posicaoMedico = lerPosicao("Número do médico: ");
        Medico medico = clinica.getMedicos().get(posicaoMedico);

        LocalDateTime dataHora = lerDataHora();
        clinica.agendar(paciente, medico, dataHora);
        System.out.println("Consulta agendada!");
    }

    static void listarConsultas() {
        ArrayList<Consulta> lista = clinica.getConsultas();
        if (lista.isEmpty()) {
            System.out.println("Nenhum registro.");
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i).exibir());
        }
    }

    static void remarcarConsulta() {
        listarConsultas();
        int posicao = lerPosicao("Número da consulta: ");
        LocalDateTime novaDataHora = lerDataHora();
        clinica.remarcar(posicao, novaDataHora);
        System.out.println("Consulta remarcada!");
    }

    static void cancelarConsulta() {
        listarConsultas();
        int posicao = lerPosicao("Número da consulta: ");
        clinica.cancelar(posicao);
        System.out.println("Consulta cancelada!");
    }

    // ---------- Leitura do teclado ----------
    static String ler(String pergunta) {
        System.out.print(pergunta);
        return teclado.nextLine().trim();
    }

    static int lerNumero(String pergunta) {
        return Integer.parseInt(ler(pergunta));
    }

    // O usuário digita 1, 2, 3... mas a lista começa em 0
    static int lerPosicao(String pergunta) {
        return lerNumero(pergunta) - 1;
    }

    // LocalDateTime.of já recusa datas que não existem, como 31/02
    static LocalDateTime lerDataHora() {
        int dia = lerNumero("Dia: ");
        int mes = lerNumero("Mês: ");
        int ano = lerNumero("Ano: ");
        int hora = lerNumero("Hora (0 a 23): ");
        int minuto = lerNumero("Minuto: ");
        return LocalDateTime.of(ano, mes, dia, hora, minuto);
    }
}
