package com.example.luxevistaresortapp20;

public class Table {
    private int tableNumber;
    private String status;
    private String capacity;
    private boolean isSelected;

    public Table(int tableNumber, String status, String capacity) {
        this.tableNumber = tableNumber;
        this.status = status;
        this.capacity = capacity;
        this.isSelected = false;
    }

    // Getters and Setters
    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
