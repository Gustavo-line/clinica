package clinica.modelo;

import java.time.LocalDateTime;

// Record: classe curta só para guardar dados que não mudam
public record Consulta(Paciente paciente, Medico medico, LocalDateTime dataHora) implements Exibivel {

    @Override
    public String exibir() {
        // %02d mostra o número com 2 dígitos (ex.: 05)
        String data = String.format("%02d/%02d/%d %02d:%02d",
                dataHora.getDayOfMonth(), dataHora.getMonthValue(), dataHora.getYear(),
                dataHora.getHour(), dataHora.getMinute());
        return data + " | " + paciente.getNome() + " com Dr(a). " + medico.getNome();
    }
}
