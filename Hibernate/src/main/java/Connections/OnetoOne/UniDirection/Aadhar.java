package Connections.OnetoOne.UniDirection;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Aadhar {
    @Id
    private long ano;
    private String fatherName;
    private String dob;
    private long phone;
    private String address;

    public long getAno() {
        return ano;
    }

    public void setAno(long ano) {
        this.ano = ano;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Aadhar{" +
                "ano=" + ano +
                ", fatherName='" + fatherName + '\'' +
                ", dob='" + dob + '\'' +
                ", phone=" + phone +
                ", address='" + address + '\'' +
                '}';
    }
}
