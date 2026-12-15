# Sistema de Agendamento de Consultas Médicas

## Como executar

Linux ou Mac:
```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out clinica.Main
```

Windows (PowerShell):
```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out clinica.Main
```

Em uma IDE (IntelliJ, VS Code, Eclipse), basta abrir a pasta e executar `Main.java`.

## Funcionalidades

- Pacientes e médicos: cadastrar, listar, editar e excluir.
- Consultas: agendar, listar (relatório), remarcar e cancelar.
- Regras: não agenda no passado nem em horário já ocupado do médico; não exclui quem tem consulta marcada.
- Validações: nome obrigatório, CPF com 11 números, e-mail e data (dia, mês, ano, hora e minuto).

## Onde está cada conceito

| Conceito | Onde |
|---|---|
| Classes e objetos | `Paciente`, `Medico`, `Clinica` |
| Record | `Consulta` |
| Encapsulamento | atributos privados com getters e setters |
| Herança | `Paciente` e `Medico` herdam de `Pessoa` |
| Polimorfismo | `exibir()` funciona de um jeito em cada classe |
| Interface | `Exibivel` |
| Coleções | `ArrayList` em `Clinica` |
| Exceções | `AgendamentoException` e o `try/catch` do `Main` |

## Diagrama de classes

```mermaid
classDiagram
direction TB

class Exibivel {
  <<interface>>
  +exibir() String
}
class Pessoa {
  <<abstract>>
  -String nome
  -String cpf
  -String email
  +getNome() String
  +getCpf() String
  +getEmail() String
  +setNome(String)
  +setCpf(String)
  +setEmail(String)
}
class Paciente {
  -String telefone
  +getTelefone() String
  +setTelefone(String)
  +exibir() String
}
class Medico {
  -String especialidade
  +getEspecialidade() String
  +setEspecialidade(String)
  +exibir() String
}
class Consulta {
  <<record>>
  Paciente paciente
  Medico medico
  LocalDateTime dataHora
  +exibir() String
}
class Clinica {
  -ArrayList~Paciente~ pacientes
  -ArrayList~Medico~ medicos
  -ArrayList~Consulta~ consultas
  +getPacientes() ArrayList~Paciente~
  +getMedicos() ArrayList~Medico~
  +getConsultas() ArrayList~Consulta~
  +agendar(Paciente, Medico, LocalDateTime)
  +remarcar(int, LocalDateTime)
  +cancelar(int)
  +excluirPaciente(int)
  +excluirMedico(int)
}
class AgendamentoException {
  <<exception>>
}
class Main {
  +main(String[])$
}

Exibivel <|.. Pessoa
Exibivel <|.. Consulta
Pessoa <|-- Paciente
Pessoa <|-- Medico
RuntimeException <|-- AgendamentoException
Consulta --> Paciente
Consulta --> Medico
Clinica o-- Paciente
Clinica o-- Medico
Clinica o-- Consulta
Main --> Clinica
Pessoa ..> AgendamentoException : lança
Clinica ..> AgendamentoException : lança
```
