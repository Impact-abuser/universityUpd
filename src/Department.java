public class Department {

    private String  name;
    private Faculty faculty;
    private Teacher head;
    private boolean isMain;

    public Department(String name, Faculty faculty, boolean isMain) {
        this.name    = name;
        this.faculty = faculty;
        this.isMain  = isMain;
        this.head    = null;
    }

    public boolean hasHead() { return head != null; }

    public String  getName()              { return name; }
    public void    setName(String name)   { this.name = name; }
    public Faculty getFaculty()           { return faculty; }
    public void    setFaculty(Faculty f)  { this.faculty = f; }
    public Teacher getHead()              { return head; }
    public void    setHead(Teacher head)  { this.head = head; }
    public boolean isMain()              { return isMain; }
    public void    setMain(boolean v)     { this.isMain = v; }

    @Override
    public String toString() {
        String h = hasHead() ? head.getFullName() : "нет заведующего";
        return "Кафедра: " + name + (isMain ? " [профилирующая]" : "")
             + " | Факультет: " + faculty.getName()
             + " | Зав.: " + h;
    }
}
