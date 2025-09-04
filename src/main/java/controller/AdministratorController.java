package controller;

import entity.Administrator;
import entity.Animal;
import entity.Client;
import entity.Employee;
import entity.function.Vet;
import entity.function.Zookeeper;
import repository.AdministratorRepository;
import repository.VetRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public class AdministratorController {
    private AdministratorRepository administratorRepository;
    private VetRepository vetRepository;

    public Optional<Employee> findById(Long id){
        return administratorRepository.findEmployeeById(id);
    }

    public String registerAnimal (Animal animal){
        animal.getName();
        animal.getAge();
        animal.getRace();
        animal.getTypeSexual();

        return administratorRepository.save(String.valueOf(animal));
    }

    public Employee designVetOrZookeeper (Animal animal, Employee employee, Vet vet, Zookeeper zookeeper){
        if (employee.equals(vet)){
            vet.takeCareAnimal();
        }

        if (employee.equals(zookeeper)){
            zookeeper.treatAnimal();
        }

        return employee;
    }

    public Optional<Vet> registerMedicalAppointments (Vet vet, Animal animal){
        System.out.println("Data de agendamento:");
        LocalDateTime appointment = LocalDateTime.now().plusDays(2);

        System.out.println("Informações do animal:");
        animal.getName();
        animal.getAge();
        animal.getTypeSexual();
        animal.getRace();

        return vetRepository.getAppointment();
    }

    public Employee sellTickets(Client client){
        if (client.getAge() < 10){
            System.out.println("Meia entrada");
        } else if (client.getAge() >= 11 && client.getAge() < 60) {
            System.out.println("Entrada inteira.");
        } else {
            System.out.println("Entrada preferencial");
        }

        return null;
    }
}
