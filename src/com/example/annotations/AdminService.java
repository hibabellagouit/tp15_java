package com.example.annotations;

public class AdminService {

    @RequiresRole("ADMIN")
    public void supprimerUtilisateur() {
        System.out.println("Utilisateur supprimé !");
    }
}
