package repository;

import entity.function.Vet;

import java.util.Optional;

public interface VetRepository {

    Optional<Vet> giveInjection();

    Optional<Vet> giveMedicine();

    Optional<Vet> haveSurgery();

    Optional<Vet> getAppointment();
}
