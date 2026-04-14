/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

public class Clientes {
        private String Nombre;
        private String Apellidos;
        private String Contraseña; 
        private int NIT;
        private Carrito Carrito;
        
        
        public Clientes (String Nombre, String Apellidos, String Contraseña, int NIT,Carrito Carrito){
            this.Nombre = Nombre;
            this.Apellidos = Apellidos;
            this.Contraseña = Contraseña;  
            this.NIT = NIT;
            this.Carrito = new Carrito();
        }
        public String getNombre() {
                return Nombre;
        }
        public void setNombre(String Nombre) {
            this.Nombre = Nombre;
        }
        public String getApellidos() {
            return Apellidos;
        }

        public void setApellidos (String Apellidos) {
            this.Apellidos = Apellidos;
        }
        
        public String getContraseña() {
            return Contraseña;
        }

        public void setContraseña (String Contraseña) {
            this.Contraseña = Contraseña;
        }
        public float getNIT() {
            return NIT;
        }

        public void setNIT(String Contraseña) {
            this.NIT = NIT;
        }
}
