package controller;

import entity.Animal;
import repository.VetRepository;

public class VetController {

    private VetRepository repository;

    public void typeOfTreatment(Animal animal){
        if (animal.equals("Doente")){
            repository.giveMedicine();

            repository.giveInjection();
        } else if (animal.equals("Machucado")) {
            repository.haveSurgery();
        } else {
            System.out.println("Animal está bem.");
        }
    }
}
