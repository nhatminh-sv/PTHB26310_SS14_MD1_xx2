import java.util.*;

public class ss14 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Giỏ hàng mua sắm");
            System.out.println("2. Hệ thống ngân hàng");
            System.out.println("3. Kiểm tra số điện thoại");
            System.out.println("4. Rút tiền");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        shoppingCart();
                        break;
                    case 2:
                        bankingSystem();
                        break;
                    case 3:
                        phoneValidation();
                        break;
                    case 4:
                        withdrawMoney();
                        break;
                    case 0:
                        System.exit(0);
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }

            } catch (Exception e) {
                System.out.println("Vui lòng nhập số!");
            }
        }
    }

    // ===================== BÀI 1 =====================

    static class Product {
        String name;
        double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        @Override
        public String toString() {
            return name + " - " + price + " VND";
        }
    }

    static void shoppingCart() {
        List<Product> cart = new ArrayList<>();

        while (true) {
            System.out.println("\n--- GIỎ HÀNG ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Xem giỏ hàng");
            System.out.println("4. Tính tổng tiền");
            System.out.println("0. Quay lại");

            try {
                int ch = Integer.parseInt(sc.nextLine());

                switch (ch) {
                    case 1:
                        System.out.print("Tên sản phẩm: ");
                        String name = sc.nextLine();

                        System.out.print("Giá: ");
                        double price = Double.parseDouble(sc.nextLine());

                        cart.add(new Product(name, price));
                        System.out.println("Đã thêm!");
                        break;

                    case 2:
                        System.out.print("Tên sản phẩm cần xóa: ");
                        String del = sc.nextLine();

                        boolean found = false;

                        Iterator<Product> it = cart.iterator();

                        while (it.hasNext()) {
                            Product p = it.next();

                            if (p.name.equalsIgnoreCase(del)) {
                                it.remove();
                                found = true;
                                break;
                            }
                        }

                        if (found)
                            System.out.println("Đã xóa!");
                        else
                            System.out.println("Không tìm thấy!");
                        break;

                    case 3:
                        if (cart.isEmpty()) {
                            System.out.println("Giỏ hàng trống!");
                        } else {
                            for (Product p : cart) {
                                System.out.println(p);
                            }
                        }
                        break;

                    case 4:
                        double total = 0;

                        for (Product p : cart) {
                            total += p.price;
                        }

                        System.out.println("Tổng tiền: " + total + " VND");
                        break;

                    case 0:
                        return;

                    default:
                        System.out.println("Không hợp lệ!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lỗi nhập dữ liệu!");
            }
        }
    }

    // ===================== BÀI 2 =====================

    static class Account {
        String id;
        double balance;

        public Account(String id, double balance) {
            this.id = id;
            this.balance = balance;
        }
    }

    static void bankingSystem() {

        List<Account> accounts = new ArrayList<>();

        accounts.add(new Account("A01", 1000000));
        accounts.add(new Account("A02", 500000));

        while (true) {

            System.out.println("\n--- NGÂN HÀNG ---");
            System.out.println("1. Xem tài khoản");
            System.out.println("2. Gửi tiền");
            System.out.println("3. Rút tiền");
            System.out.println("4. Chuyển tiền");
            System.out.println("0. Quay lại");

            try {

                int ch = Integer.parseInt(sc.nextLine());

                switch (ch) {

                    case 1:
                        for (Account a : accounts) {
                            System.out.println(a.id + " : " + a.balance);
                        }
                        break;

                    case 2:
                        System.out.print("Mã tài khoản: ");
                        String id = sc.nextLine();

                        Account acc = findAccount(accounts, id);

                        if (acc == null) {
                            System.out.println("Không tồn tại!");
                            break;
                        }

                        System.out.print("Số tiền gửi: ");
                        double money = Double.parseDouble(sc.nextLine());

                        acc.balance += money;

                        System.out.println("Gửi thành công!");
                        break;

                    case 3:
                        System.out.print("Mã tài khoản: ");
                        id = sc.nextLine();

                        acc = findAccount(accounts, id);

                        if (acc == null) {
                            System.out.println("Không tồn tại!");
                            break;
                        }

                        System.out.print("Số tiền rút: ");
                        money = Double.parseDouble(sc.nextLine());

                        if (money > acc.balance)
                            throw new Exception("Không đủ tiền!");

                        acc.balance -= money;

                        System.out.println("Rút thành công!");
                        break;

                    case 4:
                        System.out.print("Từ tài khoản: ");
                        String from = sc.nextLine();

                        System.out.print("Đến tài khoản: ");
                        String to = sc.nextLine();

                        Account a1 = findAccount(accounts, from);
                        Account a2 = findAccount(accounts, to);

                        if (a1 == null || a2 == null) {
                            System.out.println("Sai tài khoản!");
                            break;
                        }

                        System.out.print("Số tiền: ");
                        money = Double.parseDouble(sc.nextLine());

                        if (money > a1.balance)
                            throw new Exception("Không đủ tiền!");

                        a1.balance -= money;
                        a2.balance += money;

                        System.out.println("Chuyển thành công!");
                        break;

                    case 0:
                        return;
                }

            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    static Account findAccount(List<Account> list, String id) {
        for (Account a : list) {
            if (a.id.equalsIgnoreCase(id))
                return a;
        }
        return null;
    }

    // ===================== BÀI 3 =====================

    static class InvalidPhoneException extends Exception {
        public InvalidPhoneException(String msg) {
            super(msg);
        }
    }

    static void phoneValidation() {

        System.out.print("Nhập các số điện thoại (cách nhau bởi dấu phẩy): ");
        String input = sc.nextLine();

        String[] phones = input.split(",");

        for (String phone : phones) {

            phone = phone.trim();

            try {

                validatePhone(phone);

                System.out.println(phone + " -> Hợp lệ");

            } catch (InvalidPhoneException e) {

                System.out.println(phone + " -> " + e.getMessage());

            }
        }
    }

    static void validatePhone(String phone)
            throws InvalidPhoneException {

        if (phone.length() != 10)
            throw new InvalidPhoneException("Không đủ 10 chữ số");

        if (!phone.matches("\\d+"))
            throw new InvalidPhoneException("Chứa ký tự không hợp lệ");
    }

    // ===================== BÀI 4 =====================

    static void withdrawMoney() {

        double balance = 1000000;
        double minBalance = 50000;

        try {

            System.out.println("Số dư hiện tại: " + balance);

            System.out.print("Nhập số tiền muốn rút: ");

            double withdraw = Double.parseDouble(sc.nextLine());

            if (withdraw > balance) {
                System.out.println("Lỗi: Số tiền rút vượt quá số dư!");
                return;
            }

            if ((balance - withdraw) < minBalance) {
                System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
                return;
            }

            balance -= withdraw;

            System.out.println("Rút thành công!");
            System.out.println("Đã rút: " + withdraw);
            System.out.println("Số dư còn lại: " + balance);

        } catch (NumberFormatException e) {

            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");

        }
    }
}