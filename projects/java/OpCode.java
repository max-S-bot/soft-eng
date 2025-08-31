public class OpCode {
    private final int[] registers;
    private final Counter count;
    private byte[] memory;

    public OpCode(int[] registers, Counter count, byte[] memory) {
        this.registers = registers;
        this.count = count;
        this.memory = memory;
    }

    public void updateMemory(byte[] memory) {
        this.memory = memory;
    }

    public void add() {
        registers[memory[count.n]] = registers[memory[count.n+1]]+registers[memory[count.n+2]];
        count.n+=3;
    }

    public void mul() {
        registers[memory[count.n]] = registers[memory[count.n+1]]*registers[memory[count.n+2]];
        count.n+=3;
    }

    public void sub() {
        registers[memory[count.n]] = registers[memory[count.n+1]]-registers[memory[count.n+2]];
        count.n+=3;
    }

    public void div() {
        registers[memory[count.n]] = registers[memory[count.n+1]]/registers[memory[count.n+2]];
        count.n+=3;
    }

    public void mod() {
        registers[memory[count.n]] = registers[memory[count.n+1]]%registers[memory[count.n+2]];
        count.n+=3;
    }

    public void reg() {
        int n = memory[count.n+1]<<24;
        n += memory[count.n+2]<<16;
        n += memory[count.n+3]<<8;
        n += memory[count.n+4];
        registers[memory[count.n]] = n;
        count.n+=5;
    }

    public void or() {
        registers[memory[count.n]] = registers[memory[count.n+1]]|registers[memory[count.n+2]];
        count.n+=3;
    }

    public void and() {
        registers[memory[count.n]] = registers[memory[count.n+1]]&registers[memory[count.n+2]];
        count.n+=3;
    }

    public void xor() {
        registers[memory[count.n]] = registers[memory[count.n+1]]^registers[memory[count.n+2]];
        count.n+=3;
    }    

    public void not() {
        registers[memory[count.n]] = ~registers[memory[count.n+1]];
        count.n+=2;
    }

    public void goTo() {
        count.n = registers[memory[count.n]];
    }

    //this is the if opcode
    //if is a reserved keyword

    public void fi() {
        count.n++;
        if (registers[memory[count.n-1]]!=0) goTo();
    }

    public void ifElse() {
        if (registers[memory[count.n]]!=0) count.n++; 
        else count.n+=2;
        goTo();
    }

    public void storeMem() {
        int memAdd = registers[memory[count.n+1]];
        int n = memory[memAdd]<<24;
        n += memory[memAdd+1]<<16;
        n += memory[memAdd+2]<<8;
        n += memory[memAdd+3];
        registers[memory[count.n]] = n;
        count.n+=2;
    }

    public void notValid() {
        System.out.println("Command '"+memory[count.n-1]+"' not valid");
        count.n = Integer.MAX_VALUE;
    }
}