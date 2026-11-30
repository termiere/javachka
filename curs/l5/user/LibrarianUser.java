package l5.user;

import l5.role.Librarian;
import l5.role.Supplier;

public class LibrarianUser extends User implements Librarian {
    public LibrarianUser(String name) {
        super(name);
    }

    @Override
    public void orderBook(String title, Supplier supplier) {
        System.out.printf("Библиотекарь %s заказал книгу '%s' у поставщика %s%n", this.getName(), title, supplier.getName());
        supplier.bringBook(title, this);
    }
}
