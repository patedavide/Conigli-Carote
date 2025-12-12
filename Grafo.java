public class Grafo {

    public Nodi[] nodi;

    public Grafo(int dimensione){
        dimensione = 17;
        nodi = new Nodi[dimensione];
    }

    public void aggiungiNodo(Nodi nodo, int indice){
        nodi[indice] = nodo;

    }

    public Nodi getNodo(int indice){
        return nodi[indice];
    }

    public void collegaNodi(int indicePadre, int indiceFiglio){
        Nodi padre = nodi[indicePadre];
        Nodi figlio = nodi[indiceFiglio];
        padre.aggiungiFiglio(figlio);
    }
}
