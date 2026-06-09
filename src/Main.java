import java.util.Scanner;

public class Main {
    static Asset[] assets = new Asset[100];
    static int index = 0;

    //menu
    public static void menu() {
        System.out.println("===== TECH ASSET =====");
        System.out.println("1. Nhập tài sản");
        System.out.println("2. Xuất báo cáo");
        System.out.println("3. Tìm kiếm");
        System.out.println("4. Sửa giá mua");
        System.out.println("0. Thoát");
    }

    //Nhập tài sản: Nhập thông tin cho Máy tính/Thiết bị mạng.
    public static void addAsset(Scanner sc) {
        System.out.println("1. Máy tính");
        System.out.println("2. Thiết bị mạng");

        int choice = Integer.parseInt(sc.nextLine());

        System.out.println("Nhập mã tài sản: ");
        String assetCode = sc.nextLine();

        System.out.println("Nhập tên tài sản: ");
        String name = sc.nextLine();

        System.out.println("Nhập giá mua: ");
        double purchasePrice = Double.parseDouble(sc.nextLine());

        switch (choice) {
            case 1:
                System.out.println("Nhập RAM: ");
                int ram = Integer.parseInt(sc.nextLine());

                System.out.println("Nhập CPU: ");
                String cpu = sc.nextLine();

                assets[index++] = new Computer(assetCode, name, purchasePrice, ram, cpu);
                break;

            case 2:
                System.out.println("Nhập số cổng: ");
                int ports = Integer.parseInt(sc.nextLine());

                assets[index++] = new NetworkDevice(assetCode, name, purchasePrice, ports);
                break;

            default:
                System.out.println("Loại tài sản không hợp lệ.");
        }
    }

    //Xuất báo cáo: Liệt kê tất cả tài sản và giá trị sau khấu hao.
    public static void print() {
        for (int i = 0; i < index; i++) {
            assets[i].showInfo();
            System.out.println("----------------");
        }
    }

    //Tìm kiếm (Overloading): Tìm theo assetCode (String)
    // hoặc tìm theo purchasePrice (double - tìm những máy có giá lớn hơn mức này).
   public static Asset search (String assetCode) {
       for (int i = 0; i < index; i++) {
           if(assets[i].assetCode.equalsIgnoreCase(assetCode)){
               return assets[i];
           }
       }
       return null;
   }

   public static void search(double purchasePrice) {
        boolean found = false;
       for (int i = 0; i < index; i++) {
           if(assets[i].purchasePrice > purchasePrice) {
               assets[i].showInfo();
               found = true;
           }
       }
       if(!found) {
           System.out.println("Không tìm thấy tài sản nào");
       }
   }

    public static void menuSearch(Scanner sc) {
        System.out.println("1. Tìm theo mã");
        System.out.println("2. Tìm theo giá mua");
        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1:
                System.out.println("Nhập mã tài sản: ");
                String code = sc.nextLine();

                Asset asset = search(code);

                if (asset == null) {
                    System.out.println("Không tìm thấy");
                } else {
                    asset.showInfo();
                }
                break;
            case 2:
                System.out.print("Nhập mức giá: ");
                double price = Double.parseDouble(sc.nextLine());

                search(price);
                break;

            default:
                System.out.println("Lựa chọn không hợp lệ");
        }
    }

    //Sửa giá mua: Tìm mã và cập nhật lại giá gốc.
    public static void updatePrice(Scanner sc) {
        System.out.println("Nhập mã tài sản cần sửa giá: ");
        String code = sc.nextLine();

        Asset asset = search(code);
        if (asset == null) {
            System.out.println("Không thấy mã tài sản ");
            return;
        }
        System.out.println("Nhập giá mua mới: ");
        double newPrice = Double.parseDouble(sc.nextLine());

        asset.purchasePrice = newPrice;
        System.out.println("Cập nhật giá thành công");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            menu();
            System.out.print("Chọn chức năng: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addAsset(sc);
                    break;
                case 2:
                    print();
                    break;
                case 3:
                    menuSearch(sc);
                    break;
                case 4:
                    updatePrice(sc);
                    break;
                case 0:
                    System.exit(0);
                    break;
                default:
                    System.out.println("lựa chọn không hợp lệ");
            }
        }while (true);
    }
}
