package br.com.creational.builder;

public class ComputerTelescoping {

    //We removed the setter and create a constructor for each possible scenario
    // to guarantee a contract and immutability

    private HDD diskSize;
    private RAM ramSize;

    private boolean hasUsbc;
    private boolean hasGigabitWifi;

    public ComputerTelescoping(HDD diskSize) {
        this.diskSize = diskSize;
    }

    public ComputerTelescoping(RAM ramSize) {
        this.ramSize = ramSize;
    }

    public ComputerTelescoping(HDD diskSize, RAM ramSize) {
        this.diskSize = diskSize;
        this.ramSize = ramSize;
    }

    public ComputerTelescoping(HDD diskSize, RAM ramSize, boolean hasGigabitWifi){
        this(diskSize, ramSize);
        this.hasGigabitWifi = hasGigabitWifi;
    }

    public ComputerTelescoping(HDD diskSize, RAM ramSize, boolean hasGigabitWifi, boolean hasUsbc){
        this(diskSize, ramSize, hasGigabitWifi);
        this.hasUsbc = hasUsbc;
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


}
