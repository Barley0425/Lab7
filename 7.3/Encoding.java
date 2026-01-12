import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public class Encoding {
    
    public static String readAsString(InputStream inputStream, Charset charset) throws IOException {
        return new String(inputStream.readAllBytes(), charset);
    }

    public static void main(String[] args) {
        byte[] data = {48, 49, 50, 51}; //"0, 1, 2, 3" для ASCII
        InputStream inputStream = new ByteArrayInputStream(data);

        try {
            String result = readAsString(inputStream, Charset.forName("ASCII"));
            System.out.println(result);
        } catch (IOException e) {
            System.err.println("ERROR! " + e.getMessage());
        }
    }
}