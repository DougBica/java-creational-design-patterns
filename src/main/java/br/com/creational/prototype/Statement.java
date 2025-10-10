package br.com.creational.prototype;

import java.util.List;

public class Statement implements Cloneable{

    private String sql;
    private List<String> parameters;
    private Record record;

    public Statement (String sql, List<String> parameters, Record record){
        this.sql = sql;
        this.parameters = parameters;
        this.record = record;
    }

    public Statement clone(){
        try {
            // if I just return super.clone(), it is a shallow copy, that don't copy the objects inside the class and return the same reference
            // despite it changes de class that was copied
            Statement cloned = (Statement) super.clone();
            // if I add clones of the complex objets, then I will have new objects inside the object that I copied
            cloned.setRecord(this.record.clone());

            return cloned;
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getSql() {
        return sql;
    }

    public List<String> getParameters() {
        return parameters;
    }

    public Record getRecord() {
        return record;
    }

    public void setSql(String sql) {
        this.sql = sql;
    }

    public void setParameters(List<String> parameters) {
        this.parameters = parameters;
    }

    public void setRecord(Record record) {
        this.record = record;
    }
}
