import java.util.Scanner;

public class Interface {
    public static void exibirMenu(Scanner entrada, StackDinamica pilhaInterface){
        int op;

        do {
            System.out.println();
            System.out.println("======");
            System.out.println("Opcoes:");
            System.out.println("1 - Empilhar um numero");
            System.out.println("2 - Desempilhar um numero");
            System.out.println("3 - Consultar topo");
            System.out.println("4 - Exibir pilha");
            System.out.println("5 - Inverter pilha");
            System.out.println("0 - Encerrar prpgrama");
            System.out.println("====\n");
            System.out.print("Escolha uma opcao: ");
            op = entrada.nextInt();

            switch (op) {
                case 1:
                    System.out.print("Adicionado na pilha: ");
                    int adicionar = entrada.nextInt();
                    pilhaInterface.push(adicionar);
                    break;
                case 2:
                    int removido = pilhaInterface.pop();
                    if(removido != -1){
                     System.out.print("Desempilhado: "+removido);   
                    }
                    break;
                case 3:
                    if(!pilhaInterface.vazia()){
                        System.out.println("Consultando topo..:");
                        pilhaInterface.topo().getDado();
                    } else{
                        System.out.println("Pilha vazia");
                    }
                    break;
                case 4:
                    System.out.println("Exibindo pilha..:");
                    pilhaInterface.imprimir();
                    break;
                case 5:
                    System.out.println("Invertendo a pilha..:");
                    StackDinamica.inverterPilha(pilhaInterface);
                    break;
                case 0:
                    System.out.println("Encerrando programa...");
                    pilhaInterface.esvaziar();
                    break;
                default:
                    System.out.println("Opcao invalida");
                    break;
            }
        } while (op != 0);
    }
        
}
