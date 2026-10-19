package ua.opnu.list;

interface GPS {
    double[] getCoordinates();
}

interface Cellular {
    void makeCall();
    void receiveCall();
}

class Smartphone implements GPS, Cellular {
    private double x;
    private double y;
    Smartphone(double x, double y) {
        this.x = x;
        this.y = y;
    }
    @Override
    public double[] getCoordinates() {
        return new double[]{x,y};
    }
    @Override
    public void makeCall() {
        System.out.println("Виконується виклик");
    }

    @Override
    public void receiveCall() {
        System.out.println("Приймається виклик");
    }
}
