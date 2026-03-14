package university.domain;

public record Money (double amount){
    public Money {
        if (amount < 0) throw new IllegalArgumentException("Сума не може бути від'ємною");
    }
}
