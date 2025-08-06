 import java.util.Scanner;

class Pet {
    private final String name;

    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class PetMachine {
    public void takeAShower() {
        System.out.println("Dando banho no pet...");
    }

    public void addWater() {
        System.out.println("Água adicionada à máquina.");
    }

    public void addShampoo() {
        System.out.println("Shampoo adicionado à máquina.");
    }

    public int getWater() {
        return 2; // Simulando valor
    }

    public int getShampoo() {
        return 1; // Simulando valor
    }

    public boolean hasPet() {
        return true; // Simulando que tem pet
    }

    public void setPet(Pet pet) {
        System.out.println("Pet " + pet.getName() + " foi adicionado.");
    }

    public void removePet() {
        System.out.println("Pet removido da máquina.");
    }

    public void wash() {
        System.out.println("Máquina sendo limpa...");
    }
}

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final PetMachine petMachine = new PetMachine();

    public static void main(String[] args) {
        int option;

        do {
            System.out.println("\n=== Escolha uma das opções ===");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 - Abastecer a máquina com água");
            System.out.println("3 - Abastecer a máquina com shampoo");
            System.out.println("4 - Verificar água da máquina");
            System.out.println("5 - Verificar shampoo da máquina");
            System.out.println("6 - Verificar se tem pet no banho");
            System.out.println("7 - Colocar pet na máquina");
            System.out.println("8 - Retirar pet da máquina");
            System.out.println("9 - Limpar a máquina");
            System.out.println("0 - Sair");

            option = scanner.nextInt();

            switch (option) {
                case 1 -> petMachine.takeAShower();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();
                case 6 -> checkIfHasPetInMachine();
                case 7 -> setPetInPetMachine();
                case 8 -> petMachine.removePet();
                case 9 -> petMachine.wash();
                case 0 -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção inválida, tente novamente.");
            }

        } while (option != 0);
    }

    private static void setWater() {
        System.out.println("Tentando colocar água na máquina...");
        petMachine.addWater();
    }

    private static void setShampoo() {
        System.out.println("Tentando colocar shampoo na máquina...");
        petMachine.addShampoo();
    }

    private static void verifyWater() {
        int water = petMachine.getWater();
        System.out.println("A máquina está com " + water + " litro(s) de água.");
    }

    private static void verifyShampoo() {
        int shampoo = petMachine.getShampoo();
        System.out.println("A máquina está com " + shampoo + " litro(s) de shampoo.");
    }

    private static void checkIfHasPetInMachine() {
        boolean hasPet = petMachine.hasPet();
        System.out.println(hasPet ? "Tem pet na máquina." : "Não tem pet na máquina.");
    }

    private static void setPetInPetMachine() {
        String name = "";
        while (name == null || name.trim().isEmpty()) {
            System.out.print("Digite o nome do pet: ");
            name = scanner.next();
        }
        Pet pet = new Pet(name);
        petMachine.setPet(pet);
        System.out.println("O pet " + pet.getName() + " foi colocado na máquina.");
    }
}