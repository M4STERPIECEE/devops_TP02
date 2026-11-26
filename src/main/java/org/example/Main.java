package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nom du propriétaire : ");
        String owner = scanner.nextLine();

        System.out.print("Montant initial : ");
        int amount = scanner.nextInt();

        Account account = new Account(owner, amount);

        int choice;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Voir le solde");
            System.out.println("2. Créditer le compte +");
            System.out.println("3. Débiter le compte");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Solde actuel : " + account.getAmount() + " Ariary");
                    break;

                case 2:
                    System.out.print("Montant à ajouter : ");
                    int credit = scanner.nextInt();
                    account.creditAccount(credit);
                    System.out.println("Nouveau solde : " + account.getAmount() + " Ariary");
                    break;

                case 3:
                    System.out.print("Montant à retirer : ");
                    int debit = scanner.nextInt();
                    account.debitAccount(debit);
                    System.out.println("Nouveau solde : " + account.getAmount() + " Ariary");
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide");
            }

        } while (choice != 0);

        scanner.close();
    }
}