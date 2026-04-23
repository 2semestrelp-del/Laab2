/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modeloo;

/**
 *
 * @author prone
 */
public class usuario {
    public String user;
    public String password;
    public boolean activo;

    public usuario(String user, String password) {
        this.user = user;
        this.password = password;
        this.activo = true;
    }
}
