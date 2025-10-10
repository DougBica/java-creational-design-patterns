package br.com.creational.prototype;

public class Record implements Cloneable {

    private String name;

    public Record (String name){
        this.name = name;
    }

    public Record clone(){
        try {
            return  (Record) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getName(){ return name;}

}
