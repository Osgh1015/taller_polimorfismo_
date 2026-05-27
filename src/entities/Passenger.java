package entities;

public class Passenger {

    private String id;
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String phone;
    private String passport;
    private String nationality;

    public Passenger(String id, String firstName, String lastName, int age,
                     String email, String phone, String passport, String nationality) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.phone = phone;
        this.passport = passport;
        this.nationality = nationality;
    }

    public String getId()          { return id; }
    public String getFirstName()   { return firstName; }
    public String getLastName()    { return lastName; }
    public int getAge()            { return age; }
    public String getEmail()       { return email; }
    public String getPhone()       { return phone; }
    public String getPassport()    { return passport; }
    public String getNationality() { return nationality; }

    public void setFirstName(String firstName)     { this.firstName = firstName; }
    public void setLastName(String lastName)       { this.lastName = lastName; }
    public void setAge(int age)                    { this.age = age; }
    public void setEmail(String email)             { this.email = email; }
    public void setPhone(String phone)             { this.phone = phone; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    @Override
    public String toString() {
        return "=== DATOS DEL PASAJERO ===" +
                "\n  Cedula       : " + id +
                "\n  Nombres      : " + firstName + " " + lastName +
                "\n  Edad         : " + age + " anios" +
                "\n  Email        : " + email +
                "\n  Telefono     : " + phone +
                "\n  Pasaporte    : " + passport +
                "\n  Nacionalidad : " + nationality;
    }
}