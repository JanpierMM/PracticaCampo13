/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import org.mindrot.jbcrypt.BCrypt;
public class Usuario {
  public enum Rol{
      Administrador, Cajero,Almacenero
  }
  private String Nombre_usuario;
  private String Contraseña;
  private Rol Rol;
  public Usuario(String Nombre_usuario, String Contraseña,Rol Rol){
      this.Nombre_usuario=Nombre_usuario;
      this.Contraseña=Contraseña;
      this.Rol=Rol;    
  }
  public String getNombre_usuario(){return Nombre_usuario;}
  public Rol getRol(){return Rol;}
  public boolean Autentificar(String Usuario, String Clave){
      return this.Nombre_usuario.equals(Usuario)&& VerificarPassword(Clave,Contraseña);
  }
  public static String HashContraseña(String Contraseña){
        return BCrypt.hashpw(Contraseña, BCrypt.gensalt(12));
  }
  public boolean VerificarPassword(String PasswordIngresa,String passwordGuardado){
      return BCrypt.checkpw(PasswordIngresa, Contraseña);
  }
  @Override 
  public String toString(){
      return "Usuario  " + Nombre_usuario + "Rol  "+ Rol;
  }
}