import Business.WareHouseBusiness;

import java.util.Scanner;


public class Main {
    static Scanner input =  new Scanner(System.in);

    public static void main(String[] args) {

        String choice  = "";


        do{
            menu();
            choice = input.nextLine();


            switch(choice){

                case "1" -> WareHouseBusiness.showAll();
                case "2" -> {
                    String answer = "y";
                    while(true){

                        if(answer.equalsIgnoreCase("y")){
                            WareHouseBusiness.addProduct();
                        }

                        System.out.println("Bạn có muốn nhập hàng tiếp k (Y/N) ");
                        answer = input.nextLine();


                        if(answer.equalsIgnoreCase("N")){
                            break;
                        }else if(!answer.equalsIgnoreCase("y")){
                            System.out.println("Invalid ");
                        }
                    }

                }
                case "3" -> WareHouseBusiness.updateProduct();
                case "4" -> WareHouseBusiness.deleteProduct();
                case "5" -> WareHouseBusiness.searchProduct();
                case "6" -> WareHouseBusiness.filterQuantity();
                case "7" -> WareHouseBusiness.sortByPriceOfProduct();
                case "8" -> {
                    System.out.println("Thoát..");
                }

                default -> {
                    System.out.println("Invalid choice !!");
                }


            }

        }while(!choice.equals("8"));



    }

    public static void menu(){
        System.out.println("****************** Quản Lý Kho Hàng ********************");
        System.out.println("1. Hiện thị danh sách sản phẩm");
        System.out.println("2. Thêm mới Sản phẩn có chức năng (tiếp tục thêm)");
        System.out.println("3. Cập Nhập thông in sản phẩm theo mã");
        System.out.println("4. Xoá sản phẩm theo mã");
        System.out.println("5. Tìm Kiếm sản phẩm theo tên (Chứa từ khoá Case insensitive theo đề)");
        System.out.println("6. Cảnh báo sản phẩn hết hàng: ");
        System.out.println("7. Sắp xếp sản phẩn theo Giá tăng Dần ");
        System.out.println("8. Thoát");
        System.out.print("Nhập lựa chọn: ");
    }
}