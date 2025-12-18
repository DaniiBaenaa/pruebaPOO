import java.util.ArrayList;

public class Red {
    private ArrayList<nodo> nodos;
    Red(){
        nodos = new ArrayList<>();

    }
    void agregarNodo(nodo n){
        if(!nodos.contains(n))
            nodos.add(n);
    }

    void connectar(nodo a , nodo b){
        a.connectar(b);
        b.connectar(a);
    }

    void mostrar(){
        System.out.println("===Grafo===");
        for (nodo n : nodos){
            System.out.println(n + "-->" + h.getVecinos());
        }
    }
    
}
