package Main;

import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Pessoa> lista = Pessoa.populaPessoas();

        List<Pessoa> listaMulheres = lista.stream()
                .filter(pessoa -> pessoa.getSexo().equals("Feminino"))
                .collect(Collectors.toList());

        System.out.println(listaMulheres);
    }
}
