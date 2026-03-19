package HKT;

import java.util.*;
import java.util.stream.Collectors;

class Book {
    private String bookId;
    private String bookName;
    private String author;
    private int year;
    private String description;
    private boolean isAvailable;

    public Book() {
    }

    public String getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void inputData(Scanner sc) {
        while (true) {
            System.out.print("Nhap ma cua sach (Bxxx): ");
            String id = sc.nextLine();
            if (id.matches("B\\d{3}")) {
                this.bookId = id;
                break;
            } else
                System.out.println("Ban da nhap sai dinh dang ma sach vd (B001)");
        }

        while (true) {
            System.out.print("Moi ban nhap ten sach: ");
            String name = sc.nextLine();
            if (name.length() >= 5) {
                this.bookName = name;
                break;
            } else
                System.out.println("Ten sach phai lon hon 5 ki tu");
        }

        while (true) {
            System.out.print("Moi ban nhap ten tac gia: ");
            String a = sc.nextLine();
            if (!a.isEmpty()) {
                this.author = a;
                break;
            } else
                System.out.println("Ten tac gia khong duoc trong");
        }

        while (true) {
            try {
                System.out.print("moi ban nhap nam xuat ban cua sach: ");
                int y = Integer.parseInt(sc.nextLine());
                if (y > 1900 && y <= 2026) {
                    this.year = y;
                    break;
                } else
                    System.out.println("nam xuat ban phai lon hon 1990 va nho hon 2026");
            } catch (Exception e) {
                System.out.println("Nam xuat ban la so");
            }
        }

        System.out.print("Moi ban nhap mo ta cua sach: ");
        this.description = sc.nextLine();

        System.out.print("Trang thai cua sach (true/false): ");
        this.isAvailable = Boolean.parseBoolean(sc.nextLine());
    }

    public static void printFORM() {
        System.out.println("---------------------------------------------------------------------");
        System.out.printf("%-6s %-20s %-15s %-6s %-20s %-10s\n",
                "ID", "Ten", "Tac gia", "Nam", "Mo ta", "Trang Thai");
        System.out.println("---------------------------------------------------------------------");
    }

    public void displayData() {
        System.out.printf("%-6s %-20s %-15s %-6d %-20s %-10s\n",
                bookId, bookName, author, year, description,
                isAvailable ? "Con" : "Da Muon");
    }
}

class LibraryBusiness {
    private static LibraryBusiness instance;
    private List<Book> list = new ArrayList<>();

    private LibraryBusiness() {
    }

    public static LibraryBusiness getInstance() {
        if (instance == null)
            instance = new LibraryBusiness();
        return instance;
    }

    public boolean isDuplicate(String id) {
        return list.stream().anyMatch(b -> b.getBookId().equals(id));
    }

    public void add(Book b) {
        if (isDuplicate(b.getBookId())) {
            System.out.println("Ma sach da ton tai");
            return;
        }
        list.add(b);
        System.out.println("Them sach thanh cong");
    }

    public void displayAll() {
        if (list.isEmpty()) {
            System.out.println("Khong co sach");
            return;
        }
        Book.printFORM();
        list.forEach(Book::displayData);
    }

    public Book findbookById(String id) {
        return list.stream()
                .filter(b -> b.getBookId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void update(Scanner sc) {
        System.out.print("Nhap Id sach ban muon cap nhat: ");
        String id = sc.nextLine();

        Book b = findbookById(id);
        if (b == null) {
            System.out.println("Khong tim thay sach");
            return;
        }

        System.out.print("Ten moi: ");
        String name = sc.nextLine();
        if (!name.isEmpty() && name.length() >= 5)
            b.setBookName(name);

        System.out.print("tac gia moi: ");
        String author = sc.nextLine();
        if (!author.isEmpty())
            b.setAuthor(author);

        System.out.print("Nam moi: ");
        String year = sc.nextLine();
        if (!year.isEmpty()) {
            int y = Integer.parseInt(year);
            if (y > 1900 && y <= 2026)
                b.setYear(y);
        }

        System.out.print("Mo ta: ");
        String des = sc.nextLine();
        if (!des.isEmpty())
            b.setDescription(des);

        System.out.print("Trang thai: ");
        String st = sc.nextLine();
        if (!st.isEmpty())
            b.setAvailable(Boolean.parseBoolean(st));

        System.out.println("cap nhat xong");
    }

    public void delete(String id) {
        Book b = findbookById(id);
        if (b == null) {
            System.out.println("Khong ton tai");
            return;
        }

        if (!b.isAvailable()) {
            System.out.println("dang bi muon khong xoa duoc");
            return;
        }

        list.remove(b);
        System.out.println("xoa thanh cong");
    }

    public void search(String key) {
        List<Book> rs = list.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(key.toLowerCase()))
                .collect(Collectors.toList());

        if (rs.isEmpty()) {
            System.out.println("Khong tim thay");
            return;
        }

        System.out.println("Tim thay: " + rs.size());
        rs.forEach(Book::displayData);
    }

    public void sort() {
        list.sort((a, b) -> b.getYear() - a.getYear());
        System.out.println("Da xap xep");
    }

    public void statistic() {
        long available = list.stream().filter(Book::isAvailable).count();
        long borrowed = list.size() - available;

        System.out.println("Con: " + available);
        System.out.println("dang muon: " + borrowed);
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryBusiness service = LibraryBusiness.getInstance();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Hien thi toan bo sach");
            System.out.println("2. Them sach moi");
            System.out.println("3. Cap nhat sach theo id");
            System.out.println("4. Xoa sach theo id");
            System.out.println("5. Tim sach theo ten tac gia");
            System.out.println("6. Thong ke tinh trang cua sach");
            System.out.println("7. xap xep sach thoe nam xuat ban");
            System.out.println("8. Thoat chuong trinh");

            int choice;
            try {
                System.out.print("Chon: ");
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("lua chon phai la so");
                continue;
            }

            switch (choice) {
                case 1:
                    service.displayAll();
                    break;
                case 2:
                    while (true) {
                        Book b = new Book();
                        b.inputData(sc);
                        service.add(b);

                        System.out.print("Ban co muon tiep tuc them sach (Y/N): ");
                        if (!sc.nextLine().equalsIgnoreCase("Y"))
                            break;
                    }
                    break;
                case 3:
                    service.update(sc);
                    break;
                case 4:
                    System.out.print("Nhap id cua sach muon xoas: ");
                    service.delete(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Nhap tac gia cua sach muon tim  ");
                    service.search(sc.nextLine());
                    break;
                case 6:
                    service.statistic();
                    break;
                case 7:
                    service.sort();
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.out.println("Moi ban nhap laij dinh dang");
            }
        }
    }
}