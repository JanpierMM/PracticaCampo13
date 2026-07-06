/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package App;
import Modelo.Medicamento;
import Modelo.Medicamento_comercial;
import Modelo.Medicamento_genérico;
import Modelo.Gestión_farmacia;
import Interfaces.Vendible;
import Modelo.Autenticación;
import Modelo.TesteoRNF01;
import java.util.Scanner;
/**
 *
 * @author Andrea Risco
 */
public class Sana_sana {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        Autenticación Auth= new Autenticación();
        boolean entrada = false;
        
        do{
            System.out.println("Ingrese su Usuario");
            String UsuarioN=Sc.nextLine().trim();
            System.out.println("Ingrese su contraseña");
            String PasswordInit= Sc.nextLine().trim();
            try{
               entrada = Auth.Iniciar_sesión(UsuarioN,PasswordInit);
            }catch(Exception e){
                System.out.println("Error detectado: "+e.getMessage());
            }finally{
                
            }
            
        }while(!entrada);
        Gestión_farmacia Manager = new Gestión_farmacia(Auth);
        int Option=0;
        boolean valido=false;
        do{
            while(!valido){
                System.out.println("\n Sana sana ");
                System.out.println("1. Registrar medicamento comercial ");
                System.out.println("2. Registra medicamento genérico ");
                System.out.println("3. Mostrar inventario completo ");
                System.out.println("4. Calcular el total de IGV ");
                System.out.println("5. Aplicar oferta por código ");
                System.out.println("6. Reporte de ofertas activas ");
                System.out.println("7. Conteo por tipo de producto");
                System.out.println("8. Alerta de stock ");
                System.out.println("9. Gestión de disponibilidad");
                System.out.println("10. Editar producto");
                System.out.println("11. Ocultar producto");
                System.out.println("12. Realizar Venta");
                System.out.println("20. Testeo RNF01(poblacion 5k medicamentos)");
                
                System.out.println("0. Cerrar sesion");
            
                try{
                    System.out.println("Seleccionar una opción ");
                    Option = Sc.nextInt();
                    valido=true;
                    Sc.nextLine();
                    switch (Option){
                        case 1:
                            System.out.println("Ingresar código del medicamento comercial");
                            String Código_c = Sc.nextLine();
                            if(Manager.Verificación_código_existente(Código_c)){System.out.println ("El código " + Código_c + " ya está registrado"); break;}
                            System.out.println(" Nombre  ");
                            String Nombre_c = Sc.nextLine();
                            System.out.println(" Precio  ");
                            String Precio_c = Sc.nextLine();
                            System.out.println(" Stock  ");
                            int Stock_c=Sc.nextInt();
                            Sc.nextLine();
                            System.out.println(" Laboratorio  ");
                            String Lab_c = Sc.nextLine();
                            Medicamento Comercial = new Medicamento_comercial(Código_c, Nombre_c, Double.parseDouble(Precio_c), Stock_c, Lab_c);
                            Manager.Registrar_medicamento(Comercial);
                             break;
                        case 2:
                            System.out.println("Ingresar código del medicamento genérico ");
                            String Código_g = Sc.nextLine();
                            if(Manager.Verificación_código_existente(Código_g)){System.out.println ("El código " + Código_g + " ya está registrado"); break;}
                            System.out.println(" Nombre  ");
                            String Nombre_g = Sc.nextLine();
                            System.out.println(" Precio  ");
                            String Precio_g = Sc.nextLine();
                            System.out.println(" Stock  ");
                            int Stock_g=Sc.nextInt();
                            Sc.nextLine();
                            System.out.println("Concentración ");
                            String Conc_g = Sc.nextLine();
                            Medicamento Genérico =  new Medicamento_genérico(Código_g, Nombre_g, Double.parseDouble(Precio_g), Stock_g, Conc_g);
                            Manager.Registrar_medicamento(Genérico);
                            break;
                        case 3: 
                            Manager.Listar_inventario();
                            break;
                        case 4:
                            System.out.println("Total de IGV de almacén en S/. " + Manager.IGV_total());
                            break;
                        case 5:
                            System.out.print("Ingrese el código para aplicar oferta  ");
                            String Buscar_código = Sc.nextLine();
                            Medicamento Med_encontrado = Manager.Buscar_by_código(Buscar_código);
                            if (Med_encontrado instanceof Vendible){
                                System.out.println (((Vendible)Med_encontrado).Aplicar_oferta());
                            }
                            else{System.out.println("Medicamento no encontrado o no admite ofertas.");}
                            break;
                        case 6:
                            System.out.println(Manager.Mostrar_meds_with_oferta());
                            break;
                        case 7:
                            Manager.Contar_by_tipo();
                            break;
                        case 8:
                            System.out.println(Manager.Alerta_stock());
                            break;
                        case 9:
                            System.out.print("Ingrese el código del medicamento a evaluar ");
                            String Code_eval =Sc.nextLine();
                            boolean Procesado = Manager.Sincronizar_disponibilidad(Code_eval);
                            if (Procesado){
                                System.out.println("  Catálogo actualizado con éxito");
                            }
                            else {System.out.println("  No se realizaron cambios en el catálogo");}
                            break;
                        case 10:
                            System.out.println("Ingrese el codigo del medicamento a editar ");
                            String CodMedit=Sc.nextLine();
                            Medicamento med_Encontrado=Manager.Buscar_by_código(CodMedit);
                            System.out.println(med_Encontrado.Mostrar_datos());
                            try{
                                System.out.println("Ingrese el nuevo Stock: ");
                                int newStock = Sc.nextInt();
                                System.out.println("Ingrese el nuevo Precio: ");
                                double newPrecio = Sc.nextDouble();
                                med_Encontrado.setPrecio(newPrecio);
                                med_Encontrado.setStock(newStock);
                            }catch(Exception e){
                                System.out.println("Rellene los campos Correctamente");
                                break;
                            }finally{
                                System.out.println("Volviendo a las opciones.....");
                            }
                            break;
                        case 11:
                            System.out.println("Ingrese el codigo del medicamento a Ocultar ");
                            try{
                                String CodMeOcultar=Sc.nextLine();
                                Medicamento med_Encont=Manager.Buscar_by_código(CodMeOcultar);
                                System.out.println(med_Encont.Mostrar_datos());
                                med_Encont.setDisponibilidad(false);
                                System.out.println("El producto " + med_Encont.getNombre() 
                                + " A sido ocultado (" 
                                + med_Encont.getStock() + " unidades)");
                            }catch(Exception e){
                                System.out.println("Codigo No encontrado "+e.getMessage());
                            }
                            break;
                        case 12:
                            try{
                                System.out.println("Ingresa el codigo del medicamento");
                                String codVenta=Sc.nextLine();
                                Medicamento med_EncontVenta=Manager.Buscar_by_código(codVenta);
                                System.out.println(med_EncontVenta.Mostrar_datos());
                                System.out.println("Ingresa la cantidad");
                                int cantVenta=Sc.nextInt();
                                Manager.Realizar_venta(codVenta, cantVenta);
                            }catch(Exception e){
                                System.out.println("Rellene bien los campos");
                                break;
                            }
                            break;
                        case 20:
                            TesteoRNF01.testeoPoblado(Manager);
                            break;
                        case 0://Podria cambiarse a case 0: posiblemente(lo veo mejor en case 0)
                            System.out.println("Saliendo del programa .......");
                            Auth.Cerrar_sesión();
                            System.exit(0);
                        default:
                            
                    }
                }catch(Exception e){
                    System.out.println("Elija una opcion valida");
                    Sc.nextLine();
                    valido=false;
                }finally{
                    valido=false;
                }
            }
        }
        while (Option !=0);
    }
}
