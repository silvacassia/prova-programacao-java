/* Enunciado:
Uma central de triagem automatizada classifica os lotes de materiais recicláveis recebidos para gerar um relatório de eficiência e
aproveitamento de peso.
Desenvolva um programa em Java que gerencie o recebimento de 10 lotes de materiais. Para isso, você deverá criar dois vetores distintos
(arrays unidimensionais simples) que se relacionam através do mesmo índice:

- Um vetor de String com tamanho 10 para armazenar o Código do Material (ex: "PAPEL", "METAL", "VIDRO", PLASTICO).
- Um vetor de double com tamanho 10 para armazenar o Peso do Lote em quilogramas (kg).

Instruções:
1. O programa deve ler os dados dos 10 lotes e armazená-los nos respectivos vetores. O sistema deve converter automaticamente qualquer
texto digitado para maiúsculo antes do armazenamento.
2. Após a carga completa dos dados, o sistema deve solicitar ao usuário que digite um Código de Material alvo para realizar uma busca
(ex: "VIDRO").
3. O programa deve varrer os vetores e exibir o peso de todos os lotes que correspondam exatamente ao material buscado, informando o
índice (posição da memória) em que foram encontrados.
4. Caso o material buscado não possua nenhum lote registrado na base de dados, exiba a mensagem: "Nenhum lote localizado para o material
especificado".
5. Ao final da execução, calcule e exiba a soma total de peso acumulada de todos os 10 lotes armazenados, independentemente do tipo de
material.

Atenção: O uso do comando switch/case é totalmente permitido neste questão (caso deseje utilizá-lo para validar as entradas ou criar
um menu de opções para a busca).

Análise:
OK

Entradas:
ler os dados dos 10 lotes e armazená-los nos vetores.

Processos:
1. Iniciar um vetor do tipo String para armazenar 10 códigos e outro vetor do tipo double com 10 lotes armazenados em kg.
2. Iniciar um laço de repetição para receber os dados dos 10 lotes.
3. Solicitar ao usuário que digite o código do material e, em seguida, que digite o peso em kg.
4. Solicitar ao usuário que digite o código do material para busca.
5. Iniciar um boolean para validar se foi encontrado e comparar se o código do material é igual ao código alvo.
6. Se não foi encontrado, exibir "Nenhum lote localizado para o material especificado."
7. Por fim, imprimir a soma total de peso acumulado.

Saída:
Exibir a mensagem para digitar os códigos e os pesos dos 10 materiais, respectivamente. Digitar um código de material para buscar
e, por fim, exibir em quais lotes o material foi encontrado, o peso de cada um e a soma total do peso.
*/

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        
        String[] codigosMaterial = new String[10];
        double[] pesosLote = new double[10];

        // Recebendo os dados dos 10 lotes
        for(int i=0; i<10; i++) {
            System.out.println("Digite o código do material " + (i+1) + ":");
            codigosMaterial[i] = leitor.nextLine().toUpperCase();

            System.out.println("Digite o peso em quilogramas do lote " + (i+1) + ":");
            pesosLote[i] = Double.parseDouble(leitor.nextLine());
        }

        // Solicitar ao usuário um código de material para buscar
        System.out.println("Digite um código de material para buscar:");
        String codigoAlvo = leitor.nextLine().toUpperCase();

        boolean encontrado = false;
        for(int i=0; i<10; i++) {
            if(codigosMaterial[i].equals(codigoAlvo)) {
                System.out.println("Encontrado no lote " + (i+1) + ", Peso: " + pesosLote[i]);
                encontrado = true;
            }
        }

        if(!encontrado) {
            System.out.println("Nenhum lote localizado para o material especificado.");
        }

        // Calculando e exibindo a soma total de peso acumulada
        double pesoTotal = 0;
        for(double peso : pesosLote) {
            pesoTotal += peso;
        }

        System.out.println("Soma total de peso acumulada: " + pesoTotal);

        leitor.close();
    }
}


/* Casos de teste

Digite o código do material 1:
papel
Digite o peso em quilogramas do lote 1:
10
Digite o código do material 2:
vidro
Digite o peso em quilogramas do lote 2:
20
Digite o código do material 3:
metal
Digite o peso em quilogramas do lote 3:
40
Digite o código do material 4:
plastico
Digite o peso em quilogramas do lote 4:
5
Digite o código do material 5:
vidro
Digite o peso em quilogramas do lote 5:
8
Digite o código do material 6:
plastico
Digite o peso em quilogramas do lote 6:
4
Digite o código do material 7:
papel
Digite o peso em quilogramas do lote 7:
10
Digite o código do material 8:
metal
Digite o peso em quilogramas do lote 8:
50
Digite o código do material 9:
papel
Digite o peso em quilogramas do lote 9:
40
Digite o código do material 10:
vidro
Digite o peso em quilogramas do lote 10:
60
Digite um código de material para buscar:
papel
Encontrado no lote 1, Peso: 10.0
Encontrado no lote 7, Peso: 10.0
Encontrado no lote 9, Peso: 40.0
Soma total de peso acumulada: 247.0

*/