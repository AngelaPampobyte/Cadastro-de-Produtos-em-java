/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cadastroprodutos;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Angela
 */
public class CadastroProdutos {

   
    public static void main(String[] args) {
     
        
         Scanner s = new Scanner (System.in);
        
        //Operation 	Method	Example
//Create	new ArrayList<>()	ArrayList<String> list = new ArrayList<>();
//Add	add(element)	list.add("Java");
//Access	get(index)	String s = list.get(0);
//Modify	set(index, newVal)	list.set(0, "Python");
//Remove	remove(index)	list.remove(0);
//Size	size()	int count = list.size();
           int i;
           int count = 1;
        ArrayList<Produtos> listaprod = new ArrayList<>();
        
        System.out.println("Deseja cadastrar mais produtos? sim nao");
         String decisao = s.nextLine();
         
         while (!decisao.equals("nao")) {
             
             Produtos p = new Produtos();
             
             System.out.println("digite o nome");
             p.setNome(s.nextLine());
             s.nextLine();
             System.out.println("digite a quantidade encomendada");
             p.setQuantidade(s.nextInt());
             System.out.println("digite a categoria do produto (café da manhã, sobremesa..)");
             p.setCategoria(s.next());
             s.nextLine();
             System.out.println("digite o valor. ex 3,50'");
             p.setPreco(s.nextDouble());
             
             
             
              count = listaprod.size();
             p.setId(count);
             listaprod.add(p);
             
             System.out.println(" "+(count+1)+" intens adicionados com sucesso.");
             System.out.println("deseja continuar?");
             decisao = s.next();
         }

         
              System.out.println("café da manhã: ");     
              
               
                 
                    
                      for (i = 0; i <= count; i++) {
                         Produtos p = listaprod.get(i);
                          if (p.getCategoria().contains("cafe")) {
                              p.imprimirprod();
                          }
                      }
                      
                                        
                       
                  
                    System.out.println("bebida : "); 
                    
                      for (i = 0; i <= count; i++) {
                         Produtos p = listaprod.get(i);
                          if (p.getCategoria().contains("bebida")) {
                              p.imprimirprod();
                          }
                      }
                      
                                        
                       
                  System.out.println(" sobremesas :");
                 
                    
                      for (i = 0; i <= count; i++) {
                         Produtos p = listaprod.get(i);
                          if (p.getCategoria().contains("sobremesa")) {
                              p.imprimirprod();
                          }
                      }
                      
                                        
                      
                  
              //    for (Produtos p: listaprod) {
                //  if (p.getCategoria().contains("cafe")) {
                  // p.imprimirprod();
                                        
                 //}
              
              //for (Produtos p: listaprod) {
                 // if (p.getCategoria().contains("cafe")) {
                     // p.imprimirprod();
                      
                  
                 
                     // p.imprimirprod();
                      
                  
       
                     

    }
               
            
                 
                 
                  
              //for (Produtos p: listaprod) {
                 // if (p.getCategoria().contains("cafe")) {
                     // p.imprimirprod();
                      
                  
                 
                     // p.imprimirprod();
                      
                  
       
                     

   // }  

    }



    

