import java.beans.beancontext.BeanContextContainerProxy;
import java.util.*;

public class Telefonos2 {
    public static void main(String[] args) {
        Map<String, List<String>> contactos = new HashMap<>();
        List telefonos = new ArrayList<>();
        telefonos.add("12345");
        telefonos.add("645342");
        contactos.put("pepe", telefonos);

        telefonos = new ArrayList<>();
        telefonos.add("32342");
        contactos.put("Maria", telefonos);

        List<String> telefonospepe = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        String contacto = sc.nextLine();
        telefonospepe = contactos.get(contacto);
        for (String t : telefonospepe) {
            System.out.println(t);

        }


    }
}
