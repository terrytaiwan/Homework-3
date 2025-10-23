import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Sample10 {
    public static void main(String[] args) throws IOException {
        System.out.println("111650037請輸入一個整數：");
        BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in));
        String str1 = br1.readLine();
        int num = Integer.parseInt(str1);
        System.out.println("111650037您輸入的整數是：" + num);

        System.out.println("111650037請輸入字串：");
        BufferedReader br2 = new BufferedReader(new InputStreamReader(System.in));
        String str2 = br2.readLine();
        System.out.println("111650037剛剛輸入的字串是：" + str2);
    }
}