/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

public class Productos {
    private String Nombre;
        private String Descripcion;
        private float Precio; 
        public Productos (String Nombre, String Descripcion, float Precio){
            this.Nombre = Nombre;
            this.Descripcion = Descripcion;
            this.Precio = Precio;   
        }
        public String getNombre() {
                return Nombre;
        }
        public void setNombre(String Nombre) {
            this.Nombre = Nombre;
        }
        public String getDescripcion() {
            return Descripcion;
        }

        public void setDescripcion(String Descripcion) {
            this.Descripcion = Descripcion;
        }
        
        public float getPrecio() {
            return Precio;
        }

        public void setPrecio(float Precio) {
            this.Precio = Precio;
        }
        
}
