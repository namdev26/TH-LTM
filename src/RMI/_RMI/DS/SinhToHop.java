package RMI._RMI.DS;
import RMI.DataService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.*;

public class SinhToHop {
    public static void main(String[] args) throws Exception {
        Registry rg = LocateRegistry.getRegistry("203.162.10.109", 1099);
        DataService sv = (DataService) rg.lookup("RMIDataService");

        String s = (String) sv.requestData("B22DCCN555", "iR7tgV9T");
        // Ví dụ s = "1, 2, 3" hoặc "3, 2, 1"
        System.out.println("Dữ liệu nhận: " + s);

        // Chuyển chuỗi thành mảng số
        s = s.replace(",", " ");
        String[] parts = s.trim().split("\\s+");
        int[] a = new int[parts.length];
        for (int i = 0; i < parts.length; i++)
            a[i] = Integer.parseInt(parts[i]);

        // Sinh tổ hợp kế tiếp (next permutation)
        if (!nextPermutation(a)) {
            Arrays.sort(a); // nếu là lớn nhất thì trở lại nhỏ nhất
        }

        // In và gửi kết quả
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < a.length; i++) {
            res.append(a[i]);
            if (i < a.length - 1) res.append(",");
        }

        System.out.println("Tổ hợp kế tiếp: " + res);
        sv.submitData("B22DCCN555", "iR7tgV9T", res.toString());
    }

        private static boolean nextPermutation(int[] a) {
        int i = a.length - 2;
        while (i >= 0 && a[i] >= a[i + 1]) i--;
        if (i < 0) return false;

        int j = a.length - 1;
        while (a[j] <= a[i]) j--;

        swap(a, i, j);
        reverse(a, i + 1, a.length - 1);
        return true;
    }


    private static void swap(int[] a, int i, int j) {
        int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
    }

    private static void reverse(int[] a, int l, int r) {
        while (l < r) swap(a, l++, r--);
    }
}
