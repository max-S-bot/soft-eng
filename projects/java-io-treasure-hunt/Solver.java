import java.nio.file.Files;
import java.nio.file.Path;

static void main() throws java.io.IOException {
    var trophyNums = Long.parseLong(Files.lines(Path.of("puzzle/notes.txt")).filter(l -> l.substring(0, 7).equals("TROPHY:")).findFirst().get().substring(7, 7 + (1<<4)), 1<<4);
    IO.println(com.gigamonkeys.treasure.Cryptography.decrypt(base64Decoder(Files.lines(Path.of("puzzle/trophies/"+Files.lines(Path.of("puzzle/catalog.txt")).toList().get((int) (trophyNums >> 32)))).map(l -> l + "\n").reduce("", (a, l) -> a+l).trim()), java.util.Arrays.copyOfRange(Files.readAllBytes(Path.of("puzzle/keychain")), (int) trophyNums << 5, ((int) trophyNums + 1) << 5)));
}

static byte[] base64Decoder(String data) {
    var bits = new StringBuilder();
    for (char c : data.toCharArray()) {
        if (c == '=') bits.delete(bits.length()-2, bits.length());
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