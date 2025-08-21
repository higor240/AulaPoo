/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aulapoo;

import java.util.Scanner;

/**
 *
 * @author Higor
 */
public class AulaPoo {

    public static void main(String[] args) {
        
        Conta conta = new Conta();
        int op;
        Scanner entrada = new Scanner(System.in);
    do {
        System.out.println("Bem vindo!!");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("4 - Transferir");
        System.out.println("5 - Mostrar dados");
        System.out.println("6 - Sair");
        op = entrada.nextInt();
        
            if(op < 1 || op > 6){
                System.out.println("Digite uma opcao valida!");
            
            }else if(op == 1){
                conta.cadastrar();
            }else if(op == 2){
                conta.depositar();
            }else if(op == 3){
                conta.sacar();
            }else if(op == 4){
                conta.transferir();
            }else if (op == 5){
                conta.mostrarDados();
            }
        
    }while(op !=6);
    
    
    
    }
    
}
