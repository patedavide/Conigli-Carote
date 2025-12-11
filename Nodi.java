public class Nodi {
    private int id;
    private TipoNodo tipo;
    private boolean visitato;
    private Nodi genitore;
    private Nodi[] figli;
    private int numeroFigli;

    public Nodi(int id, TipoNodo tipo) {
        this.id = id;
        this.tipo = tipo;
        this.visitato = false;
    }

    public int getId() {
        return id;
    }

    public TipoNodo getTipo() {
        return tipo;
    }

    public boolean isVisitato() {
        return visitato;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setVisitato(boolean visitato) {
        this.visitato = visitato;
    }

    public void setTipo(TipoNodo tipo) {
        this.tipo = tipo;
    }

    public void aggiungiFiglio(Nodi figlio) {
        figli[numeroFigli++] = figlio;
        figlio.genitore= this.genitore;
    }


}

