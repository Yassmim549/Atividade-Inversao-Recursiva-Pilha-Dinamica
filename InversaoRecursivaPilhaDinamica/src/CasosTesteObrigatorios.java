public class CasosTesteObrigatorios {
    public static void main(String[] args) throws Exception {
        StackDinamica pilha = new StackDinamica();

        System.out.println("Pilha Vazia? "+pilha.vazia());
        System.out.println("====");

        System.out.println("\nInverter Pilha Vazia:");
        StackDinamica.inverterPilha(pilha);
        pilha.imprimir();
        System.out.println("====");

        System.out.println("\nInverter pilha com 1 Elemento:");
        pilha.push(2);
        pilha.imprimir();
        System.out.println("===");
        StackDinamica.inverterPilha(pilha);
        pilha.imprimir();
        pilha.esvaziar();
        System.out.println("====");

        System.out.println("\nInverter Pilha com 5 Elementos:");
        pilha.push(10);
        pilha.push(1);
        pilha.push(2);
        pilha.push(5);
        pilha.push(8);
        pilha.imprimir();
        System.out.println("===");
        StackDinamica.inverterPilha(pilha);
        pilha.imprimir();
        System.out.println("===");

        pilha.esvaziar();
        System.out.println("=======");

        System.out.println("\nInversão com Valores Repetidos:");
        pilha.push(8);
        pilha.push(2);
        pilha.push(10);
        pilha.push(1);
        pilha.push(2);
        pilha.push(5);
        pilha.push(8);
        pilha.imprimir();
        System.out.println("===");
        StackDinamica.inverterPilha(pilha);
        pilha.imprimir();
        pilha.esvaziar();
        System.out.println("====");

        System.out.println("\n2 Inversoes Consecutivas:");
        pilha.push(8);
        pilha.push(2);
        pilha.push(10);
        pilha.push(1);
        pilha.push(2);
        pilha.push(5);
        pilha.push(8);
        pilha.imprimir();
        System.out.println("===");
        StackDinamica.inverterPilha(pilha);
        pilha.imprimir();
        System.out.println("===");
        StackDinamica.inverterPilha(pilha);
        pilha.imprimir();
        pilha.esvaziar();
        System.out.println("====");

        System.out.println("Tentativa de Consultar ou desempilhar uma pilha vazia");
        pilha.pop();
    }
}
