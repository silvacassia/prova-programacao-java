/* Enunciado:
Um sistema de telemetria foi instalado para monitorar a temperatura de um rack de servidores críticos no Data Center da universidade.
O sistema armazena as leituras de hora em hora para análise preventiva de superaquecimento.
Escreva um programa que declare e inicialize um vetor (array) de double com capacidade de armazenar exatamente 24 leituras de
temperatura (representando as 24 horas de um dia).

Requisitos:
1. Carga e Validação: O programa deve receber via teclado as 24 temperaturas. Cada temperatura deve estar obrigatoriamente na faixa
operacional entre 15.0°C e 60.0°C. Se o usuário digitar um valor fora desse faixa, o programa deve exibir uma mensagem de erro e obrigar
a redigitação para aquela hora específica até que um valor válido seja inserido.

2. Processamento Estatístico: Após o preenchimento completo do vetor, o sistema deve varrer os dados armazenados e exibir:
- A temperatura média registrada no dia.
- A maior temperatura do dia e em qual hora (índice do vetor) ela ocorreu pela primeira vez.
- A quantidade de horas em que a temperatura ficou rigorosamente acima da média calculada.

3. Calibração: Crie um segundo vetor de mesma dimensão ($N=24$) que receberá um ajuste de calibração técnica: para cada posição,
se a temperatura original for estritamente maior que 40.0°C, o novo vetor deve armazenar a temperatura original subtraída de 1.5°C;
caso contrário, armazena exatamente o mesmo valor original. Exiba este novo vetor calibrado no console.

Análise:
OK

Entradas:
Ler as 24 temperaturas (que representam as 24 horas de um dia).

Processos:
Para a Carga e Validação:
1. Iniciar um vetor double e armazenando 24 temperaturas.
2. Iniciar um laço de repetição para receber e digitar a temperatura, comparar se a temperatura é maior ou igual a 15°C e menor ou igual a 60°C,
se não, imprime que o valor está fora da faixa e solicita que digite novamente.

Para o Processamento Estatístico:
3. Iniciar outro laço de repetição para calcular a soma e média das temperaturas.
4. Comparar se a temperatura digitada é maior do que a maior temperatura do dia e em qual hora.
5. Comparar se a temperatura está acima da média.
6. Imprimir a temperatura média registrada no dia, a maior temperatura do dia e em qual hora ela ocorreu e a quantidade de horas
acima da média.

Para a Calibração:
7. Iniciar um outro vetor double armazendo as 24 temperaturas calibradas.
8. Iniciar um laço de repetição recebendo as 24 temperaturas e comparando se a temperatura original é maior que 40°C.
9. Imprimir o vetorCalibrado, iniciando um laço de repetição e recebendo a quantidade de temperaturas calibradas.
10. Por fim, imprimir a hora do dia e o vetor da temperatura calibrada.

Saídas:
Exibir a temperatura média registrada no dia, a maior temperatura do dia e em qual hora ela ocorreu e a quantidade de horas acima
da média.
*/

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        // 1. Carga e Validação
        double[] temperaturas = new double[24];
        for (int i = 0; i < temperaturas.length; i++) {
            while (true) {
                System.out.printf("Digite a temperatura para a %dª hora (entre 15.0°C e 60.0°C): ", i + 1);
                double temperatura = leitor.nextDouble();
                if (temperatura >= 15.0 && temperatura <= 60.0) {
                    temperaturas[i] = temperatura;
                    break;
                } else {
                    System.out.println("Valor fora da faixa operacional! Digite novamente.");
                }
            }
        }

        // 2. Processamento Estatístico
        double somaTemperaturas = 0;
        for (double temp : temperaturas) {
            somaTemperaturas += temp;
        }
        double mediaTemperaturas = somaTemperaturas / temperaturas.length;

        double maiorTemp = Double.MIN_VALUE;
        int horaMaiorTemp = -1;
        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] > maiorTemp) {
                maiorTemp = temperaturas[i];
                horaMaiorTemp = i;
            }
        }

        int acimaMedia = 0;
        for (double temp : temperaturas) {
            if (temp > mediaTemperaturas) {
                acimaMedia++;
            }
        }

        System.out.printf("\nTemperatura média registrada no dia: %.2f°C\n", mediaTemperaturas);
        System.out.printf("Maior temperatura do dia: %.2f°C na %dª hora\n", maiorTemp, horaMaiorTemp + 1);
        System.out.printf("Quantidade de horas acima da média: %d\n", acimaMedia);

        // 3. Calibração
        double[] temperaturasCalibradas = new double[24];
        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] > 40) {
                temperaturasCalibradas[i] = temperaturas[i] - 1.5;
            } else {
                temperaturasCalibradas[i] = temperaturas[i];
            }
        }

        System.out.println("\nVetor calibrado:");
        for (int i = 0; i < temperaturasCalibradas.length; i++) {
            System.out.printf("%dª hora: %.2f°C\n", i + 1, temperaturasCalibradas[i]);
        }
        leitor.close();
    }
}

/* Casos de Teste

Digite a temperatura para a 1ª hora (entre 15.0°C e 60.0°C): 20
Digite a temperatura para a 2ª hora (entre 15.0°C e 60.0°C): 25
Digite a temperatura para a 3ª hora (entre 15.0°C e 60.0°C): 23
Digite a temperatura para a 4ª hora (entre 15.0°C e 60.0°C): 20
Digite a temperatura para a 5ª hora (entre 15.0°C e 60.0°C): 21
Digite a temperatura para a 6ª hora (entre 15.0°C e 60.0°C): 24
Digite a temperatura para a 7ª hora (entre 15.0°C e 60.0°C): 26
Digite a temperatura para a 8ª hora (entre 15.0°C e 60.0°C): 25
Digite a temperatura para a 9ª hora (entre 15.0°C e 60.0°C): 27
Digite a temperatura para a 10ª hora (entre 15.0°C e 60.0°C): 25
Digite a temperatura para a 11ª hora (entre 15.0°C e 60.0°C): 23
Digite a temperatura para a 12ª hora (entre 15.0°C e 60.0°C): 25
Digite a temperatura para a 13ª hora (entre 15.0°C e 60.0°C): 28
Digite a temperatura para a 14ª hora (entre 15.0°C e 60.0°C): 30
Digite a temperatura para a 15ª hora (entre 15.0°C e 60.0°C): 28
Digite a temperatura para a 16ª hora (entre 15.0°C e 60.0°C): 29
Digite a temperatura para a 17ª hora (entre 15.0°C e 60.0°C): 27
Digite a temperatura para a 18ª hora (entre 15.0°C e 60.0°C): 27
Digite a temperatura para a 19ª hora (entre 15.0°C e 60.0°C): 27
Digite a temperatura para a 20ª hora (entre 15.0°C e 60.0°C): 25
Digite a temperatura para a 21ª hora (entre 15.0°C e 60.0°C): 25
Digite a temperatura para a 22ª hora (entre 15.0°C e 60.0°C): 24
Digite a temperatura para a 23ª hora (entre 15.0°C e 60.0°C): 25
Digite a temperatura para a 24ª hora (entre 15.0°C e 60.0°C): 26

Temperatura média registrada no dia: 25,21°C
Maior temperatura do dia: 30,00°C na 14ª hora
Quantidade de horas acima da média: 10

Vetor calibrado:
1ª hora: 20,00°C
2ª hora: 25,00°C
3ª hora: 23,00°C
4ª hora: 20,00°C
5ª hora: 21,00°C
6ª hora: 24,00°C
7ª hora: 26,00°C
8ª hora: 25,00°C
9ª hora: 27,00°C
10ª hora: 25,00°C
11ª hora: 23,00°C
12ª hora: 25,00°C
13ª hora: 28,00°C
14ª hora: 30,00°C
15ª hora: 28,00°C
16ª hora: 29,00°C
17ª hora: 27,00°C
18ª hora: 27,00°C
19ª hora: 27,00°C
20ª hora: 25,00°C
21ª hora: 25,00°C
22ª hora: 24,00°C
23ª hora: 25,00°C
24ª hora: 26,00°C

*/