package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Product;

public class Program {

	Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		List<Product> inventory = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		
		System.out.print(showMenu());
		
		boolean continuar = true;
		while (continuar != false) {
			int n = sc.nextInt();
			switch (n) {
			case 1: {
			}
			
			
			}
		}
		
	sc.close();	
	}

	private static String showMenu () {
		
		return String.format("--- INVENTORY MANAGER CLI ---%n1. Cadastrar Produto%n2. Listar Estoque%n3. Atualizar Produto%n4. Remover Produto%n5. Sair%n-----------------------------%nEscolha uma opção: ");
	}
	
	private void addProduct() {
		System.out.println("--- [NOVO CADASTRO] ---");
		System.out.print("Digite o nome do produto: ");
		String name = sc.nextLine();
		
		System.out.print("Digite o preço unitário: ");
		double price = sc.nextDouble();
		
		System.out.print("Digite a quantidade em estoque: ");
		int quantity = sc.nextInt();
		
		
		
	}
	
	
}
