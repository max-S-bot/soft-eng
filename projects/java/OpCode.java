/*
 * this abstract class stores methods 
 * that correspond to opcodes.
 * it also has the declarations of 
 * instance variables so that 
 * they can be accessed in both the VM
 * and OpCode classes.
 */

abstract class OpCode {
    protected final int[] registers = new int[16];
    protected int count;
    protected byte[] memory;

    protected void add() {
        registers[memory[count]] = registers[memory[count+1]]+registers[memory[count+2]];
        count+=3;
    }

    protected void mul() {
        registers[memory[count]] = registers[memory[count+1]]*registers[memory[count+2]];
        count+=3;
    }

    protected void sub() {
        registers[memory[count]] = registers[memory[count+1]]-registers[memory[count+2]];
        count+=3;
    }

    protected void div() {
        registers[memory[count]] = registers[memory[count+1]]/registers[memory[count+2]];
        count+=3;
    }

    protected void mod() {
        registers[memory[count]] = registers[memory[count+1]]%registers[memory[count+2]];
        count+=3;
    }

    protected void reg() {
        int n = memory[count+1]<<24;
        n += memory[count+2]<<16;
        n += memory[count+3]<<8;
        n += memory[count+4];
        registers[memory[count]] = n;
        count+=5;
    }

    protected void or() {
        registers[memory[count]] = registers[memory[count+1]]|registers[memory[count+2]];
        count+=3;
    }

    protected void and() {
        registers[memory[count]] = registers[memory[count+1]]&registers[memory[count+2]];
        count+=3;
    }

    protected void xor() {
        registers[memory[count]] = registers[memory[count+1]]^registers[memory[count+2]];
        count+=3;
    }    

    protected void not() {
        registers[memory[count]] = ~registers[memory[count+1]];
        count+=2;
    }

    protected void goTo() {
        count = registers[memory[count]];
    }

    //this is the if opcode
    //if is a reserved keyword

    protected void fi() {
        count++;
        if (registers[memory[count-1]]!=0) goTo();
    }

    protected void ifElse() {
        if (registers[memory[count]]!=0) count++; 
        else count+=2;
        goTo();
    }

    protected void notValid() {
        System.out.println("Command '"+memory[count-1]+"' not valid");
        count = Integer.MAX_VALUE;
    }
}