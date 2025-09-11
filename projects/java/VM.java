import java.util.ArrayList;


public class VM {

    private final int[] registers = new int[16];
    private int count = 0;
    private byte[] memory = {};
    private final OpCode opcode = new OpCode(this);

    private final ArrayList<Integer> memAdds = new ArrayList<>();
    //this variable together with memory will move to a 
    //separate memory object 


    public int[] getRegisters() {return registers;}

    public byte[] getMemory() {return memory;}  
    
    public int getCount() {return count;}

    public void setCount(int n) {count = n;}

    public void increment(int n) {count += n;}

    public int getMemSize() {return memory.length;}

    public int getMemAdd(int n) {return memAdds.get(n);}
    
    public void addToMem(byte[] bytes,int memAdd) {
        if (memAdd>memAdds.size()) {
            memAdds.add(memAdd+memory.length);
            memory = concatArrs(memory,bytes);
        } else {
            System.arraycopy(bytes,0,memory,memAdd,4);
        }
    }

    public void execute(String code) {
        code = preParse(code);
        final int n = code.length()/8;
        byte[] mCode = new byte[n];
        for (int i=0; i<n; i++) {
            mCode[i] = (byte) Integer.parseInt(code.substring(i*8,i*8+8),2);
        }
        execute(mCode);
    }

    public void execute(byte[] bytes) {
        memory = concatArrs(memory,bytes);
        final int memSize = memory.length;
        opcode.updateMemory(memory);
        while(count<memSize) {
            runNextOp();
        }
    }

    public static void main(String[] args) {
        final VM vm = new VM();
        byte[] bytes = {0x06,0x00,0x00,0x00,0x00,0x0f,0x01,0x00,0x00,0x00};
        vm.execute(bytes);
        String nextBytes = "00000001 00000000 00000000 00000000";
        vm.execute(nextBytes);
        vm.printRegs();
    }

    private void runNextOp() {
        count++;
        switch(memory[count-1]) {
            case 0x01 -> opcode.add();
            case 0x02 -> opcode.mul();
            case 0x03 -> opcode.sub();
            case 0x04 -> opcode.div();
            case 0x05 -> opcode.mod();
            case 0x06 -> opcode.reg();
            case 0x07 -> opcode.or();
            case 0x08 -> opcode.and();
            case 0x09 -> opcode.xor();
            case 0x0a -> opcode.not();
            case 0x0b -> opcode.goTo();
            case 0x0c -> opcode.fi();
            case 0x0d -> opcode.ifElse();
            case 0x0f -> opcode.load();
            case 0x10 -> opcode.store();
            default -> opcode.notValid();
        }
    }

    private byte[] concatArrs(byte[] memory,byte[] mCode) {
        final int memLen = memory.length;
        final int codeLen = mCode.length;
        final byte[] concated = new byte[memLen+codeLen];
        System.arraycopy(memory,0,concated,0,memLen);
        System.arraycopy(mCode,0,concated,memLen,codeLen);
        return concated;
    }

    //currently removes all characters
    //besides '1' and '0' from code.
    //the idea is to just remove all whitespace
    //but doing it this way is much more convenient
    private String preParse(String code) {
        final int n = code.length();
        final StringBuilder sb = new StringBuilder();
        for (int i=0; i<n; i++) {
            char ch = code.charAt(i);
            if (ch=='0'||ch=='1') 
                sb.append(ch);
        }
        if (sb.length()%8 != 0) opcode.notValid();
        return new String(sb);
    }

    public void printRegs() {
        for(int reg: registers) 
            System.out.print(reg+" ");
        System.out.println();
    }
}