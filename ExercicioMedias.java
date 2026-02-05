import java.util.Scanner;

public class ExercicioMedias {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        double notas = 0;
        for (int i = 1; i <= 4; i++) {
            System.out.println("Digite a sua nota " + i + ": ");
            notas += s.nextInt();
        }

        String resultado = getResult(notas);
        System.out.println("A sua média é " + (notas / 4) + " portando seu resultado final é " + resultado);

    }

    public static String getResult(double notas) {
        double media = notas / 4;

        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }
}
