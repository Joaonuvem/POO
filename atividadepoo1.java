/*
Código por: João carlos de sousa Gurgel rocha.
 */

import java.util.Scanner;

public class atividadepoo1 {

    /*
    Nível 1: Entrada, Processamento e Saída
    */

    /**
    Questão 1: Calcula o estoque médio de uma peça[cite: 8].
    ESTOQUE MÉDIO = (QUANTIDADE_MÍNIMA + QUANTIDADE_MÁXIMA) / 2[cite: 9].
     */
    public static void questao1() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Estoque Médio ");

        System.out.print("Digite a quantidade mínima da peça: ");
        int qtdMinima = entrada.nextInt();

        System.out.print("Digite a quantidade máxima da peça: ");
        int qtdMaxima = entrada.nextInt();

        // Casting para double para garantir que a divisão seja exata
        double estoqueMedio = (double) (qtdMinima + qtdMaxima) / 2;

        System.out.println("O estoque médio da peça é: " + estoqueMedio);
        entrada.close();
    }

    /**
   Questão 2: Converte um valor de dólar para real[cite: 13, 14].
     */
    public static void questao2() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Conversor de Dólar para Real ");

        System.out.print("Digite a cotação atual do dólar: ");
        double cotacaoDolar = entrada.nextDouble();

        System.out.print("Digite o valor em dólares (US$): ");
        double valorEmDolares = entrada.nextDouble();

        double valorEmReais = valorEmDolares * cotacaoDolar;

        System.out.printf("O valor de US$ %.2f equivale a R$ %.2f%n", valorEmDolares, valorEmReais);
        entrada.close();
    }

    /**
    Questão 3: Calcula a comissão de 5% de um vendedor.
     */
    public static void questao3() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Comissão de Vendas ");

        System.out.print("Digite a identificação do vendedor: ");
        int idVendedor = entrada.nextInt();

        System.out.print("Digite o código da peça: ");
        int codigoPeca = entrada.nextInt();

        System.out.print("Digite o preço unitário da peça: ");
        double precoUnitario = entrada.nextDouble();

        System.out.print("Digite a quantidade de peças vendida: ");
        int quantidadeVendida = entrada.nextInt();

        double totalVenda = precoUnitario * quantidadeVendida;
        double comissao = totalVenda * 0.05;

        System.out.println("\n Recibo ");
        System.out.println("Vendedor ID: " + idVendedor);
        System.out.println("Código da Peça: " + codigoPeca);
        System.out.printf("Valor Total da Venda: R$ %.2f%n", totalVenda);
        System.out.printf("Sua comissão é de: R$ %.2f%n", comissao);
        entrada.close();
    }

    /**
     Questão 4: Lê 4 valores e apresenta a adição e multiplicação entre eles,
    dois a dois.
     */

    public static void questao4() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Propriedade Distributiva");
        System.out.println("Digite quatro valores inteiros:\n");

        int a = entrada.nextInt();
        int b = entrada.nextInt();
        int c = entrada.nextInt();
        int d = entrada.nextInt();

        // faz as adições 
        System.out.println("Adições ");
        System.out.printf("%d + %d = %d\n", a, b, a + b);
        System.out.printf("%d + %d = %d\n", a, c, a + c);
        System.out.printf("%d + %d = %d\n", a, d, a + d);
        System.out.printf("%d + %d = %d\n", b, c, b + c);
        System.out.printf("%d + %d = %d\n", b, d, b + d);
        System.out.printf("%d + %d = %d\n", c, d, c + d);

        // realização das multiplicações
        System.out.println("\n Multiplicações ");
        System.out.printf("%d * %d = %d\n", a, b, a * b);
        System.out.printf("%d * %d = %d\n", a, c, a * c);
        System.out.printf("%d * %d = %d\n", a, d, a * d);
        System.out.printf("%d * %d = %d\n", b, c, b * c);
        System.out.printf("%d * %d = %d\n", b, d, b * d);
        System.out.printf("%d * %d = %d\n", c, d, c * d);

        entrada.close();
    }

    /**
     Questão 5: Calcula a quantidade de litros de combustível gasta em uma viagem.
     O carro faz 12 Km por litro.
     */
    public static void questao5() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Consumo de Combustível ");

        System.out.print("Digite o tempo gasto na viagem (em horas): ");
        double tempo = entrada.nextDouble();

        System.out.print("Digite a velocidade média (em Km/h): ");
        double velocidade = entrada.nextDouble();

        double distancia = tempo * velocidade;
        double litrosUsados = distancia / 12;

        System.out.println("\n Resumo da Viagem ");
        System.out.printf("Velocidade Média: %.2f Km/h\n", velocidade);
        System.out.printf("Tempo Gasto: %.2f horas\n", tempo);
        System.out.printf("Distância Percorrida: %.2f Km\n", distancia);
        System.out.printf("Quantidade de Litros Utilizada: %.2f L\n", litrosUsados);
        entrada.close();
    }

    /**
    Questão 6: Converte temperatura de Celsius para Fahrenheit.
    fórmula: F = (9 * C + 160) / 5.
     */
    public static void questao6() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Celsius para Fahrenheit ");

        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        double celsius = entrada.nextDouble();

        double fahrenheit = (9 * celsius + 160) / 5;

        System.out.printf("%.2f°C equivalem a %.2f°F\n", celsius, fahrenheit);
        entrada.close();
    }

    /**
    Questão 7: Converte temperatura de Fahrenheit para Celsius
    Fórmula: C = (F - 32) * 5 / 9
     */
    public static void questao7() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Fahrenheit para Celsius ");

        System.out.print("Digite a temperatura em graus Fahrenheit (°F): ");
        double fahrenheit = entrada.nextDouble();

        double celsius = (fahrenheit - 32) * 5.0 / 9.0;

        System.out.printf("%.2f°F equivalem a %.2f°C\n", fahrenheit, celsius);
        entrada.close();
    }

    /**
     * Questão 8: Calcula o volume de uma lata de óleo (cilindro).
     * Fórmula: V = 3.14159 * R * R * A.
     */
    public static void questao8() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Volume da Lata de Óleo ");

        System.out.print("Digite o raio da lata (em cm): ");
        double raio = entrada.nextDouble();

        System.out.print("Digite a altura da lata (em cm): ");
        double altura = entrada.nextDouble();

        double volume = 3.14159 * raio * raio * altura;

        System.out.printf("O volume da lata é de %.2f cm³\n", volume);
        entrada.close();
    }

    /**
    Questão 9: Converte idade (anos, meses, dias) para apenas dias.
    Considera ano com 365 dias e mês com 30 dias.
     */
    public static void questao9() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Idade em Dias ");

        System.out.print("Digite sua idade em anos: ");
        int anos = entrada.nextInt();

        System.out.print("Digite os meses: ");
        int meses = entrada.nextInt();

        System.out.print("Digite os dias: ");
        int dias = entrada.nextInt();

        int idadeEmDias = (anos * 365) + (meses * 30) + dias;

        System.out.println("Sua idade expressa em dias é: " + idadeEmDias + " dias.");
        entrada.close();
    }

    /**
     * Questão 10: Lê dois números inteiros e mostra todos os relacionamentos
     * de ordem existentes entre elesd.
     */
    public static void questao10() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Relações de Ordem ");
        System.out.println("Digite dois números inteiros:");
        int num1 = entrada.nextInt();
        int num2 = entrada.nextInt();

        System.out.printf("\nAnalisando os números %d e %d:\n", num1, num2);

        if (num1 == num2) {
            System.out.println("São Iguais ");
        } else {
            System.out.println("Não são Iguais ");
        }

        if (num1 > num2) {
            System.out.println("O primeiro é Maior que o segundo");
        }

        if (num1 < num2) {
            System.out.println("O primeiro é Menor que o segundo.");
        }

        if (num1 >= num2) {
            System.out.println("O primeiro é Maior ou Igual ao segundo");
        }

        if (num1 <= num2) {
            System.out.println("O primeiro é Menor ou Igual ao segundo");
        }
        entrada.close();
    }

    public static void main(String[] args) {
        
         questao1();

        // questao2();

        // questao3();

        // questao4();

        // questao5();

        //questao6();

        // questao7();

        // questao8();

        // questao9();

        // questao10();

        //Bah neh.
    }
}