public abstract class OpCode { 
    public abstract int execute(Memory memory, int[] register, int count);
}

class Add extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        registers[memory.at(count)] = registers[memory.at(count+1)]+registers[memory.at(count+2)];
        return 3;
    }
}

class Mul extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        registers[memory.at(count)] = registers[memory.at(count+1)]*registers[memory.at(count+2)];
        return 3;
    }
}

class Sub extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        registers[memory.at(count)] = registers[memory.at(count+1)]-registers[memory.at(count+2)];
        return 3;
    }
}

class Div extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        registers[memory.at(count)] = registers[memory.at(count+1)]/registers[memory.at(count+2)];
        return 3;
    }
}

class Mod extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        registers[memory.at(count)] = registers[memory.at(count+1)]%registers[memory.at(count+2)];
        return 3;
    }
}

class Reg extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        int n = memory.at(count+1)<<24;
        n += memory.at(count+2)<<16&(256*256*256-1);
        n += memory.at(count+3)<<8&(256*256-1);
        n += memory.at(count+4)&255;
        registers[memory.at(count)] = n;
        return 5;
    }
}

class Or extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        registers[memory.at(count)] = registers[memory.at(count+1)]|registers[memory.at(count+2)];
        return 3;
    }
}

class And extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        registers[memory.at(count)] = registers[memory.at(count+1)]&registers[memory.at(count+2)];
        return 3;
    }
}

class Xor extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        registers[memory.at(count)] = registers[memory.at(count+1)]^registers[memory.at(count+2)];
        return 3;
    }
}

class Not extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        registers[memory.at(count)] = ~registers[memory.at(count+1)];
    return 2;
    }
}

class GoTo extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) { 
        return registers[memory.at(count)]-count;
    }
}

class If extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        final boolean bool = registers[memory.at(count)]!=0;
        final int memAdd = registers[memory.at(count+1)]-count;
        return bool ? memAdd : 2;
    }
}

class IfElse extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        final int n = registers[memory.at(count)]!=0?1:2;
        return registers[memory.at(count+n)]-count;
    }
}

class Load extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        final int memAdd = registers[memory.at(count+1)];
        final byte[] stored = memory.fromStorage(memAdd);
        int n = stored[0]<<24;
        n += stored[1]<<16;
        n += stored[2]<<8;
        n += stored[3];
        registers[memory.at(count)] = n;
        return 2;
    }
}

class Store extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        final byte[] bytes = new byte[4];
        final int num = registers[memory.at(count+1)];
        for (int i=0; i<4; i++) {
            bytes[i] = (byte) (num>>(8*(3-i)));
        }
        memory.toStorage(registers[memory.at(count)],bytes);
        return 2;
    }
}

class NotValid extends OpCode {
    @Override
    public int execute(Memory memory, int[] registers, int count) {
        System.out.println("Command '"+memory.at(count-1)+"' not valid");
        System.out.println("Error at: "+(count-1));
        return Integer.MAX_VALUE-count;
    }
}
