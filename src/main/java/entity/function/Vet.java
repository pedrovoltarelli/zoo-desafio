package entity.function;

import entity.Employee;

import java.time.LocalDateTime;

public class Vet extends Employee {

    public Vet(Long id, String name, String email, String password, LocalDateTime startedAt, LocalDateTime finishedAt) {
        super(id, name, email, password, startedAt, finishedAt);
    }

    public void takeCareAnimal(){}
}
