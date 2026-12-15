package clinica.modelo;

// Herança, paciente é uma Pessoa com telefone
public class Paciente extends Pessoa {
    private String telefone;

    public Paciente(String nome, String cpf, String email, String telefone) {
        super(nome, cpf, email); // chama o construtor de Pessoa
        this.telefone = telefone;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    // Polimorfismo, paciente se exibe do seu jeito
    @Override
    public String exibir() {
        return "Paciente: " + getNome() + " | CPF: " + getCpf()
                + " | E-mail: " + getEmail() + " | Tel: " + telefone;
    }
}
