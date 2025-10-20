import java.util.Stack;

public class GestorDePilas {
    private Stack<String> miPila;

    public GestorDePilas() {
        this.miPila = new Stack<>();
    }

    public void push(String e){
        miPila.push(e);
        System.out.println("Elemento apilado: " + e);
    }

    public String pop(){
        if(miPila.isEmpty()){
            System.out.println("La pila esta vacia.");
            return null;
        }
        return miPila.pop();
    }

    public String peek(){
        if(miPila.isEmpty()){
            System.out.println("La pila esta vacia.");
            return null;
        }
        return miPila.peek();
    }

    public void mostrarPila(){
        System.out.println("Elementos en la pila: " + miPila.toString());
    }
}
