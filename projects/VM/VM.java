public class VM {
    private int count = 0;
    private final int[] registers = new int[16];
    private final Memory memory = new Memory();

    //I imagine this was the idea behind 
    //giving each opcode its own class
    //with an overriden execute method? 
    //Since the method isn't static each 
    //opcode needs to be instantiated, so
    //then, naturally, it makes since to 
    //stick them all in an array and 
    //make each opcode's index correspond
    //to its number instead of using a 
    //switch statement
    private final OpCode[] opcodes = {
        new NotValid(), new Add(), new Mul(), new Sub(),
        new Div(), new Mod(), new Reg(),
        new Or(), new And(), new Xor(),
        new Not(), new GoTo(), new If(),
        new IfElse(), new Load(), new Store()
    };
    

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
        memory.update(bytes);
        final int memSize = memory.size();
        while(count<memSize) {
            //i tried to replace these two lines with:
            //

            count++;
            count += opcodes[memory.at(count-1)].execute(memory,registers,count);
        }
    }

    //currently removes all characters
    //besides '1' and '0' from code.
    //the idea is to just remove all whitespace
    //but doing it this way is much more convenient
    //also makes sure that there's the right amount
    //of bits.
    private String preParse(String code) {
        final int n = code.length();
        final StringBuilder sb = new StringBuilder();
        for (int i=0; i<n; i++) {
            char ch = code.charAt(i);
            if (ch=='0'||ch=='1') 
                sb.append(ch);
        }
        if (sb.length()%8 != 0) opcodes[0].execute(memory,registers,count);
        return new String(sb);
    }

    public void printRegs() {
        for(int reg: registers) 
            System.out.print(reg+" ");
        System.out.println();
    }
}