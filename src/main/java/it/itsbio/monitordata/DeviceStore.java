package it.itsbio.monitordata;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@RequestScoped
public class DeviceStore {

    @Inject
    private EntityManager er;

    @Transactional
    public Device createDevice(Device device) {
        er.persist(device); // persist aggiunge uno user
        er.flush();
        return er.find(Device.class, device.getId());
    }

    public Optional<Device> findById(long id) {
        Device result = er.find(Device.class,id);
        return result == null ? Optional.empty() : Optional.of(result);
    }

    public void remove(Long id){
        er.remove(er.find(Device.class,id));
    }

    @Transactional
    public Device updateDevice (long id, DeviceUpdate deviceUpdate) {
        Device result = er.find(Device.class,id);
        result.updateDevi(deviceUpdate);
        return er.merge(result);
    }

    public List<Device> findAllDevice() {
       return er.createQuery("select e from Device e order by e.name", 
        Device.class)
       .getResultList();
    }


    public List<Device> findByUserId(long idUser) {
       return er.createQuery("select e from Device e Where e.owner.id", Device.class)
       .setParameter("idUser",idUser)
       .getResultList();
    }

}
