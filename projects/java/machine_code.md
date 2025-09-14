

# the machine code is in 8-bit "words"/bytes
# eg int is 4 words,
# opcodes and registers are 1 word, etc.

# there are 16 32-bit registers.
# registers default to 0.
# registers take a full byte
# to be encoded even though 
# every register can be encoded 
# with 4 bits. a "value" constitutes
# 32-bits (an int/register)

# in general, when
# something needs a fractional part
# of a byte, the full byte will be used.

# each int can also be treated as a boolean.
# wherever a boolean is expected, an int will 
# evaluate to false when the int is 0, 
# and true otherwise. 

# every opcode takes a fixed number of inputs.
# some opcodes do similar things, but take 
# different amounts of inputs. these are still
# separate opcodes. there is no opcode overloading.

# opcodes that return a value put it 
# in a register that is specified 
# directly after the opcode. other inputs
# always come after the destination register.

# "operation" the following two values
# would return value1 "operation" value2
# (important for non-commutative operations)

# branching will be implemented by changing 
# the count instance variable of the VM. 


# 0x01 => add the following two registers
# 0x02 => multiply the following two registers
# 0x03 => subtract the following two registers
# 0x04 => divide the following two registers
# 0x05 => mod the following two registers
# 0x06 => put the following value in the 
# register in the following byte. big endian format
# is used for this.
# 0x07 => bitewise OR with the following two registers
# 0x08 => bitewise AND with the following two registers
# 0x09 => bitewise XOR with the following two registers
# 0x0a => bitewise NOT with the following register
# 0x0b => GOTO the position stored in the 
# following register (unconditional jump)
# 0x0c => IF the following register's value evaluates
# to true go to the position in the memory stored
# in the next register (flavor of conditional jump)
# 0x0d => IF the following register's value evaluates 
# to true go to the position specified in the next register
# otherwise go to the position specified in the register
# after that (flavor of conditional jump)
# 0x0e => in the following register, LOAD the value 
# from the memory address in the register after
# that 
# 0x0f => in the memory address specified by the 
# following register, STORE the value from the 
# register after that. The memory address n
# can only be used if the address n-1 has 
# already been used (unless n is 0). The
# value at a memory address can be overwritten.
