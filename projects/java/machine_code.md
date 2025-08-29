

# the machine code is in 8-bit "words"
# eg int is 4 words,
# opcodes and bytes are 1 word, etc.

# there are 16 32-bit registers.
# registers take a full byte
# to be encoded even though 
# every register can be encoded 
# with 4 bits. in general, when
# something needs a fractional part
# of a byte, the full byte will be used.

# a "value" constitutes 32-bits (an int)

# "operation" the following two values
# would return value1 "operation" value2
# (important for non-commutative operations)

# opcodes that return a value put it 
# in a register that is specified 
# directly after the opcode. other inputs
# always come after the destination register

# branching will be implemented by changing 
# the count instance variable of the VM. 
# it will take in a register as an input
# (the register will store a boolean) followed 
# by 2 bytes representing the position in the memory
# (the bytes array in the VM class).

# 0x01 => add the following two registers
# 0x02 => multiply the following two registers
# 0x03 => subtract the following two registers
# 0x04 => divide the following two registers
# 0x05 => mod the following two registers
# 0x06 => put the following value in the 
# register
# 0x07 => bitewise OR with the following two registers
# 0x08 => bitewise AND with the following two registers
# 0x09 => bitewise XOR with the following two registers
# 0x0a => bitewise NOT with the following register
# 0x0b => 





