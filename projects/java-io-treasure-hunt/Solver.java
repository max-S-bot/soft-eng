import static com.gigamonkeys.treasure.Cryptography.decrypt;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solver {
    public static void main(String[] args) {
        var trophyNums = step2(step1());
        var trophyBytes = step4(step3(trophyNums[0]));
        var key = step5(trophyNums[1]);
        IO.println(decrypt(trophyBytes, key));
    }

    static long step1() {
        String notes = fileAsStr("puzzle/notes.txt");
        int ind = notes.indexOf("TROPHY:") + 7;
        int endInd = notes.indexOf("\n", ind);
        String hexString = notes.substring(ind, endInd);
        return Long.parseLong(hexString, 16);
    } 

    static int[] step2(long trophyNums) {
        return new int[] {
            (int) (trophyNums >> 32),
            (int) trophyNums
        };
    }

    static String step3(int catNum) {
        String catalog = fileAsStr("puzzle/catalog.txt");
        int ind = 0;
        for (int i=0; i<catNum; i++) {
            ind = catalog.indexOf("\n", ind+1);
        }
        int endInd = catalog.indexOf("\n", ind+1);
        return catalog.substring(ind+1, endInd);
    }

    static byte[] step4(String trophyName) {
        return java.util.Base64.getDecoder()
        .decode(fileAsStr("puzzle/trophies/"+trophyName));
    }

    static byte[] step5(int keyNum) {
        try {
            return java.util.Arrays.copyOfRange(
            Files.readAllBytes(Path.of("puzzle/keychain")),
            keyNum << 5, (keyNum << 5) + 32);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static String fileAsStr(String path) {
        var s = new StringBuilder();
        try {
            Reader r = Files.newBufferedReader(Path.of(path));
            int next;
            while((next = r.read()) != -1) {
                s.append((char) next);
            }
            r.close();
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
        return s.toString();
    }
}