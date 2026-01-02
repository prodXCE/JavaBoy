package com.game.javaboy;

import com.game.javaboy.cpu.Cpu;
import com.game.javaboy.memory.Mmu;


/**
 * The Motherboard
 * This class holds all physical components together
 */
public class GameBoy {

    private Mmu mmu;
    private Cpu cpu;

    public GameBoy() {
        // creates mmu
        this.mmu = new Mmu();

        // creates cpu
        this.cpu = new Cpu(mmu);
    }

    /**
     * simulates clock cycle of the system
     */
    public void run() {

        System.out.println("System started..");

        cpu.step();
        cpu.step();
        cpu.step();
    }


}
