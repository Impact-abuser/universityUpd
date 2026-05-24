import java.util.ArrayList;
import java.util.List;

public class Student extends Person {

    private Group        group;
    private List<Person> parents;

    public Student(String lastName, String firstName, String middleName,
                   String gender, String passport, String address,
                   Group group) {
        super(lastName, firstName, middleName, gender, passport, address);
        this.group   = group;
        this.parents = new ArrayList<Person>();
    }

    public void    addParent(Person p) { parents.add(p); }
    public boolean hasParents()        { return !parents.isEmpty(); }

    public Group        getGroup()            { return group; }
    public void         setGroup(Group group) { this.group = group; }
    public List<Person> getParents()          { return parents; }

    public String toString() {
        return super.toString()
             + " | Группа: "        + group.getName()
             + " | Факультет: "     + group.getFaculty().getName()
             + " | Проф. кафедра: " + group.getMainDepartment().getName();
    }
}
