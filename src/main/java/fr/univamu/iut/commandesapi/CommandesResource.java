package fr.univamu.iut.commandesapi;

import jakarta.ws.rs.*;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Path("/commandes")
public class CommandesResource {

    private static final List<Commandes> bddSimule = new ArrayList<>();
    private final Client client = ClientBuilder.newClient();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Commandes> getAll() {
        return bddSimule;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response creer(Commandes cmd) {
        for (LigneCommande l : cmd.getLignes()) {
            MenuBD m = client.target("http://localhost:3004/menus")
                    .path(String.valueOf(l.getMenuId()))
                    .request(MediaType.APPLICATION_JSON)
                    .get(MenuBD.class);

            l.setMenuNom(m.getNom());
            l.setPrixUnitaire(m.getPrixTotal());
            l.calculerSousTotal();
        }

        cmd.setDateCommande(LocalDateTime.now());
        cmd.calculerPrixTotal();
        cmd.setId(bddSimule.size() + 1);

        bddSimule.add(cmd);
        return Response.status(201).entity(cmd).build();
    }
}