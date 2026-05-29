/* Enunciado:
Desenvolva um programa em Java que implemente a lógica de auditoria de movimentações diárias para uma cooperativa de crédito local.
O sistema deve ler uma quantidade indeterminada de transações financeiras realizadas em um terminal de autoatendimento. Para cada
transação, o programa deve ler o tipo de operação (um caractere: 'D' para Depósito ou 'S' para Saque) e o valor da transação (double).
A leitura dos dados deve ser encerrada imediatamente quando for digitado o valor 0 (zero) para a transação.
Ao final do processamento, o programa deve exibir:
1. O valor total acumulado em Depósitos.
2. O valor total acumulado em Saques.
3. A média aritmética exclusivamente dos valores de Saque válidos realizados.
4. O percentual de transações de Depósito em relação ao total geral de transações processadas.

Análise:
OK

Entradas:
ler o tipo de depósito (um caractere: 'D' para Depósito ou 'S' para Saque)
ler o valor da transação.

Processos:
1. Criar as variáveis double para depositoTotal e saqueTotal.
2. Criar as variáveis int para totalTransacoes, totalDepositos e totalSaques.
3. Abrir um System.out.println para digitar as transações financeiras ('D' para Depósito ou 'S' para Saque e 0 para encerrar)
4. Fazer um laço de repetição para o tipo de operação.
5. Comparar se o tipo de operação é igual a zero e se o tipo de operação é diferente de'D' e diferente de 'S'.
6. Fazer outro laço de repetição para o valor da transação e comparar se o valor é menor ou igual a 0.
7. Comparar se o tipo de operação é igual ao caractere 'D', senão se é igual ao 'S'.
8. Por fim, exibir o valor total acumulado em Depósitos, o valor total acumulado em Saques, a média aritmética dos valores de Saque
válidos realizados e o percentual de transações de Depósito em relação ao total de transações processadas.

Saídas:
Exibir o valor total acumulado em Depósitos, o valor total acumulado em Saques, a média aritmética dos valores de Saque
válidos realizados e o percentual de transações de Depósito em relação ao total de transações processadas.
*/

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {

        Scanner leitor = new Scanner (System.in);
        
        double depositoTotal = 0;
        double saqueTotal = 0;
        int totalTransacoes = 0;
        int totalDepositos = 0;
        int totalSaques = 0;

        System.out.println("Digite as transações financeiras. Digite 'D' para Depósito, 'S' para Saque e 0 para encerrar:");

        while (true) {
            System.out.print("Tipo de operação (D/S): ");
            char tipoOperacao = leitor.next().charAt(0);

            if (tipoOperacao == '0') {
                break;
            }

            if (tipoOperacao != 'D' && tipoOperacao != 'S') {
                System.out.println("Tipo de operação inválido. Por favor, digite D ou S.");
                continue;
            }

            double valorTransacao = 0;

            while (true) {
                System.out.print("Valor da transação: ");
                valorTransacao = leitor.nextDouble();

                if (valorTransacao <= 0) {
                    System.out.println("Valor Inválido. Por favor, digite um valor maior que zero.");
                } else {
                    break;
                }
            }

            totalTransacoes++;

            if (tipoOperacao == 'D') {
                depositoTotal += valorTransacao;
                totalDepositos++;
            } else if (tipoOperacao == 'S') {
                saqueTotal += valorTransacao;
                totalSaques++;
            }
        }

        leitor.close();

        System.out.println("\nRelatório de Auditoria:");

        if (totalTransacoes > 0) {
            double mediaSaque = (double) saqueTotal / totalSaques;
            double percentualDepositos = ((double) totalDepositos / totalTransacoes) * 100;

            System.out.println("1. Valor total acumulado em Depósitos: R$" + String.format("%.2f", depositoTotal));
            System.out.println("2. Valor total acumulado em Saques: R$" + String.format("%.2f", saqueTotal));
            System.out.println("3. Média aritmética dos valores de Saque válidos realizados: R$" + String.format("%.2f", mediaSaque));
            System.out.println("4. Percentual de transações de Depósito em relação ao total geral de transações processadas: " + String.format("%.2f%%", percentualDepositos));
        } else {
            System.out.println("Nenhuma transação foi realizada.");
        }
    }
}

/* Casos de Teste

Digite as transações financeiras. Digite 'D' para Depósito, 'S' para Saque e 0 para encerrar:
Tipo de operação: (D/S): D
Valor da transação: 200
Tipo de operação: (D/S): S
Valor da transação: 100
Tipo de operação: (D/S): 0

Relatório de Auditoria:
1. Valor total acumulado em Depósitos: R$200,00
2. Valor total acumulado em Saques: R$100,00
3. Média aritmética dos valores de Saque válidos realizados: R$100,00
4. Percentual de transações de Depósito em relação ao total geral de transações processadas: 50,00%


Digite as transações financeiras. Digite 'D' para Depósito, 'S' para Saque e 0 para encerrar:
Tipo de operação: (D/S): S
Valor da transação: 500
Tipo de operação: (D/S): 0

Relatório de Auditoria:
1. Valor total acumulado em Depósitos: R$0,00
2. Valor total acumulado em Saques: R$500,00
3. Média aritmética dos valores de Saque válidos realizados: R$500,00
4. Percentual de transações de Depósito em relação ao total geral de transações processadas: 0,00%


Digite as transações financeiras. Digite 'D' para Depósito, 'S' para Saque e 0 para encerrar:
Tipo de operação: (D/S): 1
Tipo de operação inválido. Por favor, digite D ou S.
Tipo de operação: (D/S): C
Tipo de operação inválido. Por favor, digite D ou S.
Tipo de operação: (D/S): 0

Relatório de Auditoria:
Nenhuma transação foi realizada.
*/