import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /*
         * TODO
         * 1) Observe o trecho de código abaixo: int INDICE = 13, SOMA = 0, K = 0;
         * Enquanto K < INDICE faça { K = K + 1; SOMA = SOMA + K; }
         * Imprimir(SOMA);
         * Ao final do processamento, qual será o valor da variável SOMA?
         */
        System.out.println("\n Questão 1 ");
        int INDICE = 13, SOMA = 0, K = 0;
        while (K < INDICE) {
            K = K + 1;
            SOMA = SOMA + K;
        }
        System.out.println("Valor da SOMA: " + SOMA);

        /*
         * TODO
         * 2) Dado a sequência de Fibonacci, onde se inicia por 0 e 1 e o próximo valor
         * sempre será a soma dos 2 valores anteriores (exemplo: 0, 1, 1, 2, 3, 5, 8,
         * 13, 21, 34...), escreva um programa na linguagem que desejar onde, informado
         * um número, ele calcule a sequência de Fibonacci e retorne uma mensagem
         * avisando se o número informado pertence ou não a sequência.
         */
        System.out.println("\n Questão 2 ");
        System.out.print("Informe um número para verificar na sequência Fibonacci: ");
        int num = sc.nextInt();
        int a = 0, b = 1;
        boolean pertence = (num == 0 || num == 1);
        while (b < num) {
            int temp = b;
            b = a + b;
            a = temp;
            if (b == num) {
                pertence = true;
                break;
            }
        }
        System.out.println(pertence
                ? num + " pertence à sequência de Fibonacci."
                : num + " NÃO pertence à sequência de Fibonacci.");

        /*
         * TODO
         * 3) Dado um vetor que guarda o valor de faturamento diário de uma
         * distribuidora, faça um programa, na linguagem que desejar, que calcule e
         * retorne:
         * • O menor valor de faturamento ocorrido em um dia do mês;
         * • O maior valor de faturamento ocorrido em um dia do mês;
         * • Número de dias no mês em que o valor de faturamento diário foi superior à
         * média mensal.
         */
        System.out.println("\n Questão 3 ");
        String caminho = "src/dados.json";
        List<Double> valores = new ArrayList<>();

        try (FileReader fr = new FileReader(caminho)) {
            StringBuilder conteudo = new StringBuilder();
            int i;
            while ((i = fr.read()) != -1) {
                conteudo.append((char) i);
            }
            String texto = conteudo.toString();
            String[] partes = texto.split("\"valor\":");
            for (int j = 1; j < partes.length; j++) {
                String numeroStr = partes[j].split("[,}]")[0].trim();
                double valor = Double.parseDouble(numeroStr);
                if (valor > 0) {
                    valores.add(valor);
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
            return;
        }

        if (valores.isEmpty()) {
            System.out.println("Não há valores de faturamento válidos.");
            return;
        }

        double menor = valores.get(0);
        double maior = valores.get(0);
        double soma = 0;
        for (double v : valores) {
            if (v < menor)
                menor = v;
            if (v > maior)
                maior = v;
            soma += v;
        }
        double media = soma / valores.size();
        int diasAcimaMedia = 0;
        for (double v : valores) {
            if (v > media)
                diasAcimaMedia++;
        }

        System.out.println("Menor faturamento: " + menor);
        System.out.println("Maior faturamento: " + maior);
        System.out.println("Dias acima da média: " + diasAcimaMedia);

        /*
         * TODO
         * 4) Dado o valor de faturamento mensal de uma distribuidora, detalhado por
         * estado:
         * • SP – R$67.836,43
         * • RJ – R$36.678,66
         * • MG – R$29.229,88
         * • ES – R$27.165,48
         * • Outros – R$19.849,53
         */
        System.out.println("\n Questão 4 ");
        double sp = 67836.43;
        double rj = 36678.66;
        double mg = 29229.88;
        double es = 27165.48;
        double outros = 19849.53;
        double total = sp + rj + mg + es + outros;
        System.out.printf("SP: %.2f%%\n", sp / total * 100);
        System.out.printf("RJ: %.2f%%\n", rj / total * 100);
        System.out.printf("MG: %.2f%%\n", mg / total * 100);
        System.out.printf("ES: %.2f%%\n", es / total * 100);
        System.out.printf("Outros: %.2f%%\n", outros / total * 100);

        /*
         * TODO
         * 5) Escreva um programa que inverta os caracteres de um string.
         */
        System.out.println("\n Questão 5 ");
        sc.nextLine();
        System.out.print("Digite uma string para inverter: ");
        String original = sc.nextLine();
        String invertida = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            invertida += original.charAt(i);
        }
        System.out.println("String invertida: " + invertida);

        sc.close();
    }
}
