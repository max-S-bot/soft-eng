import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solver {
    public static void main(String[] args) {
        var trophyNums = step2(step1());
        var trophyBytes = step4(step3(trophyNums[0]));
        var key = step5(trophyNums[1]);
        var trophy = com.gigamonkeys.treasure
        .Cryptography.decrypt(trophyBytes, key);
        IO.println(trophy);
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
        return base64Decoder(fileAsStr("puzzle/trophies/"+trophyName));
    }

    static byte[] step5(int keyNum) {
        try {
            return java.util.Arrays.copyOfRange(
            Files.readAllBytes(Path.of("puzzle/keychain")),
            keyNum << 5, (keyNum + 1) << 5);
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

    static byte[] base64Decoder(String data) {
        var bits = new StringBuilder();
        for (char c : data.toCharArray()) {
            if (c == '=') bits.append("00");
            else {
                int toFormat = base64Key.get(c) | (1 << 6);
                bits.append(Integer.toBinaryString(toFormat).substring(1));
            }
        }
        var bytes = new byte[bits.length() / 8];
        for (int i=0; i<bytes.length; i++) {
            String aByte = bits.substring(i*8, i*8 + 8);
            bytes[i] = (byte) Integer.parseInt(aByte, 2);
        }
        return bytes;
    }

    static final java.util.Map<Character, Integer> 
    base64Key = new java.util.HashMap<>() {{
        for (int i=0; i<26; i++) {
            put((char) ('A'+i), i);
            put((char) ('a'+i), 26 + i);
            if(i<10) put((char) ('0'+i), 52 + i);
        }
        put('+', 62); put('/', 63);
    }};
}