package UDP._UDP.SS;
import java.io.*;
import java.net.*;

public class SS_TongHaiSoNhiPhan {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2208;

        // a. Gửi mã sinh viên và mã đề
        String code = ";B22DCCN567;r1eWiwpA";
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui);

        // b. Nhận dữ liệu từ server
        byte[] buffer = new byte[1024];
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);

        String st = new String(dpNhan.getData(), 0, dpNhan.getLength()).trim();
        System.out.println("Nhận được: " + st);

        // c. Tách dữ liệu theo định dạng "requestId;b1,b2"
        String[] parts = st.split(";");
        String rqID = parts[0];
        String[] nums = parts[1].split(",");
        long b1 = Long.parseLong(nums[0], 2);
        long b2 = Long.parseLong(nums[1], 2);

        long tong = b1 + b2;
        System.out.println("Tổng = " + tong);

        // d. Gửi kết quả lên server theo định dạng "requestId;sum"
        String ans = rqID + ";" + tong;
        DatagramPacket dpGui1 = new DatagramPacket(ans.getBytes(), ans.length(), sA, sP);
        socket.send(dpGui1);

        System.out.println("Đã gửi: " + ans);

        // e. Đóng socket
        socket.close();
    }
}
