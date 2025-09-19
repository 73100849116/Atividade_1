import java.util.Scanner;

public class Projeto1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];

        System.out.println("Informe as 8 notas anuais do aluno:");

        // Loop( ele vai rodando perguntando qual é o valor da determinada nota ) ele ler as 8 notas do usuário
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }
        // Calcula as médias bimestrais
        double[] mediaBimestral = new double[4];
        for (int i = 0; i < 4; i++) {
            mediaBimestral[i] = (notas[2 * i] + notas[2 * i + 1]) / 2;
        }
        // Calcula as médias semestrais
        double[] mediaSemestral = new double[2];
        mediaSemestral[0] = (mediaBimestral[0] + mediaBimestral[1]) / 2;
        mediaSemestral[1] = (mediaBimestral[2] + mediaBimestral[3]) / 2;

        // Calcula a média final anual a média das médias semestrais)
        double mediaFinal = (mediaSemestral[0] + mediaSemestral[1]) / 2;


        System.out.println("\nMédias Bimestrais:"); // Exibe as médias bimestrais formatadas
        for (int i = 0; i < 4; i++) {
            System.out.printf("Bimestre %d: %.2f\n", i + 1, mediaBimestral[i]);
        }

        // Exibe as médias semestrais formatadas
        System.out.println("\nMédias Semestrais:");
        for (int i = 0; i < 2; i++) {
            System.out.printf("Semestre %d: %.2f\n", i + 1, mediaSemestral[i]);
        }
        System.out.printf("\nMédia Final: %.2f\n", mediaFinal); // Exibe a média final formatada

        sc.close();
    }
}
