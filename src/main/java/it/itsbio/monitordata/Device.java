package it.itsbio.monitordata;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Device {

    public static enum Type {
        ARDUINO, SMARTH_WATCH, SMART_PHONE
    }

    @Id
    @GeneratedValue
    private long id;
    private String name;
    private String code;
    @Enumerated(EnumType.STRING)
    private Type type;

    public Device(long id, String name, String code, Type type) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.type = type;
    }

    public Device() {
        
    }

    @ManyToOne
    private User owner;
    

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + (int) (this.id ^ (this.id >>> 32));
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Device other = (Device) obj;
        return this.id == other.id;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Device{");
        sb.append("id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", code=").append(code);
        sb.append(", type=").append(type);
        sb.append('}');
        return sb.toString();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public void updateDevi(DeviceUpdate deviceUpdate) {
        this.setName(deviceUpdate.name());
    }

    public static Device from(Device deviceCreate, User owner) {
       Device device = new Device();
       device.setName (deviceCreate.getName());
       device.setCode (deviceCreate.getCode());
       device.setType (deviceCreate.getType());
       device.setOwner(owner);
       return device;
    }

}
