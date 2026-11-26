package managers;

import entities.Vaca;
import interfaces.CrudRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VacaManager {
    public CrudRepository<Vaca, Integer> repository;

    public VacaManager(CrudRepository<Vaca, Integer> repository) {
        this.repository = repository;
    }

    public List<Vaca> listVacas() {
        List<Vaca> vacas = this.repository.findAll();
        return vacas;
    }

    public Vaca getVaca(int id) {
        Vaca vaca = this.repository.findById(id);
        return vaca;
    }

    // Main flux
    public void registerVaca(Vaca vaca) {

        // Create
        this.repository.insert(vaca);
    }

    public void removeVaca() {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("ID da animal: ");
        Integer idVaca = input.nextInt();

        // Remove
        this.repository.remove(idVaca);
    }
}
