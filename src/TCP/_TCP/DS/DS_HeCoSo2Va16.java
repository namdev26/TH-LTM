package TCP._TCP.DS;
import java.io.*;
import java.net.*;

public class DS_HeCoSo2Va16 {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        String code = "B22DCCN008;UsLuWWET ";
        out.writeUTF(code);
        out.flush();
        int n = in.readInt(); System.out.println(n);
        String bin = Integer.toBinaryString(n), hex = Integer.toHexString(n).toUpperCase();
        out.writeUTF(bin + ";" + hex); out.flush();
        in.close();out.close();socket.close();
    }
}