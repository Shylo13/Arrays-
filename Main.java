import java.util.Scanner;

public class Main {

    public static void verMenu() {
        System.out.println("\n0 - Salir");
        System.out.println("1 - Imprimir contactos");
        System.out.println("2 - Agregar nuevo contacto");
        System.out.println("3 - Actualizar contacto");
        System.out.println("4 - Eliminar contacto");
        System.out.println("5 - Buscar contacto");
        System.out.println("6 - Ver opciones");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TelefonoMovil movil = new TelefonoMovil("600111222");
        boolean seguir = true;

        verMenu();

        while (seguir) {
            System.out.print("\nOpcion: ");
            int op = sc.nextInt();
            sc.nextLine();

            if (op == 0) {
                seguir = false;
            } else if (op == 1) {
                movil.printContacts();
            } else if (op == 2) {
                System.out.println("Nombre: ");
                String n = sc.nextLine();
                System.out.println("Telefono: ");
                String t = sc.nextLine();
                if (movil.addNewContact(Contacto.createContact(n, t))) {
                    System.out.println("Hecho");
                } else {
                    System.out.println("Error");
                }
            } else if (op == 3) {
                System.out.println("Nombre a editar: ");
                String n1 = sc.nextLine();
                Contacto c = movil.queryContact(n1);
                if (c == null) {
                    System.out.println("No existe");
                } else {
                    System.out.println("Nuevo nombre: ");
                    String n2 = sc.nextLine();
                    System.out.println("Nuevo telefono: ");
                    String t2 = sc.nextLine();
                    if (movil.updateContact(c, Contacto.createContact(n2, t2))) {
                        System.out.println("Actualizado");
                    } else {
                        System.out.println("Error");
                    }
                }
            } else if (op == 4) {
                System.out.println("Nombre: ");
                String b = sc.nextLine();
                Contacto cb = movil.queryContact(b);
                if (movil.removeContact(cb)) {
                    System.out.println("Borrado");
                } else {
                    System.out.println("No encontrado");
                }
            } else if (op == 5) {
                System.out.println("Nombre: ");
                String bus = sc.nextLine();
                Contacto f = movil.queryContact(bus);
                if (f != null) {
                    System.out.println(f.getName() + " -> " + f.getPhoneNumber());
                } else {
                    System.out.println("No existe");
                }
            } else if (op == 6) {
                verMenu();
            }
        }
    }
}