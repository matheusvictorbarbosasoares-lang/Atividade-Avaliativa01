/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividadeavaliativa;
import java.util.Scanner;
/**
 *
 * @author 326128144
 */
public class AtividadeAvaliativa {

//professor não irei acentuar nada pois não quero que fique aparecendo caixa de einterrogação
        
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
       int [][] sala = new int [6][8]; 
       int opcao = 0;
       
       //diferente != (não sei se você gosta que explique tudo ou n)
        while (opcao != 5) {
        System.out.println("\n<<<Menu de opcoes>>>"); // usei <> pra ficar bonitnho
        System.out.println("1 reservar assento");
        System.out.println("2 Canselar reserva");
        System.out.println("3 Exibir mapa da sala");
        System.out.println("4 Exibir quantidade de assentos livres e ocupados");
        System.out.println("5 Encerrar");
        System.out.print("\nEscolha: ");
        opcao = entrada.nextInt();
         
        //prefiro if, else e esle if do que swich case (eu tbm n sei usar muito a outra opção)
        
        if (opcao == 1) { 

                System.out.println("Digite a fileira:");
                int fileira = entrada.nextInt();

                System.out.println("Digite o assento: ");
                int assento = entrada.nextInt();

                // ajustando a opção por que começa no 0
                int linha = fileira - 1;
                int coluna = assento - 1;

                if (sala[linha][coluna] == 0) {
                    sala[linha][coluna] = 1;
                    System.out.println("Reservado");
                } else {
                    System.out.println("Ja ta ocupado");
                }
            } else if (opcao == 2) {

                System.out.println("Digite a fileira:");
                int fileira = entrada.nextInt();
                System.out.println("Digite o assento:");
                int assento = entrada.nextInt();

                int linha = fileira - 1;
                int coluna = assento - 1;

                // ta vendo se ta ocupado
                if (sala[linha][coluna] == 1){
                    sala[linha][coluna] = 0;
                    System.out.println("Cancelado");
                } else {
                    System.out.println("Ja ta livre");
                }

            } else if (opcao == 3) {

                for (int i = 0; i < 6; i++) {
                    System.out.print("Fileira " + (i + 1) + ": ");
                    for (int j = 0; j < 8; j++) {
                        System.out.print(sala[i][j] + " ");
                    }
                    System.out.println();
                }
             //mostrando
            } else if (opcao == 4) {

                int livres = 0;
                int ocupados = 0;

                for (int i = 0; i < 6; i++) {
                    for (int j = 0; j < 8; j++) {
                        if (sala[i][j] == 0) {
                            livres++;
                        } else {
                            ocupados++;
                        }
                    }
                }

                System.out.println("Livres: " + livres);
                System.out.println("Ocupados: " + ocupados);

                double porcentagem = (ocupados * 100.0) / 48;
                System.out.println("Ocupacao: " + porcentagem + "%");
            }
        }

        entrada.close();
    }
}
