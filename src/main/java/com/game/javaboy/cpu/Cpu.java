package com.game.javaboy.cpu;

import com.game.javaboy.memory.Mmu;

public class Cpu {

    private Mmu mmu;

    // --- 8-bit Registers ---
    private int a, b, c, d, e, f, h, l;

    // --- 16-bit Registers ---
    private int pc;
    private int sp;

    // --- Flag Bitmasks ---
    private static final int Z_FLAG = 0x80;
    private static final int N_FLAG = 0x40;
    private static final int H_FLAG = 0x20;
    private static final int C_FLAG = 0x10;

    public Cpu(Mmu mmu) {
        this.mmu = mmu;
        reset();
    }

    /**
     * Resets the CPU to power-on state.
     * mimics state of the gameboy after boot
     */
    public void reset() {
        pc = 0x0100;
        sp = 0xFFFE;

        // standard (DMG-01 values) Initial reg vals
        a = 0x01;
        f = 0xB0;
        b = 0x00; c = 0x13;
        d = 0x00; e = 0xD8;
        h = 0x01; l = 0x4D;
    }

    public void step() {
        System.out.println("CPU at PC: " + Integer.toHexString(pc));

        // fetches opcode from mem at currect PC
        int opcode = mmu.read(pc);

        // increments PC, to point to the next byte
        pc++;

    }

    // --- Helper Methods for 16-bit Register Pairs

    // BC as combined 16-bit integer
    private int getBC() {
        return (b << 8) | c;
    }

    // sets BC from a 16-bit integer
    private void setBC(int value) {
        b = (value >> 8) & 0xFF;
        c = value & 0xFF;
    }


}
