public class StackDinamica {
    CelulaPilha topo;

    public void push(int num){//empilhar pilha
        CelulaPilha novaCelula = new CelulaPilha();
        novaCelula.setDado(num);
        novaCelula.setAnterior(this.topo);
        this.topo = novaCelula;
    }

    public void esvaziar(){
        while(!vazia()){
            CelulaPilha auxiliar = this.topo;
            this.topo = this.topo.getAnterior();//atualiza o topo para a celula anterior ate não ter maais elementos
            auxiliar.setAnterior(null);
        }
    }

    public int pop(){//desempilhar
        if(!vazia()){
            int elemento = this.topo.getDado();
            this.topo = this.topo.getAnterior();//atualiza o topo da pilha
            return elemento;
        } else{
            System.out.println("Pilha vazia");
            return -1;
        }
    }

    public boolean vazia(){
        if(this.topo == null){
            return true;
        } else return false;
    }


    public int sizePilha(){
        CelulaPilha p; int cont = 0;
        p = this.topo;//inicia no topoo
        while(p != null){
            p = p.getAnterior();//volta ao elemento anterior ate chegar na base da pilha
            cont++;
        }
        return cont;
    }

    public void imprimir(){
        CelulaPilha p;
        p = this.topo;
        if(vazia()){
            System.out.println("Pilha vazia");
        } else{
            while(p != null){
                System.out.println(p.getDado());
                p = p.getAnterior();//volta ate a base da pilha
            }
        }
    }

    public CelulaPilha topo(){
        if(vazia()){
            System.out.println("Pilha vazia");
            return null;
        } else{
            System.out.println(this.topo.getDado());
            return this.topo;
        }
    }


    public static void inserirNoFundo(StackDinamica pilha, int num){
        if(pilha.vazia()){
            pilha.push(num);
        } else{
            int elemento = pilha.pop();
            inserirNoFundo(pilha, num);
            pilha.push(elemento);
        }
    }

    public static void inverterPilha(StackDinamica pilha){
        if(!pilha.vazia()){
            int elemento = pilha.pop();
            inverterPilha(pilha);
            inserirNoFundo(pilha, elemento);
        }
    }
}
