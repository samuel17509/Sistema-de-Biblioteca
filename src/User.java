public class User extends People {

    private String user = "SamuelAlvarezP";
    private int password;

    // Con este metodo obtenemos el usuario
    public String getuser() {
        return user;
    }

    // Con este metodo podemos modificar el usuario
    public void setuser(String user) {
        this.user = user;
    }

    // Con este metodo obtenemos la contraseña
    public int getpassword() {
        return password;
    }

    // Con este metodo modificamos la contraseña
    public void setpassword(int password) {
        this.password = password;
    }
}