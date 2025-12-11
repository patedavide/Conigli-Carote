public class Grafo {

    public Nodi[] nodi;

    public Grafo(int dimensione){
        nodi = new Nodi[dimensione];
    }

    public void aggiungiNodo(Nodi nodo, int indice){
        nodi[indice] = nodo;
    }
}
