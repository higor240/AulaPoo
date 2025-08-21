/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulapoo;

import java.util.Scanner;

/**
 *
 * @author Higor
 */
public class Conta {
    
    int cpf;
    String nome;
    double saldo;
    double limite;
    Scanner entrada = new Scanner(System.in);
    
    
    
    public void cadastrar(){
    
        System.out.println("Informe seu CPF:");
        this.cpf = entrada.nextInt();
        System.out.println("Informe seu NOME");
        this.nome = entrada.next();
        this.saldo = 0;
        this.limite = 200;
        System.out.println("Conta Criada com sucesso!");
    
    }
    public void depositar(){
        System.out.println("Informe o valor:");
        this.saldo += entrada.nextDouble();
        System.out.println("Deposito realizado!");
        
    }
    
    public void sacar(){
        System.out.println("Quanto desejar sacar?");
        this.saldo -= entrada.nextDouble();
        System.out.println("Saque realizado!");
    
    }
    public void transferir(){
        System.out.println("Informe o numero da conta de destino:");
        int conta = entrada.nextInt();
        System.out.println("Qual valor deseja transferir?");
        double valor = entrada.nextDouble();
        
        if(valor > this.saldo){
            System.out.println("Saldo insuficiente!!");
            
        }else{
            this.saldo -= valor;
            System.out.println("Transferencia concluida para a conta"+conta);
        
        
        }
    }
    
    public void mostrarDados(){
        System.out.println("CPF"+this.cpf);
        System.out.println("NOME"+this.nome);
        System.out.println("SALDO"+this.saldo);
        System.out.println("LIMITE"+this.limite);
        
    
    }
    
    
    
    
    
    
    
    
    
}
