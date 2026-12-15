package clinica.servico;

import clinica.excecao.AgendamentoException;
import clinica.modelo.Consulta;
import clinica.modelo.Medico;
import clinica.modelo.Paciente;

import java.time.LocalDateTime;
import java.util.ArrayList;

// Guarda as listas e aplica as regras do sistema
public class Clinica {
    private ArrayList<Paciente> pacientes = new ArrayList<>();
    private ArrayList<Medico> medicos = new ArrayList<>();
    private ArrayList<Consulta> consultas = new ArrayList<>();

    public ArrayList<Paciente> getPacientes() {
        return pacientes;
    }

    public ArrayList<Medico> getMedicos() {
        return medicos;
    }

    public ArrayList<Consulta> getConsultas() {
        return consultas;
    }

    public void agendar(Paciente paciente, Medico medico, LocalDateTime dataHora) {
        validarHorario(medico, dataHora);
        consultas.add(new Consulta(paciente, medico, dataHora));
    }

    // Como o record não muda, remarcar é trocar a consulta antiga por uma nova
    public void remarcar(int posicao, LocalDateTime novaDataHora) {
        Consulta antiga = consultas.get(posicao);
        validarHorario(antiga.medico(), novaDataHora);
        consultas.set(posicao, new Consulta(antiga.paciente(), antiga.medico(), novaDataHora));
    }

    public void cancelar(int posicao) {
        consultas.remove(posicao);
    }

    private void validarHorario(Medico medico, LocalDateTime dataHora) {
        if (dataHora.isBefore(LocalDateTime.now())) {
            throw new AgendamentoException("A data já passou.");
        }
        for (Consulta c : consultas) {
            if (c.medico() == medico && c.dataHora().equals(dataHora)) {
                throw new AgendamentoException("O médico já tem consulta nesse horário.");
            }
        }
    }

    public void excluirPaciente(int posicao) {
        Paciente paciente = pacientes.get(posicao);
        for (Consulta c : consultas) {
            if (c.paciente() == paciente) {
                throw new AgendamentoException("Paciente tem consulta agendada. Cancele antes.");
            }
        }
        pacientes.remove(posicao);
    }

    public void excluirMedico(int posicao) {
        Medico medico = medicos.get(posicao);
        for (Consulta c : consultas) {
            if (c.medico() == medico) {
                throw new AgendamentoException("Médico tem consulta agendada. Cancele antes.");
            }
        }
        medicos.remove(posicao);
    }
}
