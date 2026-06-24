package it.itsbio.monitordata;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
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
}
