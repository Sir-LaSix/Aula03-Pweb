import java.util.Scanner;

public class Equacao {


    Scanner entrada = new Scanner(System.in);
    int a;
    int b;
    int c;
    int delta;
    //variaveis

    public void calcDelta() {
        //metodo para calcular o delta
        delta = (b * b) - 4 * a * c;

    }

    String raiz() {

        if (delta < 0) {
            return ("Não existe raiz real");
        }
        else if (delta == 0) {
            return ("Existe UMA raiz real");
        } else
            return ("Existem DUAS raizes reais");

    }
    //metodo para mostrar as 3 opcoes de raizes (com base no delta)
    //Usa for para dizer se ha ou nao raiz real

}