package it.itsbio.monitordata;

import java.util.List;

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

@Path("/users")
@RequestScoped
public class UsersResource {

    @Inject
    UserStore userStore;
    @Inject
    DeviceStore deviceStore;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public void create(User user) {
        userStore.create(user);
    }

    @DELETE
    @Path("{id}")
    public void remove(@PathParam("id") long id) {
        userStore.findById(id).orElseThrow(() -> new NotFoundException());  // controlla che quello che cerchi esiste
        userStore.remove(id);
    }

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public User findById(@PathParam("id") long id){
        return userStore.findById(id).orElseThrow(() -> new NotFoundException());
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<User> findAll(){
        return userStore.findAll();
    }

    @PUT
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public User update(@PathParam("id") long id, UserUpdate userUpdate){

        userStore.findById(id).orElseThrow(() -> new NotFoundException());
        return userStore.update(id, userUpdate);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("{idUser}/devices")
    public Device createDevice(@PathParam("idUser") long idUser,Device deviceCreate) {
        var owner = userStore.findById(idUser).orElseThrow(() -> new NotFoundException());
        return deviceStore.createDevice(Device.from(deviceCreate, owner));
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("{idUser}/devices")
    public List<Device> findDevices(@PathParam("idUser") long idUser){
        return deviceStore.findByUserId(idUser);
    }
}
