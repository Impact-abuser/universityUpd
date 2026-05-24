public class Person {

    private String lastName;
    private String firstName;
    private String middleName;
    private String gender;
    private String passport;
    private String address;

    public Person(String lastName, String firstName, String middleName,
                  String gender, String passport, String address) {
        this.lastName   = lastName;
        this.firstName  = firstName;
        this.middleName = middleName;
        this.gender     = gender;
        this.passport   = passport;
        this.address    = address;
    }

    public String getFullName() {
        return lastName + " " + firstName + " " + middleName;
    }

    public String getLastName()   { return lastName; }
    public String getFirstName()  { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getGender()     { return gender; }
    public String getPassport()   { return passport; }
    public String getAddress()    { return address; }

    public void setLastName(String name)   { this.lastName = name; }
    public void setFirstName(String name)  { this.firstName = name; }
    public void setMiddleName(String name) { this.middleName = name; }
    public void setGender(String name)     { this.gender = name; }
    public void setPassport(String name)   { this.passport = name; }
    public void setAddress(String name)    { this.address = name; }

    @Override
    public String toString() {
        return getFullName() + " | " + gender + " | паспорт: " + passport + " | адрес: " + address;
    }
}
