import java.io.InputStream;
import java.io.IOException;

public class Checksum {
    public static int checkSumOfStream(InputStream inputStream) throws IOException {
        int checksum = 0;
        int b;

        while ((b = inputStream.read()) != -1) {
            checksum = Integer.rotateLeft(checksum, 1) ^ b;
        }

        return checksum;
    }
}