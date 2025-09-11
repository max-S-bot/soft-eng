public class OpCode {

    private final VM vm;
    private final int[] registers;
    private byte[] memory;


    public OpCode(VM vm) {
        this.vm = vm;
        this.registers = vm.getRegisters();
        this.memory = vm.getMemory();
    }

    public void updateMemory(byte[] memory) {
        this.memory = memory;
    }

    public void add() {
        final int count = vm.getCount();
        registers[memory[count]] = registers[memory[count+1]]+registers[memory[count+2]];
        vm.increment(3);

    }

    public void mul() {
        final int count = vm.getCount();
        registers[memory[count]] = registers[memory[count+1]]*registers[memory[count+2]];
        vm.increment(3);
    }

    public void sub() {
        final int count = vm.getCount();
        registers[memory[count]] = registers[memory[count+1]]-registers[memory[count+2]];
        vm.increment(3);
    }

    public void div() {
        final int count = vm.getCount();
        registers[memory[count]] = registers[memory[count+1]]/registers[memory[count+2]];
        vm.increment(3);
    }

    public void mod() {
        final int count = vm.getCount();
        registers[memory[count]] = registers[memory[count+1]]%registers[memory[count+2]];
        vm.increment(3);
    }

    public void reg() {
        final int count = vm.getCount();
        int n = memory[count+1]<<24;
        n += memory[count+2]<<16;
        n += memory[count+3]<<8;
        n += memory[count+4];
        registers[memory[count]] = n;
        vm.increment(3);
    }

    public void or() {
        final int count = vm.getCount();
        registers[memory[count]] = registers[memory[count+1]]|registers[memory[count+2]];
        vm.increment(3);
    }

    public void and() {
        final int count = vm.getCount();
        registers[memory[count]] = registers[memory[count+1]]&registers[memory[count+2]];
        vm.increment(3);
    }

    public void xor() {
        final int count = vm.getCount();
        registers[memory[count]] = registers[memory[count+1]]^registers[memory[count+2]];
        vm.increment(3);
    }    

    public void not() {
        final int count = vm.getCount();
        registers[memory[count]] = ~registers[memory[count+1]];
        vm.increment(3);
    }

    public void goTo() {
        vm.setCount(registers[memory[vm.getCount()]]);
    }

    //this is the if opcode
    //if is a reserved keyword
    public void fi() {
        vm.increment(1);
        if (registers[memory[vm.getCount()-1]]!=0) goTo();
        else vm.increment(1);
    }

    public void ifElse() {
        if (registers[memory[vm.getCount()]]!=0) vm.increment(1);
        else vm.increment(2);
        goTo();
    }

    public void load() {
        final int count = vm.getCount();
        int memAdd = vm.getMemAdd(registers[memory[count+1]]);
        int n = memory[memAdd]<<24;
        n += memory[memAdd+1]<<16;
        n += memory[memAdd+2]<<8;
        n += memory[memAdd+3];
        registers[memory[count]] = n;
        vm.increment(2);
    }

    public void store() {
        final byte[] bytes = new byte[4];
        final int num = registers[memory[vm.getCount()+1]];
        for (int i=0; i<4; i++) {
            bytes[i] = (byte) (num>>8*(3-i));
        }
        vm.addToMem(bytes,registers[memory[vm.getCount()]]);
        vm.increment(2);
    }

    public void notValid() {
        System.out.println("Command '"+memory[vm.getCount()-1]+"' not valid");
        vm.setCount(Integer.MAX_VALUE);
    }
}