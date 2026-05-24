import java.util.ArrayList;
import java.util.List;

public class Group {

    private String        name;
    private Faculty       faculty;
    private Department    mainDepartment;
    private Student       monitor;
    private List<Student> students;

    public Group(String name, Faculty faculty, Department mainDepartment) {
        this.name           = name;
        this.faculty        = faculty;
        this.mainDepartment = mainDepartment;
        this.monitor        = null;
        this.students       = new ArrayList<Student>();
    }

    public void    addStudent(Student s) { students.add(s); }
    public boolean hasMonitor()          { return monitor != null; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Faculty  getFaculty()  { return faculty; }
    public void setFaculty(Faculty f)  { this.faculty = f; }
    public Department getMainDepartment()  { return mainDepartment; }
    public void  setMainDepartment(Department d) { this.mainDepartment = d; }
    public Student getMonitor() { return monitor; }
    public void setMonitor(Student monitor) { this.monitor = monitor; }
    public List<Student> getStudents() { return students; }

    public String toString() {
        String mon = hasMonitor() ? monitor.getFullName() : "нет старосты";
        return "Группа: " + name
             + " | Факультет: "     + faculty.getName()
             + " | Проф. кафедра: " + mainDepartment.getName()
             + " | Староста: "      + mon;
    }
}
