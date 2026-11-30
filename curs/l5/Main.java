package l5;

import l5.user.AdministratorUser;
import l5.user.LibrarianUser;
import l5.user.ReaderUser;
import l5.user.SupplierUser;

public class Main {
    public static void main(String[] args) {
        ReaderUser reader = new ReaderUser("yana");
        AdministratorUser admin = new AdministratorUser("genadii");
        SupplierUser suplier = new SupplierUser("gosha");
        LibrarianUser librarian = new LibrarianUser("Tamara Vasilievna");

        librarian.orderBook("Игра Престолов", suplier);
        reader.takeBook("Игра Престолов", admin);
        admin.overdueNotification(reader);
        reader.returnBook("Игра Престолов", admin);
    }
}
