package program.coleta.dados;
import java.util.Random;
/*
 PROJETO: Coletor de Dados de Automação
 OBJETIVO: Exemplificar:
         - Coleta
         - Tratamento
         - Validação de dados industriais
*/

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    // O método main é o ponto de partida. Tudo começa aqui!

    public static void main(String[] args) {
        // Cabeçalho do sistema
        System.out.println("=============================================");
        System.out.println("| SISTEMA DE MONITORAMENTO INDUSTRIAL - V01 |");
        System.out.println("=============================================");

        // Simulação de 5 ciclos de monitoramento
        for (int i = 1; i <= 5; i++) {
            System.out.println("\nLendo os dados do processo - Ciclo: " + i);

            // 1. COLETA DE DADOS
            double valorTemperatura = lerSensor("TEMPERATURA_FORNO_01");

            // 2 e 3. TRATAMENTO E VALIDAÇÃO
            validarDadosSeg("TEMPERATURA", valorTemperatura, 20, 80);

            // Temporização simulando tempo real entre leituras
            try {
                Thread.sleep(1000); // 1 segundo
            } catch (InterruptedException e) {
                System.out.println("ERRO NO TEMPORIZADOR!");
            }
        }

        // Rodapé do sistema
        System.out.println("\n=============================================");
        System.out.println("| FIM DO MONITORAMENTO INDUSTRIAL           |");
        System.out.println("=============================================");
    }

    // MÉTODO ESPECIAL 1 - Simula leitura de sensor industrial
    public static double lerSensor(String tag) {
        Random gerador = new Random();

        // Gera um número entre 10 e 100
        double valorLido = 10 + (100 - 10) * gerador.nextDouble();

        return valorLido;
    }

    // MÉTODO ESPECIAL 2 - Validação dos dados de segurança
    public static void validarDadosSeg(String nomeSensor, double valor, double min, double max) {

        // Exibe o valor formatado
        System.out.printf("Sensor: %s / Valor atual: %.2f °C%n", nomeSensor, valor);

        // Lógica de validação
        if (valor >= min && valor <= max) {
            System.out.println(">> OPERAÇÃO NORMAL <<");
        } else {
            System.out.println(">> FORA DOS NÍVEIS DE SEGURANÇA <<");
        }
    }
}