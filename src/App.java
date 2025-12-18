public class App {
    public static void main(String[] args) throws Exception {
        Red red = new Red();

        nodo a = new nodo("A");
        nodo b = new nodo("B");
        nodo c = new nodo("C");
        nodo d = new nodo("D");
        nodo e = new nodo("E");

        red.agregarNodo(a);
        red.agregarNodo(b);
        red.agregarNodo(c);
        red.agregarNodo(d);
        red.agregarNodo(e);

        red.connectar(a, b);

        red.connectar(b, c);
        red.connectar(b, d);

        red.connectar(c, e);
        red.connectar(b, e);
        
        red.mostrar();



        }
}
