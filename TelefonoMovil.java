import java.util.ArrayList;

public class TelefonoMovil {
    private String myNumber;
    private ArrayList<Contacto> myContacts;

    public TelefonoMovil(String myNumber) {
        this.myNumber = myNumber;
        this.myContacts = new ArrayList<Contacto>();
    }

    private int findContact(String nombre) {
        for (int i = 0; i < myContacts.size(); i++) {
            if (myContacts.get(i).getName().equals(nombre)) {
                return i;
            }
        }
        return -1;
    }

    private int findContact(Contacto c) {
        return findContact(c.getName());
    }

    public boolean addNewContact(Contacto c) {
        if (findContact(c.getName()) >= 0) {
            return false;
        }
        myContacts.add(c);
        return true;
    }

    public boolean updateContact(Contacto viejo, Contacto nuevo) {
        int pos = findContact(viejo);
        if (pos < 0) {
            return false;
        }
        if (findContact(nuevo.getName()) != -1 && !viejo.getName().equals(nuevo.getName())) {
            return false;
        }
        myContacts.set(pos, nuevo);
        return true;
    }

    public boolean removeContact(Contacto c) {
        int pos = findContact(c);
        if (pos < 0) {
            return false;
        }
        myContacts.remove(pos);
        return true;
    }

    public Contacto queryContact(String n) {
        int pos = findContact(n);
        if (pos >= 0) {
            return myContacts.get(pos);
        }
        return null;
    }

    public void printContacts() {
        System.out.println("Lista de contactos:");
        for (int i = 0; i < myContacts.size(); i++) {
            Contacto c = myContacts.get(i);
            System.out.println((i + 1) + ". " + c.getName() + " -> " + c.getPhoneNumber());
        }
    }
}