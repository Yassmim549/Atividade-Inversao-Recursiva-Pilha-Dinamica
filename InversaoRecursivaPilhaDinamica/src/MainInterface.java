import java.util.Scanner;

public class MainInterface {
    public static void main(String[] args) {
        StackDinamica pilhaInterface = new StackDinamica();

        Scanner entrada = new Scanner(System.in);

        Interface.exibirMenu(entrada, pilhaInterface);

        entrada.close();
    }
}
