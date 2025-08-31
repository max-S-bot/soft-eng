

public class VM {

    private final int[] registers = new int[16];
    private final Counter count = new Counter();
    private byte[] memory;
    private final OpCode opcode = new OpCode(registers,count,memory);
    /*
     * this method should be adjusted 
     * so that more machine code can dynamically 
     * added to the memory. for example, it should 
     * be able to take in code that adds a value to
     * registers 0 and 1, and then take in more
     * code (in a separate method call) that adds 
     * those two values and puts them in register 2.
     * this should execute in the same way as putting 
     * that code all as one string. the goal is to 
     * make the VM a bit like a command line interface.
     */

     /*
     *this method might be adjusted to take a
     *second argument that specifies the base 
     *that the code is in so that hex can be used.
     */
    public void execute(String code) {
        code = preParse(code);
        final int n = code.length()/8;
        memory = new byte[n];
        opcode.updateMemory(memory);
        for (int i=0; i<n; i++) 
            memory[i] = (byte) Integer.parseInt(code.substring(i*8,i*8+8),2);

        while(count.n<n) 
            switchStat();
    }

    public void execute(byte[] bytes) {
        final int n = bytes.length;
        memory = bytes;

        while(count.n<n)
            switchStat();
    }

    public static void main(String[] args) {
        final VM vm = new VM();
        vm.execute("00000110 00000000 00000000 00000000 00000010 00001111");
        vm.printRegs();
    }

    private void switchStat() {
        count.n++;
        switch(memory[count.n-1]) {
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
            case 0x0f -> opcode.storeMem();
            default -> opcode.notValid();
        }
    }

    //in progress.
    //this method will handle simple 
    //formatting and basic errors

    //currently removes all characters
    //besides '1' and '0' from code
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