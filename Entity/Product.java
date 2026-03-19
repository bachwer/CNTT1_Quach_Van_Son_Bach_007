package Entity;

import java.util.List;
import java.util.Scanner;

public class Product {
    String productId;
    String productName;
    double price;
    int quantity;
    String category;

    public Product(String productId, String productName, double price, int quantity, String category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }

    public Product() {
    }

    //Getter
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    //--------------------
    //Setter

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(double price) {
        if(price > 0){
            this.price = price;
        }else{
            System.out.println("Giá Nhập Phải Lơn Hơn  0 !!");
        }

    }

    public void setQuantity(int quantity) {
        if(quantity >= 0){
            this.quantity = quantity;
        }else{
            System.out.println("Số Lượng không đc âm");
        }

    }

    public void setCategory(String category) {
        this.category = category;
    }






     public boolean inputData(Scanner input,  List<Product> products){
        try{


            while(true){
                System.out.print("Nhập ID VD(Pxxx): ");
                String id = input.nextLine();

                if(id.matches("P\\d{3}")){

                    boolean isExits = products.stream().anyMatch(p -> p.getProductId().equalsIgnoreCase(id));

                    if(!isExits){
                        this.productId = id;
                        break;
                    }else{
                        System.out.println("ID đã tồn tại !!");
                    }


                }else{
                    System.out.println("ID Không Hợp lệ");
                }
            }
            while(true){
                System.out.print("Nhập Tên SP (Không đc để trống) : ");
                String name = input.nextLine();
                if(!name.isEmpty()){
                    this.productName = name;
                    break;
                }else{
                    System.out.println("Tên Không được Để Trống !");
                }
            }

            while(true){
                System.out.print("Nhập Số tiền: ");
                double price = Double.parseDouble(input.nextLine());
                if(price > 0){
                    this.price = price;
                    break;
                }else{
                    System.out.println("Số tiền không được để âm !");
                }
            }

            while(true){
                System.out.print("Nhập Số Lượng SP: ");
                int quan = Integer.parseInt(input.nextLine());
                if(quan >= 0){
                    this.quantity = quan;
                    break;
                }else{
                    System.out.println("Số Lượng Không Đc âm !");
                }

            }
            while(true){
                System.out.print("Nhập loại Hàng: ");
                String cate = input.nextLine();

                if(!cate.isEmpty()){
                   this.category = cate;
                   break;
                }else{
                    System.out.println("Category ko đc để trống !");
                }

            }
            return true;

        }catch(Exception e){
            System.out.println("Lỗi Nhập Sản phẩm !");
            return false;
        }
     }



    public void displayData(){
        System.out.println("|ID: " +productId + " |Name: " +productName + "|Price: " +  price +"|Quantity: " + quantity + "|Category: " + category);
    }
}
