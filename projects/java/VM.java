/*
 * it might make sense to make 
 * all methods and variables static and then 
 * make a private constructor.
 * might make more sense to 
 * support different instances 
 * so that multiple sets of registers 
 * can exist in parallel and the VM
 * can support multiple command line
 * interfaces being run simultaneously
 */

public class VM {

    private final int[] registers = new int[16];
    private int count;
    private byte[] bytes;

    public VM() {}

    //remove whitespace?
    //handle invalid code here?
    //probably makes sense to make 
    //a separate method for this.
    public void execute(String code) {
        code  = preParse(code);
        this.count = 0;
        final int n = code.length()/8;
        bytes = new byte[n];
        for (int i=0; i<n; i++) {
            bytes[i] = (byte) Integer.parseInt(code.substring(i*8,i*8+8),2);
        }

        while(count<n) {
            switchStat();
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

    private void add() {
        registers[bytes[count]] = registers[bytes[count+1]]+registers[bytes[count+2]];
        count+=3;
    }

    private void mul() {
        registers[bytes[count]] = registers[bytes[count+1]]*registers[bytes[count+2]];
        count+=3;
    }

    private void sub() {
        registers[bytes[count]] = registers[bytes[count+1]]-registers[bytes[count+2]];
        count+=3;
    }

    private void div() {
        registers[bytes[count]] = registers[bytes[count+1]]/registers[bytes[count+2]];
        count+=3;
    }

    private void mod() {
        registers[bytes[count]] = registers[bytes[count+1]]%registers[bytes[count+2]];
        count+=3;
    }

    private void reg() {
        String s = ""+bytes[count+1]+bytes[count+2]+bytes[count+3]+bytes[count+4];
        registers[bytes[count]] = Integer.parseInt(s,2);
        count+=5;
    }

    private void or() {
        registers[bytes[count]] = registers[bytes[count+1]]|registers[bytes[count+2]];
        count+=3;
    }

    private void and() {
        registers[bytes[count]] = registers[bytes[count+1]]&registers[bytes[count+2]];
        count+=3;
    }

    private void xor() {
        registers[bytes[count]] = registers[bytes[count+1]]^registers[bytes[count+2]];
        count+=3;
    }    

    private void not() {
        registers[bytes[count]] = ~registers[bytes[count+1]];
        count+=2;
    }

    private void notValid() {
        System.out.println("Command '"+bytes[count-1]+"' not valid");
        count = Integer.MAX_VALUE;
    }

    private void switchStat() {
        count++;
        switch(bytes[count-1]) {
            case 0x01 -> add();
            case 0x02 -> mul();
            case 0x03 -> sub();
            case 0x04 -> div();
            case 0x05 -> mod();
            case 0x06 -> reg();
            case 0x07 -> or();
            case 0x08 -> and();
            case 0x09 -> xor();
            case 0x0a -> not();
            default -> notValid();
        }
    }
}