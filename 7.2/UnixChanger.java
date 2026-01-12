import java.io.IOException;

public class UnixChanger {
    public static void main(String[] args) throws IOException {
        int b;
        while ((b = System.in.read()) != -1) { // т.е пока там что-то есть
            
            if (b == 13) { // '\r'
                
                int next = System.in.read();
                if (next == 10) { // '\n'
                    
                    System.out.write(10);
                
                } else {
                    
                    System.out.write(13);
                    if (next != -1) {
                        
                        System.out.write(next);
                    }
                }
            } else {
                System.out.write(b);
            }
        }
        System.out.flush();
    }
}