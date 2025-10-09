package br.com.creational.builder;

public class Computer {
    // It doesn't need to be a static inner class, but it usually is
    public static class ComputerBuilder {
        // that is a representation of the fields that we in fact can build
        private HDD diskSize;
        private RAM ramSize;
        private boolean hasUsbc;
        private boolean hasGigabitWifi;

        public ComputerBuilder(){
        }

        public Computer build(){
            return new Computer(this);
        }

        public ComputerBuilder addRam(RAM ramSize) {
            this.ramSize = ramSize;
            // this is to use dot nomenclature
            return this;
        }

        public ComputerBuilder addHdd(HDD diskSize) {
            this.diskSize = diskSize;
            return this;
        }

        public ComputerBuilder hasUsbc(boolean hasUsbc) {
            this.hasUsbc = hasUsbc;
            return this;
        }

        public ComputerBuilder hasGigabitWifi(boolean hasGigabitWifi) {
            this.hasGigabitWifi = hasGigabitWifi;
            return this;
        }
    }

    private final HDD diskSize;
    private final RAM ramSize;
    private final boolean hasUsbc;
    private final boolean hasGigabitWifi;

    public Computer(ComputerBuilder computerBuilder) {
        this.diskSize = computerBuilder.diskSize;
        this.ramSize = computerBuilder.ramSize;
        this.hasUsbc = computerBuilder.hasUsbc;
        this.hasGigabitWifi = computerBuilder.hasGigabitWifi;
    }

    public HDD getDiskSize() {
        return diskSize;
    }

    public RAM getRamSize() {
        return ramSize;
    }

    public boolean isHasUsbc() {
        return hasUsbc;
    }

    public boolean isHasGigabitWifi() {
        return hasGigabitWifi;
    }


    // The setters are removed to create a builder

//    public void setDiskSize(HDD diskSize) {
//        this.diskSize = diskSize;
//    }
//
//    public void setRamSize(RAM ramSize) {
//        this.ramSize = ramSize;
//    }
//
//    public void setHasUsbc(boolean hasUsbc) {
//        this.hasUsbc = hasUsbc;
//    }
//
//    public void setHasGigabitWifi(boolean hasGigabitWifi) {
//        this.hasGigabitWifi = hasGigabitWifi;
//    }
}
