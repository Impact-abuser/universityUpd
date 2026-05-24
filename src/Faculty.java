import java.util.ArrayList;
import java.util.List;

public class Faculty {

    private String           name;
    private List<Department> departments;
    private List<Group>      groups;

    public Faculty(String name) {
        this.name        = name;
        this.departments = new ArrayList<Department>();
        this.groups      = new ArrayList<Group>();
    }

    public void addDepartment(Department d) { departments.add(d); }
    public void addGroup(Group g)           { groups.add(g); }

    public String           getName()        { return name; }
    public void             setName(String n){ this.name = n; }
    public List<Department> getDepartments() { return departments; }
    public List<Group>      getGroups()      { return groups; }

    public String toString() { return "Факультет: " + name; }
}
