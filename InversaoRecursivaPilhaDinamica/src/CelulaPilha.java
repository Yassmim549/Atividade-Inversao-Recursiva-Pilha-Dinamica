public class CelulaPilha {
    int num;
    CelulaPilha anterior;


    public CelulaPilha(){}

    public CelulaPilha(int num, CelulaPilha anterior){
        this.num = num;
        this.anterior = anterior;
    }

    public int getDado(){
        return this.num;
    }

    public int setDado(int num){
        this.num = num;
        return num;
    }

    public CelulaPilha getAnterior(){
        return (this.anterior);
    }

    public CelulaPilha setAnterior(CelulaPilha anterior){
        this.anterior = anterior;
        return anterior;
    }
}
