package Usecaseclass;
import java.util.Scanner;
public class ProdCatmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        ProductCatalog productCatalog = new ProductCatalog();

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Product Price: ");
            double price = sc.nextDouble();

            productCatalog.addProduct(id, price);
        }

        System.out.println("Product Catalog:");
        System.out.println(productCatalog.getProductDetails());

        sc.close();
	}

}
