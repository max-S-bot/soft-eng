public class Main {
    //byte[] "program" generated using claude.ai:
    //https://claude.ai/share/e7bb77a0-208b-4fec-9d8f-c0ae8fe4e867

    //the jump targets from claude were completely 
    //wrong, so i had to adjust those myself

    public static void main(String[] args) {
        final VM vm = new VM();
        System.out.println();
        vm.execute(program);
        vm.printRegs();
    }


    static final byte[] program = {
        // Load value 10 into register 0, 0
        (byte)0x06, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x0A,
        
        // Load value 5 into register 1, 6
        (byte)0x06, (byte)0x01, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x05,
        
        // Load value 3 into register 2, 12
        (byte)0x06, (byte)0x02, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x03,
        
        // Load value 0 into register 3 (false), 18
        (byte)0x06, (byte)0x03, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x00,
        
        // Load value 1 into register 4 (true), 24
        (byte)0x06, (byte)0x04, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x01,
        
        // Load memory address 0 into register 5, 30
        (byte)0x06, (byte)0x05, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x00,
        
        // Load value 42 into register 6, 36
        (byte)0x06, (byte)0x06, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x2A,
        
        // Add: reg7 = reg0 + reg1 (10 + 5 = 15), 42
        (byte)0x01, (byte)0x07, (byte)0x00, (byte)0x01,
        
        // Multiply: reg8 = reg0 * reg2 (10 * 3 = 30), 46
        (byte)0x02, (byte)0x08, (byte)0x00, (byte)0x02,
        
        // Subtract: reg9 = reg0 - reg1 (10 - 5 = 5), 50
        (byte)0x03, (byte)0x09, (byte)0x00, (byte)0x01,
        
        // Divide: reg10 = reg0 / reg1 (10 / 5 = 2), 54
        (byte)0x04, (byte)0x0A, (byte)0x00, (byte)0x01,
        
        // Modulo: reg11 = reg0 % reg2 (10 % 3 = 1), 58
        (byte)0x05, (byte)0x0B, (byte)0x00, (byte)0x02,
        
        // OR: reg12 = reg0 | reg1, 62
        (byte)0x07, (byte)0x0C, (byte)0x00, (byte)0x01,
        
        // AND: reg13 = reg0 & reg1, 66
        (byte)0x08, (byte)0x0D, (byte)0x00, (byte)0x01,
        
        // XOR: reg14 = reg0 ^ reg1, 70
        (byte)0x09, (byte)0x0E, (byte)0x00, (byte)0x01,
        
        // NOT: reg15 = ~reg1, 74
        (byte)0x0A, (byte)0x0F, (byte)0x01,
        
        // Store reg6 (42) at memory address in reg5 (0), 77
        (byte)0x0F, (byte)0x05, (byte)0x06,
        
        // Load from memory address in reg5 into reg0, 80
        (byte)0x0E, (byte)0x00, (byte)0x05,
        
        // Load jump target address 98 into register 5, 83
        (byte)0x06, (byte)0x05, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x62,
        
        // IF reg4 (true) then goto address in reg5, 89
        (byte)0x0C, (byte)0x04, (byte)0x05,
        
        // This should be skipped due to jump, 92
        (byte)0x06, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0xFF,
        
        // Jump target (position 110): Load jump address 120 into reg5, 98
        (byte)0x06, (byte)0x05, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x78,
        
        // Load else jump address 130 into reg6, 104
        (byte)0x06, (byte)0x06, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x78,
        
        // IF-ELSE: if reg3 (false) goto reg5, else goto reg6, 110
        (byte)0x0D, (byte)0x03, (byte)0x05, (byte)0x06,
        
        // This should be skipped (would be at position 120), 114
        (byte)0x06, (byte)0x07, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0xAA,
        
        // Else target (position 130): Load final jump address into reg5, 120
        (byte)0x06, (byte)0x05, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x80,
        
        // GOTO address in reg5 (unconditional jump), 126
        (byte)0x0B, (byte)0x05,
        
        // Final target (position 140): Load final value, 221
        (byte)0x06, (byte)0x0F, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0xDD
};
}
