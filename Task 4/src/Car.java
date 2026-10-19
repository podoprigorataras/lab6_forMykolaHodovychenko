package ua.opnu.list;

class Car implements Comparable{

    private int price;
    private int year; // рік виготовлення
    private int horsePower;

    Car(int price, int year, int horsePower) {
        this.price = price;
        this.year = year;
        this.horsePower = horsePower;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    public int getPrice () {
        return price;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public int getYear () {
        return year;
    }
    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }
    public int getHorsePower () {
        return horsePower;
    }

    @Override
    public int compareTo(Object obj) {
        if (obj instanceof Car) {
            Car other = (Car) obj;

            int priceDiff = other.price - this.price;
            if (priceDiff != 0) {
                return priceDiff;
            }
            int yearDiff = this.year - other.year;
            if (yearDiff != 0) {
                return yearDiff;
            }
            return this.horsePower - other.horsePower;
        }
        return 0;
    }
}
