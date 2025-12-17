package Testes;

import Main.Pessoa;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;
import java.util.stream.Collectors;

public class PrimeiroTeste {

    @Test
    public void deveConterApenasMulheres() {
        List<Pessoa> lista = Pessoa.populaPessoas();

        List<Pessoa> listaMulheres = lista.stream()
                .filter(pessoa -> pessoa.getSexo().equals("Feminino"))
                .collect(Collectors.toList());

        for (Pessoa pessoa : listaMulheres) {
            Assert.assertEquals("Feminino", pessoa.getSexo());
        }
    }
}
