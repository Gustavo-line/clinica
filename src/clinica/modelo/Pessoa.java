package clinica.modelo;

import clinica.excecao.AgendamentoException;

// Classe "mãe" de Paciente e Medico (abstrata: não dá para criar uma "Pessoa" sozinha)
public abstract class Pessoa implements Exibivel {
    private String nome;
    private String cpf;
    private String email;

    public Pessoa(String nome, String cpf, String email) {
        setNome(nome);
        setCpf(cpf);
        setEmail(email);
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    // Os setters validam antes de guardar
    public void setNome(String nome) {
        if (nome.trim().isEmpty()) {
            throw new AgendamentoException("O nome é obrigatório.");
        }
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        // só confere se tem 11 caracteres e se todos são números (não confere se o CPF é real)
        if (cpf.length() != 11) {
            throw new AgendamentoException("CPF inválido. Digite 11 números.");
        }
        for (int i = 0; i < cpf.length(); i++) {
            if (!Character.isDigit(cpf.charAt(i))) {
                throw new AgendamentoException("CPF inválido. Digite apenas números.");
            }
        }
        this.cpf = cpf;
    }

    public void setEmail(String email) {
        if (!email.contains("@") || !email.contains(".")) {
            throw new AgendamentoException("E-mail inválido.");
        }
        this.email = email;
    }
}
