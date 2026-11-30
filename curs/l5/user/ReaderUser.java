package l5.user;

import l5.role.Administrator;
import l5.role.Reader;

public class ReaderUser extends User implements Reader {
    public ReaderUser(String name) {
        super(name);
    }

    @Override
    public void takeBook(String title, Administrator admin) {
        System.out.printf("Пользователь %s взял книгу '%s' у администратора %s%n", this.getName(), title, admin.getName());
        admin.giveBook(title, this);
    }

    @Override
    public void returnBook(String title, Administrator admin) {
        System.out.printf("Пользователь %s вернул книгу '%s' администратору %s%n", this.getName(), title, admin.getName());
    }
}
