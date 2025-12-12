public class Main {

    public static void main(String[] args) {
        Grafo g = new Grafo(16);

        g.aggiungiNodo(new Nodi(0, TipoNodo.VUOTO), 0);

        g.aggiungiNodo(new Nodi(1, TipoNodo.VUOTO), 1);
        g.aggiungiNodo(new Nodi(2, TipoNodo.BLOCCATO), 2);
        g.aggiungiNodo(new Nodi(3, TipoNodo.VUOTO), 3);

        g.aggiungiNodo(new Coniglio(4), 4);
        g.aggiungiNodo(new Nodi(5, TipoNodo.VUOTO), 5);
        g.aggiungiNodo(new Nodi(6, TipoNodo.VUOTO), 6);
        g.aggiungiNodo(new Nodi(7, TipoNodo.VUOTO), 7);
        g.aggiungiNodo(new Coniglio(8), 8);
        g.aggiungiNodo(new Nodi(9, TipoNodo.VUOTO), 9);

        g.aggiungiNodo(new Carota(10), 10);
        g.aggiungiNodo(new Coniglio(11), 11);
        g.aggiungiNodo(new Carota(12), 12);
        g.aggiungiNodo(new Carota(13), 13);
        g.aggiungiNodo(new Carota(14), 14);
        g.aggiungiNodo(new Coniglio(15), 15);
        g.aggiungiNodo(new Carota(16), 16);

        g.collegaNodi(0, 1);
        g.collegaNodi(0, 2);
        g.collegaNodi(0, 3);

        g.collegaNodi(1,4);
        g.collegaNodi(1,5);
        g.collegaNodi(1,6);
        g.collegaNodi(1,7);
        g.collegaNodi(2,8);
        g.collegaNodi(3,9);

        g.collegaNodi(5,10);
        g.collegaNodi(6,11);
        g.collegaNodi(7,12);
        g.collegaNodi(7,13);
        g.collegaNodi(9,14);
        g.collegaNodi(9,15);
        g.collegaNodi(9,16);




    }
}
