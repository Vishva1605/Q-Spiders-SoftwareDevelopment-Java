package Connections.OnetoOne.BiDirectional;

import jakarta.persistence.*;

@Entity
@Table(name = "engine")
public class Engine {
    @Id
    private String eNo;
    private String chassisNo;
    private String type;
    private String cc;
    @OneToOne(mappedBy = "eng") // I am tellin the car. hey u both having one to one bidirectional relationship ,but you are the parent u have been mappedby engine reference created in Car.
    private Car car;

    public String geteNo() {
        return eNo;
    }

    public void seteNo(String eNo) {
        this.eNo = eNo;
    }

    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCc() {
        return cc;
    }

    public void setCc(String cc) {
        this.cc = cc;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    @Override
    public String toString() {
        return "Engine{" +
                "eNo='" + eNo + '\'' +
                ", chassisNo='" + chassisNo + '\'' +
                ", type='" + type + '\'' +
                ", cc='" + cc + '\'' +
                '}';
    }
}
