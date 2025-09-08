package main;

import java.io.IOException;
import java.util.Scanner;

import model.ConsultaCep;
import model.Endereco;
import model.GeradorDeArquivo;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ConsultaCep consultaCep = new ConsultaCep();

        System.out.print("Digite um número de CEP para consulta: ");
        var cep = sc.nextLine();

        try {
            Endereco novoEndereco = consultaCep.busEndereco(cep);
            System.out.println(novoEndereco);
            GeradorDeArquivo gerador = new GeradorDeArquivo();
            gerador.salvaJson(novoEndereco);
        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando aplicação.");

        }
    }
}