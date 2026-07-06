/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USUARIO
 */
public class TesteoRNF01 {
    public static void testeoPoblado(Gestión_farmacia manager){
        System.out.println("--Inicio de poblacion de prueba--");
        for(int i=1; i<=2500;i++){
            String CodC="COMTest-"+i;
            String NomC="Medicamento Comercial "+i;
            double precioC = 10.0 + (i%100);
            int StockC = 50+(1%100);
            String labC="Laboratorio alfa "+(i%5);
            Medicamento Comercial = new Medicamento_comercial(CodC,NomC,precioC,StockC,labC);
            manager.Registrar_medicamento(Comercial);

        }
        
        for(int i=1; i<=2500;i++){
            String CodG="GENTest-"+i;
            String NomG="Medicamento Generico "+i;
            double precioG = 10.0 + (i%100);
            int StockG = 100+(1%20);
            Medicamento Generico = new Medicamento_genérico(CodG,NomG,precioG,StockG,"500mg");
            manager.Registrar_medicamento(Generico);

        }
        System.out.println("--Poblacion terminada (5000 medicamentos en total)--");
    }
}
