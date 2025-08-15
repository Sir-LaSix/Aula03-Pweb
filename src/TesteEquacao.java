import java.util.Scanner;

public class TesteEquacao {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Calculo equação de segundo grau!!!");

            Equacao eq = new Equacao();

                System.out.println("Digite o primeiro valor: ");
                eq.a = leitor.nextInt();
                System.out.println("Digite o segundo valor: ");
        eq.b = leitor.nextInt();
                System.out.println("Digite o terceiro valor: ");
        eq.c = leitor.nextInt();
        eq.calcDelta();

        System.out.println("Delta = " + eq.delta + " - " + eq.raiz());

            }
        }

