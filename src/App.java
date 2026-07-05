import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> numberPlaces = new ArrayList<String>();
        String numberPlaceRegex = "^\\d{2}[A-Z]-\\d{3}\\.\\d{2}$";
        do {

            System.out.println("*********************** QUẢN LÝ BIỂN SỐ XE ***********************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int select = Integer.parseInt(scanner.nextLine());
            switch (select) {
                case 1:
                    System.out.print("Mời nhập biển số xe: ");
                    String numberPlace = scanner.nextLine();
                    numberPlaces.add(numberPlace);
                    break;
                case 2:
                    String str = numberPlaces.toString();
                    System.out.println(str);
                    str = str.replaceAll("(\\[|\\])", "");
                    System.out.println(str);
                    break;
                case 3:
                    System.out.print("Mời nhập biển số xe cần tìm: ");
                    String numberPlaceFind = scanner.nextLine();
                    for (int i = 0; i < numberPlaces.size(); i++) {
                        if (numberPlaces.get(i).equals(numberPlaceFind)) {
                            System.out.print("\nBiển số xe cần tìm nằm ở vị trí: " + i);
                        }
                    }

                    break;
                case 4:

                    break;
                case 6:
                    System.out.println("thoát chương trình.");
                    System.exit(0);
                    break;
                default:
                    break;
            }
        } while (true);
    }
}
