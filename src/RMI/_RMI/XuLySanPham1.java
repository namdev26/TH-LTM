package RMI._RMI;

import java.rmi.registry.*;
import RMI.ObjectService;
import RMI.Product;
public class XuLySanPham1 {
    public static void main(String[] args) throws Exception {

        Registry rg = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ObjectService sv = (ObjectService) rg.lookup("RMIObjectService");
        Product product = (Product) sv.requestObject("B22DCCN555", "MLZ7peC5");
        System.out.println(product);

        product.setCode(product.getCode().toUpperCase());
        product.setExportPrice(product.getImportPrice() * 1.2f);
        System.out.println("Normalized product: " + product);

        sv.submitObject("B22DCCN555", "MLZ7peC5", product);
    }
}
