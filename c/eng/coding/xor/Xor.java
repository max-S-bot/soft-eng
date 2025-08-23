import java.nio.charset.StandardCharsets;


import java.util.Arrays;

public class Xor {

  // This is the cipher text, encoded as a hex string. If you translate
  // every two characters of this string into a byte you will have an
  // array of bytes which can be decoded by xor'ing the bytes with bits
  // from the key, taking first the 8 least significant bits of the key
  // for the 0th byte, the the next 8, and so on, looping back around to
  // the least significant bits every four bytes.
  private static final String CIPHERTEXT =
    "452dbb017333a6456328a64f6064a6522722ba4f26";

  // You shouldn't change the code in main but you do need to implement
  // the decode method and an appropriate constructor to make it work.
  // And you'll probably want to implement some helper methods along the
  // way.
  //
  // To convert a String containing a hex digit into a numeric value
  // you'll want to look up the Integer.parseInt method.
  //
  // Also I should have talked to you about the byte data type and how
  // to use the cast operator to cast an int to a byte.
  //
  // To make a String from an array of bytes (byte[]) you can use the
  // String constructor String(byte[] bytes, String enc) like:
  //
  //   new String(bytes, StandardCharsets.UTF_8);
  //
  // The value 567231495 passed to the constructor is the secret key.
  // It's just a random int, i.e. 32 random bits. I produced the value
  // of CIPHERTEXT by first converting a String message to bytes via the
  // String method:
  //
  //   s.getBytes(StandardCharsets.UTF_8)
  //
  // and then encoding those bytes via the same process as I described
  // above for decoding. (This is a symmetric cipher meaning encryption
  // and decryption are the same process.)



  private final byte[] intBytes = new byte[4];

  public Xor(int k) {
    for (int i=0; i<4; i++) {
      intBytes[i] = (byte) (k/Math.pow(256,i));
    }
  }

  public String decode(String text) {
    final int n = text.length()/2;
    final byte[] bytes = new byte[n];    
    for (int i=0; i<n; i++) {
      final byte b = (byte) Integer.parseInt(text.substring(2*i,2*i+2),16);
      bytes[i] = (byte) (b^intBytes[i%4]);
    }


    for (byte b:bytes){
      //System.out.print(Integer.toBinaryString(b).substring(24)+" ");
    }
    System.out.println(Arrays.toString(bytes));
    return encodeUTF8(bytes);
    //return new String(bytes, StandardCharsets.UTF_8);
  }


  public String encode(String text) {
    //final byte[] bytes = decodeUTF8(text);
    System.out.println(Arrays.toString(decodeUTF8(text)));
    final byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
    final int n = bytes.length;
    String s = "";
    for (int i=0; i<n; i++) {
      s+= String.format("%02x",(byte) (bytes[i]^intBytes[i%4]));
    }
    return s;
  }

  private static String encodeUTF8(byte[] bytes) {
    final int n = bytes.length;
    int i = 0;
    String s = "";
    char[] chars;
    int inty;

    while (i<n) {
      if (bytes[i]>>7==0) {
        inty = bytes[i]%128;
        i++;
      } else if (bytes[i]>>5==-2) {
        inty = (bytes[i]%32)*64+bytes[i+1]%64;
        i+=2;
      } else if (bytes[i]>>4==-2) {
        inty = (bytes[i]%16)*4096;
        inty += (bytes[i+1]%64)*64;
        inty += bytes[i+2]%64;
        i+=3;
      } else {
        inty = (bytes[i]%8)*((int)Math.pow(2,18));
        inty += (bytes[i+1]%64)*4096;
        inty += (bytes[i+2]%64)*64;
        inty += bytes[i+3]%64;
        i+=4;
      }
      System.out.println(inty);
      if(inty>0x10ffff){inty = 0xfffd;}
      try {chars = Character.toChars(inty);}
      catch(Exception e) {
        i = i-intToBytes(inty)[4]+3;
        //System.out.println(inty);
        chars = Character.toChars(0xfffd);
      }
      s += new String(chars);
    }
    return s;
  }

  private static byte[] decodeUTF8(String s) {
    final int n = s.length();
    final byte[] bytes = new byte[4*n];
    int cur = 0;
    for (int i=0; i<n; i++) {
      int inty = s.codePointAt(i);
      byte[] tempB = intToBytes(inty);
      for (int j=0; j<tempB[4]; j++) {
        bytes[cur] = tempB[j];
        cur++;
      }
    }

    final byte[] finalBytes = new byte[cur];
    for(int i=0; i<cur; i++) {
      finalBytes[i] = bytes[i];
    }
    return finalBytes;
  }

  //the fifth byte communicates
  //how many bytes should be used
  private static byte[] intToBytes(int inty) {
    byte[] bytes = new byte[5];
    if (inty<=0x7f) {
      bytes[0] = (byte)(inty%128);
      bytes[4] = 1;
    } else if (inty<=0x7ff) {
      bytes[0] = (byte)(0b11000000+inty%32);
      inty/=32;
      bytes[1] = (byte)(0b10000000+(inty%64));
      bytes[4] = 2;
    } else if (inty<=0xffff) {
      bytes[0] = (byte)(0b11100000+inty%16);
      inty/=16;
      bytes[1] = (byte)(0b10000000+inty%64);
      inty/=64;
      bytes[2] = (byte)(0b10000000+inty%64);
      bytes[4] = 3;
    } else {
      bytes[0] = (byte)(0b11110000+inty%8);
      inty/=8;
      bytes[1] = (byte)(0b10000000+inty%64);
      inty/=64;
      bytes[2] = (byte)(0b10000000+inty%64);
      inty/=64;
      bytes[3] = (byte)(0b10000000+inty%64);
      bytes[4] = 4;
    }
    return bytes;
  }

  public static void main(String[] argv) throws Exception {
    
    
    final Xor x = new Xor(567231495);

    /*
    final String decoded = x.decode(CIPHERTEXT);

    System.out.println(decoded);
    
    System.out.print("x.encode(decoded).equals(CIPHERTEXT): ");
    System.out.println(x.encode(decoded).equals(CIPHERTEXT));

    System.out.println(x.decode(x.encode("Hello World")));
    */

    //System.out.println(Arrays.toString(intToBytes(0xfffd)));
    //final String str = x.encode("你好世界");
    final String s = x.encode("a");
    System.out.println(x.decode(s));
    
  }
}
