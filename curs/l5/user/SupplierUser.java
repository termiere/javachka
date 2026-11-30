package l5.user;



import l5.role.Administrator;
import l5.role.Librarian;
import l5.role.Supplier;
import l5.role.Reader;

public class SupplierUser extends User implements Supplier, Reader {
    public SupplierUser(String name) {
        super(name);
    }

    @Override
    public void takeBook(String title, Administrator admin) {
        System.out.printf("Пользователь %s взял книгу '%s' у администратора %s", this.getName(), title, admin.getName());
        admin.giveBook(title, this);
    }

    @Override
    public void returnBook(String title, Administrator admin) {
        System.out.printf("Пользователь %s вернул книгу '%s' у администратора %s%n", this.getName(), title, admin.getName());
    }

    @Override
    public void bringBook(String title, Librarian librarian) {
        System.out.printf("Поставщик %s принес книгу '%s' библиотекарю %s%n", this.getName(), title, librarian.getName());
    }
    
}
