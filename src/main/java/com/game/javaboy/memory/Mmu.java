package com.game.javaboy.memory;

/*
 * Memory Management Unit (MMU)
 * Represents the 64Kb address space of the Game boy
 */

public class Mmu {

    // 0xFFFF is 65535. need 65536 slots
    private int[] memory = new int[0x10000];

    public Mmu() {

    }

    /**
     * Reads a byte from memory
     * @param address : the 16-bit address (0x0000 - 0xFFFF)
     * @return : The 8-bit value (0x00 - 0xFF)
     */
    public int read(int address) {
        return memory[address & 0xFFFF];
    }


    /**
     * Writes a byte to memory
     * @param address : The 16-bit address
     * @param value : The 8-bit value
     */
    public void write(int address, int value) {

        memory[address & 0xFFFF] = value & 0xFF;
    }
}
