package jvanzella.pucrs;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContaTest {
    private Conta conta;

    // atividade 3
    @Test
    public void testeConstrutorComParametro() {
        conta = new Conta(500.0);
        assertEquals(500.0, conta.getSaldo());
    }

    @Test
    public void testeConstrutorSemParametro() {
        conta = new Conta();
        assertEquals(0.0, conta.getSaldo());
    }

    @Test
    public void testeGetSetSaldo() {
        conta = new Conta();
        conta.setSaldo(300.0);
        assertEquals(300.0, conta.getSaldo());
    }

   @Test
    public void testeDepositar() {
        conta = new Conta(0.0);
        conta.depositar(1000.0);
        assertEquals(1000.0, conta.getSaldo());
    }

    @Test
    public void testeSacar() {
        conta = new Conta(1000.0);
        conta.sacar(400.0);
        assertEquals(600.0, conta.getSaldo());
    }

    @Test
    public void testeTransferir() {
        Conta origem = new Conta(1000.0);
        Conta destino = new Conta(200.0);

        origem.transferir(destino, 300.0);

        assertEquals(700.0, origem.getSaldo());
        assertEquals(500.0, destino.getSaldo());
    }

}