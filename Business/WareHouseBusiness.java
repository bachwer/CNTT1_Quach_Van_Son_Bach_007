package Business;

import Entity.Product;
import Pattern.sortByPrice;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class WareHouseBusiness {
    static List<Product> products = new ArrayList<>();
    static Scanner input =  new Scanner(System.in);


    private static WareHouseBusiness instance;


    public static WareHouseBusiness getInstance(){
        if(instance == null){
            instance = new WareHouseBusiness();
        }

        return instance;
    }



    public static void showAll(){
        if(products.isEmpty()){
            System.out.println("Không có sản phẩn !!");
            return;
        }
        System.out.println("------------ALL Products-------------");
        for(Product p: products){
            p.displayData();
        }
        System.out.println("---------------END---------------");
    }

    public static void addProduct(){
        Product newProduct = new Product();

        try{
          if(  newProduct.inputData(input, products)){
              products.add(newProduct);
          }

        }catch(Exception e){
            System.out.println("Lỗi Add Sản Phẩm !");
        }
    }


    public static void updateProduct(){
        if(products.isEmpty()){
            System.out.println("Không có sản phẩn !!");
            return;
        }

        System.out.print("Nhập Id (update): ");
        String id = input.nextLine();
        Optional<Product> opt = products.stream().filter(p -> p.getProductId().equals(id)).findFirst();

        if(opt.isEmpty()){
            System.out.println("Không tìm thấy ID product !");
            return;
        }
        Product p = opt.get();


        try{
            while(true){
                System.out.print("Nhập Tên (update): ");
                String name = input.nextLine();
                if(!name.isEmpty()){
                    p.setProductName(name);
                    break;
                }else{
                    System.out.println("Tên Không được để trống !");
                }

            }

            while(true){
                System.out.print("Nhập Giá (update): ");
                double price = Double.parseDouble(input.nextLine());
                if(price > 0){
                    p.setPrice(price);
                    break;
                }else{
                    System.out.println("tiền phải lơn hơn 0 !");
                }

            }
            while(true){

                System.out.print("Nhập Số lượng (update): ");
                int quantity = Integer.parseInt(input.nextLine());
                if(quantity >= 0){
                    p.setQuantity(quantity);
                    break;
                }else{
                    System.out.print("Số lượng không được âm !");
                }

            }
            while(true){
                System.out.print("Nhập Category (update): ");
                String category = input.nextLine();
                if(!category.isEmpty()){
                    p.setCategory(category);
                    break;
                }else{
                    System.out.print("Tên Không được để trống !");
                }

            }

            System.out.println("Update Thành Công !");
        }catch(Exception e){
            System.out.println("Lỗi Update !");
        }
    }


    public static void deleteProduct(){
        if(products.isEmpty()){
            System.out.println("Không có sản phẩn !!");
            return;
        }

        System.out.print("Nhập Id (Delete): ");
        String id = input.nextLine();

        Optional<Product> opt = products.stream().filter(p -> p.getProductId().equals(id)).findFirst();

        if(opt.isEmpty()){
            System.out.println("Không tìm thấy ID product !");
            return;
        }
        Product p = opt.get();
        try{
            products.remove(p);
            System.out.println("Đã xoá Thành công Id: " + id);
        }catch(Exception e){
            System.out.println("Lỗi Xoá !!");
        }
    }


    public static void searchProduct(){


        List<Product> search = products.stream().filter(p -> p.getProductName().toLowerCase().contains("case insensitive")).toList();

        if(search.isEmpty()){
            System.out.println("Không có sản phẩn !!");
            return;
        }
        int qua = search.size();
        System.out.printf("----- có (%d) Sản phẩm chứa từ khoá Case Insensitive----\n", qua);

        for(Product p: search){
            p.displayData();
        }

        System.out.println("-------------End-----------");
    }

    public static void sortByPriceOfProduct(){
        if(products.isEmpty()){
            System.out.println("Không có sản phẩn !!");
            return;
        }

        try{
            sortByPrice productSorted = new sortByPrice();

            productSorted.sort(products);

            System.out.println("------------ALL Products Sorted-------------");
            for(Product p: products){
                p.displayData();
            }
            System.out.println("---------------END---------------");



        }catch(Exception e){
            System.out.println("Lỗi sort");
        }
    }

    public static void filterQuantity(){
        if(products.isEmpty()){
            System.out.println("Không có sản phẩn !!");
            return;
        }

        List<Product> search = products.stream().filter(p -> p.getQuantity() < 5 ).toList();
        if(search.isEmpty()){
            System.out.println("Tất cả hàng đã đủ > 5 sp");
            return;
        }

        int qua = search.size();
        System.out.printf("----- có (%d) Sản phẩm Cần phải nhập thêm hàng----\n", qua);

        for(Product p: search){
            p.displayData();
        }
        System.out.println("---------------END---------------");
    }










}
