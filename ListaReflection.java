
import java.util.List;
import java.lang.reflect.Method;

public class ListaReflection {

    private List<String> lista;

    public static void main(String[] args) throws Exception {

        ListaReflection objeto = new ListaReflection();

        // 1. Instanciando ArrayList via Reflection
        Class<?> classe = Class.forName("java.util.ArrayList");

        Object instancia = classe.getDeclaredConstructor().newInstance();

        objeto.lista = (List<String>) instancia;

        // 2. Adicionando elementos via Reflection
        Method metodoAdd = objeto.lista.getClass()
                .getMethod("add", Object.class);

        metodoAdd.invoke(objeto.lista, "Java");
        metodoAdd.invoke(objeto.lista, "Reflection");
        metodoAdd.invoke(objeto.lista, "Programação");

        // 3. Obtendo o método iterator via Reflection
        Class<?> classeIterator = Class.forName("java.util.Iterator");

        Method metodoIterator = objeto.lista.getClass()
                .getMethod("iterator");

        Object iterador = metodoIterator.invoke(objeto.lista);

        // 4. Obtendo os métodos hasNext e next via Reflection
        Method metodoHasNext = classeIterator.getMethod("hasNext");
        Method metodoNext = classeIterator.getMethod("next");

        // 5. Percorrendo a lista via Reflection
        System.out.println("Elementos da lista:");

        while ((boolean) metodoHasNext.invoke(iterador)) {

            Object valor = metodoNext.invoke(iterador);

            System.out.println(valor);
        }
    }
}
