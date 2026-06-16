package model;

public class Loan {

    private int id;
    private String isbn;
    private String type;
    private String date;
    private String note;

    public Loan() {
    }

    public Loan(int id, String isbn, String type, String date, String note) {
        this.id = id;
        this.isbn = isbn;
        this.type = type;
        this.date = date;
        this.note = note;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", isbn='" + isbn + '\'' +
                ", type='" + type + '\'' +
                ", date='" + date + '\'' +
                ", note='" + note + '\'' +
                '}';
    }
}