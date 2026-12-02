package school.sptech;

public class Main {

    public static void main(String[] args) {
        // Não posso criar uma instância de Pet
        // Pet pet01 = new Pet("Princesa", 14, 7.0, 0.3);
        Pet cachorro01 = new Cachorro("Caramelo", 5, 10.0, 1.0, true);
        Pet cachorro02 = new Cachorro("Duck", 5, 12.0, 1.0, true);
        Pet gato01 = new Gato("Mia", 4, 5.0, 0.45, true);

        Petshop petshop = new Petshop("SPPet");
        petshop.receberPet(cachorro01);
        petshop.receberPet(cachorro02);
        petshop.receberPet(gato01);
        petshop.alimentarPets();
    }
}
