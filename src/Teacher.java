import java.util.ArrayList;
import java.util.List;

public class Teacher extends Person {

    private Department department;
    private String     position;

    public Teacher(String lastName, String firstName, String middleName,
                   String gender, String passport, String address,
                   Department department, String position) {
        super(lastName, firstName, middleName, gender, passport, address);
        this.department = department;
        this.position   = position;
    }

    public boolean isHead() {
        return department.getHead() == this;
    }

    public List<Student> getStudentChildren(List<Student> allStudents) {
        List<Student> children = new ArrayList<Student>();
        for (int i = 0; i < allStudents.size(); i++) {
            Student s = allStudents.get(i);
            List<Person> parents = s.getParents();
            for (int j = 0; j < parents.size(); j++) {
                if (parents.get(j).getPassport().equals(this.getPassport())) {
                    children.add(s);
                    break;
                }
            }
        }
        return children;
    }

    public Department getDepartment()            { return department; }
    public void       setDepartment(Department d){ this.department = d; }
    public String     getPosition()              { return position; }
    public void       setPosition(String pos)    { this.position = pos; }

    public String toString() {
        return super.toString()
             + " | Должность: "  + position
             + " | Кафедра: "    + department.getName()
             + " | Факультет: "  + department.getFaculty().getName();
    }
}
