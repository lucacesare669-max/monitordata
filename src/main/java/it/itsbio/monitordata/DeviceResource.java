package it.itsbio.monitordata;

import java.util.List;

import it.itsbio.monitordata.devicedata.boundary.DeviceDataCreate;
import it.itsbio.monitordata.devicedata.control.DeviceDataStore;
import it.itsbio.monitordata.devicedata.entity.DeviceData;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/devices")
@RequestScoped
public class DeviceResource {

    @Inject
    DeviceStore deviceStore;

    @Inject
    DeviceDataStore deviceDataStore;

    

    @DELETE
    @Path("{id}")
    public void remove(@PathParam("id") long id) {
        deviceStore.findById(id).orElseThrow(() -> new NotFoundException());  // controlla che quello che cerchi esiste
        deviceStore.remove(id);
    }

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Device findById(@PathParam("id") long id){
        return deviceStore.findById(id).orElseThrow(() -> new NotFoundException());
    }

    

    @PUT
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Device updateDevice(@PathParam("id") long id, DeviceUpdate deviceUpdate){

        deviceStore.findById(id).orElseThrow(() -> new NotFoundException());
        return deviceStore.updateDevice(id, deviceUpdate);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{deviceId}/data")
    public DeviceData createData(@PathParam("deviceId") long deviceId, DeviceDataCreate deviceDataCreate) {
        
        var device = deviceStore.findById(deviceId).orElseThrow(() -> new NotFoundException());
        return deviceDataStore.create(DeviceData.from(deviceDataCreate, device));
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("{deviceId}/data")
    public List<DeviceData> findDataByDeviceId(@PathParam("deviceId") long deviceId) {
        deviceStore.findById(deviceId).orElseThrow(() -> new NotFoundException());
        return deviceDataStore.findByDeviceId(deviceId);
    }
}
