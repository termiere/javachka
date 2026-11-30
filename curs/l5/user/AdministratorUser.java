package l5.user;

import l5.role.Administrator;
import l5.role.Reader;

public class AdministratorUser extends User implements Administrator {
    public AdministratorUser(String name) { super(name); }

    @Override
    public void giveBook(String title, Reader reader) {
        System.out.printf("Администратор %s отдал книгу '%s' читателю %s%n", this.getName(), title, reader.getName());
    }

    @Override
    public void overdueNotification(Reader reader) {
       System.out.printf("Администратор %s напоминает %s вернуть книгу%n", this.getName(), reader.getName());
    }
}
