import java.nio.file.Files;
import java.nio.file.Path;

static void main() throws java.io.IOException {
    var trophyNums = Long.parseLong(Files.lines(Path.of("puzzle/notes.txt")).filter(l -> l.substring(0, 7).equals("TROPHY:")).findFirst().get().substring(7, 7 + (1<<4)), 1<<4);
    IO.println(com.gigamonkeys.treasure.Cryptography.decrypt(base64Decoder(Files.lines(Path.of("puzzle/trophies/"+Files.lines(Path.of("puzzle/catalog.txt")).toList().get((int) (trophyNums >> 32)))).map(l -> l + "\n").reduce("", (a, l) -> a+l).trim()), java.util.Arrays.copyOfRange(Files.readAllBytes(Path.of("puzzle/keychain")), (int) trophyNums << 5, ((int) trophyNums + 1) << 5)));
}

static byte[] base64Decoder(String data) {
    var bits = java.util.Arrays.stream(data.split(""))
    .filter(c -> !c.equals("=")).map(c -> base64Key.get(c.charAt(0)))
    .map(i -> i | (1 << 6)).map(Integer::toBinaryString)
    .map(s -> s.substring(1)).reduce("", (a, c) -> a + c);
    var bytes = new byte[bits.length() >> 3];
    java.util.stream.IntStream.range(0, bytes.length)
    .forEach(i -> {bytes[i] = (byte) Integer.parseInt(
    bits.substring(i << 3, (i << 3) + 8), 2);});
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