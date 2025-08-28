# 16 32-bit registers

# the machine code is in 8-bit "words"
# eg int is 4 words,
# opcodes and bytes are 1 word, etc.

# "values" constitute 32-bits

# "operation" the following two values
# would return value1 "operation" value2
# (important for non-commutative operations)

# opcodes 0x01 to 0x05, inclusive
# take a third argument: the register 
# (one extra byte) where the result
# of the operation goes

# 

# 0x01 => add the following two registers
# 0x02 => multiply the following two registers
# 0x03 => subtract the following two registers
# 0x04 => divide the following two registers
# 0x05 => mod the following two registers
# 0x06 => put the following value in the 
# register specified by the fifth byte after 
# this one (the first four bytes after would be
# an int)
# 0x07 => 





