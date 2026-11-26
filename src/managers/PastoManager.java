package managers;

import entities.Pasto;
import interfaces.CrudRepository;
import repositories.ManejoRepository;
import repositories.PastoRepository;

import java.util.ArrayList;
import java.util.Scanner;

public class PastoManager {
    public CrudRepository<Pasto, Integer> repository;

    public PastoManager(CrudRepository<Pasto, Integer> repository) {
        this.repository = repository;
    }

    public void list() {
        ArrayList<Pasto> pastos = this.repository.findAll();
        System.out.println("Listando pastos...");

        if (pastos.size() <= 0) {
            System.out.println("Nenhum pasto encontrado");
        }
        for (Pasto pasto: pastos) {
            System.out.println(pasto.pastoInfoFormated());
        }
    }

    public void create() {
        Scanner input = new Scanner(System.in);

        // Inputs
        System.out.print("Localização do pasto: ");
        String local = input.nextLine();

        System.out.print("Capacidade: ");
        int capacidade = input.nextInt();
        if (capacidade <= 0) {
            System.out.println("A capacidade deve ser maior que zero");
            return;
        }

        // Create
        Pasto pasto = new Pasto(local, capacidade);
        this.repository.insert(pasto);
    }

    public void remove() {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("ID do pasto: ");
        Integer idPasto = input.nextInt();

        // Remove
        this.repository.remove(idPasto);
    }
}
