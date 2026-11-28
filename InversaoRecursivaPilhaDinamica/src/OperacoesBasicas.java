public class OperacoesBasicas {
    public static void main(String[] args) {
        StackDinamica pilha = new StackDinamica();

        System.out.println("A pilha esta vazia? "+pilha.vazia());
        System.out.println("====");

        System.out.println("Empilhando 1 elemento:");
        pilha.push(1);
        pilha.imprimir();
        System.out.println("====");

        System.out.println("Desempilhando 1 elemento:");
        int removido = pilha.pop();
        if(removido != -1){
            System.out.println("Elemento removido: "+removido);
        } else System.out.println("Pilha vazia");

        pilha.imprimir();
        System.out.println("====");

        System.out.println("Consultar elemento no topo:");
        pilha.topo();
        System.out.println("====");

        System.out.println("Exibir elementos do topo para a base");
        pilha.imprimir();

        System.out.println("Liberar os nos da pilha ao encerrar programa:");
        pilha.esvaziar();
    }
}
