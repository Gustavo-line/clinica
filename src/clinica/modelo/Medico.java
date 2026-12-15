package clinica.modelo;

// Herança, medico é uma Pessoa com especialidade
public class Medico extends Pessoa {
    private String especialidade;

    public Medico(String nome, String cpf, String email, String especialidade) {
        super(nome, cpf, email);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    // Polimorfismo, medico se exibe de outro jeito
    @Override
    public String exibir() {
        return "Dr(a). " + getNome() + " | " + especialidade + " | CPF: " + getCpf()
                + " | E-mail: " + getEmail();
    }
}
