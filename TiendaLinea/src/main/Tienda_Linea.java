
package main;

import java.util.ArrayList;
import java.util.List;

public class Tienda_Linea {
    private String Nombre ;
        private String URL;
        private String Telefono;
        private List<Clientes> Clientes;
        public Tienda_Linea(String Nombre, String URL) {
            this.Nombre = Nombre;
            this.URL = URL;
        }
        
        public Tienda_Linea (String Nombre ,String URL,String Telefono) {
            this.Nombre = Nombre;
            this.URL = URL;
            this.Telefono = Telefono;
            Clientes = new ArrayList<>();
        }
        public String getNombret() {
                return Nombre;
        }
        public void setNombret(String Nombre) {
            this.Nombre = Nombre;
        }
        public String getURL() {
                return URL;
        }
        public void setURL(String URL) {
            this.URL = URL;
        }
        public String getTelefono() {
                return Telefono;
        }
        public void setTelefono(String Telefono) {
            this.Telefono = Telefono;
        }
        
}
