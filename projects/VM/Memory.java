/*
 * In hindsight, I think it might have made more sense
 * to just give VM a fixed sized memory
 * (that is, an array) 
 * since that would've been more representative
 * of how memory actually works, and then I 
 * wouldn't need to make a whole memory class, 
 * but I already went to the trouble of writing
 * this entire class, so I'm sticking to the
 * dynamic memory. Plus, the size of the
 * memory is still techincally bounded 
 * by 2*Integer.MAX_VALUE)
 */

public class Memory {
    private byte[] memory = {};
    private final java.util.ArrayList<byte[]> memStorage = new java.util.ArrayList<>();

    public byte at(int i) {
        return memory[i];
    }

    public void update(byte[] bytes) {
        final int mLen = memory.length;
        final int bLen = bytes.length;
        final byte[] newMem = new byte[mLen+bLen];
        System.arraycopy(memory,0,newMem,0,mLen);
        System.arraycopy(bytes,0,newMem,mLen,bLen);
        memory = newMem;
    }

    public void toStorage(int memAdd,byte[] bytes) {
        if (memAdd<memStorage.size()) {
            memStorage.set(memAdd,bytes);
        } else {
            memStorage.add(bytes);
        }
    }

    public byte[] fromStorage(int memAdd) {
        return memStorage.get(memAdd);
    } 

    public int size() {
        return memory.length;
    }
}
