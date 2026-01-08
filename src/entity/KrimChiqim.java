package entity;

import enums.Status;

public class KrimChiqim {

    private String title;

    private double amount;

    private Status status;

    public KrimChiqim(String title, double amount, Status status) {
        this.title = title;
        this.amount = amount;
        this.status = status;

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Title:%s, Amount:%.1f,Status:%s".formatted(this.title,this.amount,this.status);
    }
}
