interface Connectable {
    void connectWifi();
}

interface Chargeable {
    void charge();
}

abstract class Device {
    protected int id;
    protected String name;
    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public abstract void turnOn();
    public abstract void turnOff();
}

class SmartPhone extends Device implements Connectable, Chargeable {
    public SmartPhone(int id, String name) {
        super(id, name);
    }
    @Override
    public void turnOn() {
        System.out.println(name + " dang duoc bat len...");
    }
    @Override
    public void turnOff() {
        System.out.println(name + " dang tat man hinh.");
    }
    @Override
    public void connectWifi() {
        System.out.println("-> " + name + " dang ket noi Wifi 5G.");
    }
    @Override
    public void charge() {
        System.out.println("-> " + name + " dang sac nhanh (Fast Charge).");
    }
}

class Laptop extends Device implements Connectable, Chargeable {
    public Laptop(int id, String name) {
        super(id, name);
    }
    @Override
    public void turnOn() {
        System.out.println(name + " dang khoi dong Windows...");
    }
    @Override
    public void turnOff() {
        System.out.println(name + " dang Shut down.");
    }
    @Override
    public void connectWifi() {
        System.out.println("-> " + name + " da ket noi Wifi cong ty.");
    }
    @Override
    public void charge() {
        System.out.println("-> " + name + " dang cam sac Adapter.");
    }
}

class Television extends Device implements Connectable {
    public Television(int id, String name) {
        super(id, name);
    }
    @Override
    public void turnOn() {
        System.out.println(name + " da bat len (Hien thi Logo).");
    }
    @Override
    public void turnOff() {
        System.out.println(name + " da tat.");
    }
    @Override
    public void connectWifi() {
        System.out.println("-> " + name + " dang ket noi Smart TV Wifi.");
    }
}

public class Gioi2 {
    public static void main(String[] args) {
        // Tao danh sach thiet bi
        Device[] devices = new Device[3];
        devices[0] = new SmartPhone(1, "iPhone 15");
        devices[1] = new Laptop(2, "Dell XPS");
        devices[2] = new Television(3, "Sony Bravia");
        System.out.println("--- QUAN LY THIET BI DIEN TU ---");
        for (Device d : devices) {
            System.out.println("--------------------------------");
            d.turnOn();
            if (d instanceof Connectable) {
                ((Connectable) d).connectWifi();
            }
            if (d instanceof Chargeable) {
                ((Chargeable) d).charge();
            } else {
                System.out.println("-> Thiet bi nay khong can sac (cam dien truc tiep).");
            }
            d.turnOff();
        }
    }
}