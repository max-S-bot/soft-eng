/*
 * it might make sense to make 
 * all methods and variables static and then 
 * make a private constructor.
 * might make more sense to 
 * support different instances 
 * so that multiple sets of registers 
 * can exist in parallel and the VM
 * can support multiple command line
 * interfaces simultaneously
 */

public class VM {

    private final int[] registers = new int[16];
    private int count;

    public VM() {}

    //remove whitespace?
    //handle invalid code here?
    //probably makes sense to make 
    //a separate method for this.
    public void execute(String code) {
        code  = preParse(code);
        this.count = 0;
        final int n = code.length()/8;
        final byte[] bytes = new byte[n];
        for (int i=0; i<n; i++) {
            bytes[i] = (byte) Integer.parseInt(code.substring(i*8,i*8+8),2);
        }

        while(count<n) {
            switchStat(bytes);
        }
    }

    //in progress
    //this method will handle simple 
    //formatting and basic errors

    //currently removes all characters
    private String preParse(String code) {
        final int n = code.length();
        final StringBuilder sb = new StringBuilder();
        for (int i=0; i<n; i++) {
            char ch = code.charAt(i);
            if (ch=='0'||ch=='1') {
                sb.append(ch);
            }
        }
        if (sb.length()%8!=0) {return "0x00";}
        return new String(sb);
    }

    private void add(byte[] bytes) {
        registers[bytes[count+2]] = bytes[count+0]+bytes[count+1];
        count+=3;
    }

    private void mul(byte[] bytes) {
        registers[bytes[count+2]] = bytes[count+0]*bytes[count+1];
        count+=3;
    }

    private void sub(byte[] bytes) {
        registers[bytes[count+2]] = bytes[count+0]-bytes[count+1];
        count+=3;
    }

    private void div(byte[] bytes) {
        registers[bytes[count+2]] = bytes[count+0]/bytes[count+1];
        count+=3;
    }

    private void mod(byte[] bytes) {
        registers[bytes[count+2]] = bytes[count+0]%bytes[count+1];
        count+=3;
    }

    private void reg(byte[] bytes) {
        String s = ""+bytes[count+0]+bytes[count+1]+bytes[count+2]+bytes[count+3];
        registers[bytes[count+4]] = Integer.parseInt(s,2);
        count+=5;
    }

    private void notValid(byte b) {
        System.out.println("Command '"+b+"' not valid");
        count = Integer.MAX_VALUE;
    }

    private void switchStat(byte[] bytes) {
        count++;
        switch(bytes[count-1]) {
            case 0x01 -> add(bytes);
            case 0x02 -> mul(bytes);
            case 0x03 -> sub(bytes);
            case 0x04 -> div(bytes);
            case 0x05 -> mod(bytes);
            case 0x06 -> reg(bytes);
            default -> notValid(bytes[count-1]);
        }
    }
}