package Main;

import java.util.List;
import java.util.Objects;

public class Pessoa {
    private String nome;
    private int idade;
    private String sexo;

    public Pessoa(String nome, Integer idade, String sexo) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
    }

    public Pessoa(Pessoa pessoa) {
        this(pessoa.getNome(), pessoa.getIdade(), pessoa.getSexo());
    }

    public String getNome() {
        return nome;
    }

    public String getSexo() {
        return sexo;
    }

    public int getIdade() {
        return idade;
    }

    // AGORA É ESTÁTICO
    public static List<Pessoa> populaPessoas() {
        Pessoa pessoa1 = new Pessoa("André Ramalho", 18, "Masculino");
        Pessoa pessoa2 = new Pessoa("Roberta Andrade", 22, "Feminino");
        Pessoa pessoa3 = new Pessoa("Fabiana Alves", 23, "Feminino");
        Pessoa pessoa4 = new Pessoa("Rodrigo Pires", 33, "Masculino");
        return List.of(pessoa1, pessoa2, pessoa3, pessoa4);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pessoa pessoa = (Pessoa) o;
        return idade == pessoa.idade &&
                Objects.equals(nome, pessoa.nome) &&
                Objects.equals(sexo, pessoa.sexo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, idade, sexo);
    }

    @Override
    public String toString() {
        return nome + " (" + idade + ", " + sexo + ")";
    }
}
