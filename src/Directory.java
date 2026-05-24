import java.util.ArrayList;
import java.util.List;

public class Directory {

    private List<Person>     people;
    private List<Student>    students;
    private List<Teacher>    teachers;
    private List<Department> departments;
    private List<Group>      groups;
    private List<Faculty>    faculties;

    public Directory() {
        people      = new ArrayList<Person>();
        students    = new ArrayList<Student>();
        teachers    = new ArrayList<Teacher>();
        departments = new ArrayList<Department>();
        groups      = new ArrayList<Group>();
        faculties   = new ArrayList<Faculty>();
    }

    public void addPerson(Person p)         { people.add(p); }
    public void addStudent(Student s)       { students.add(s); }
    public void addTeacher(Teacher t)       { teachers.add(t); }
    public void addDepartment(Department d) { departments.add(d); }
    public void addGroup(Group g)           { groups.add(g); }
    public void addFaculty(Faculty f)       { faculties.add(f); }

    public List<Person>     getPeople()      { return people; }
    public List<Student>    getStudents()    { return students; }
    public List<Teacher>    getTeachers()    { return teachers; }
    public List<Department> getDepartments() { return departments; }
    public List<Group>      getGroups()      { return groups; }
    public List<Faculty>    getFaculties()   { return faculties; }

    public List<Student> getStudentsSortedBy(String by) {
        List<Student> sorted = new ArrayList<Student>(students);
        sortStudents(sorted, by);
        return sorted;
    }

    public List<Student> getStudentsWithoutParents(String by) {
        List<Student> result = new ArrayList<Student>();
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            if (!s.hasParents()) {
                result.add(s);
            }
        }
        sortStudents(result, by);
        return result;
    }

    private void sortStudents(List<Student> list, String by) {
        // Сортировка пузырьком — простой алгоритм без Comparator
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - 1 - i; j++) {
                String a = getSortKeyStudent(list.get(j),     by);
                String b = getSortKeyStudent(list.get(j + 1), by);
                if (a.compareTo(b) > 0) {
                    Student tmp = list.get(j);
                    list.set(j,     list.get(j + 1));
                    list.set(j + 1, tmp);
                }
            }
        }
    }

    private String getSortKeyStudent(Student s, String by) {
        if (by.equals("name")) {
            return s.getLastName();
        } else if (by.equals("faculty")) {
            return s.getGroup().getFaculty().getName();
        } else if (by.equals("group")) {
            return s.getGroup().getName();
        } else if (by.equals("department")) {
            return s.getGroup().getMainDepartment().getName();
        } else {
            return s.getLastName();
        }
    }

    public List<Teacher> getTeachersSortedBy(String by) {
        List<Teacher> sorted = new ArrayList<Teacher>(teachers);
        for (int i = 0; i < sorted.size() - 1; i++) {
            for (int j = 0; j < sorted.size() - 1 - i; j++) {
                String a = getSortKeyTeacher(sorted.get(j),     by);
                String b = getSortKeyTeacher(sorted.get(j + 1), by);
                if (a.compareTo(b) > 0) {
                    Teacher tmp = sorted.get(j);
                    sorted.set(j,     sorted.get(j + 1));
                    sorted.set(j + 1, tmp);
                }
            }
        }
        return sorted;
    }

    private String getSortKeyTeacher(Teacher t, String by) {
        if (by.equals("name")) {
            return t.getLastName();
        } else if (by.equals("faculty")) {
            return t.getDepartment().getFaculty().getName();
        } else if (by.equals("department")) {
            return t.getDepartment().getName();
        } else {
            return t.getLastName();
        }
    }

    public List<Teacher> getAllHeads() {
        List<Teacher> heads = new ArrayList<Teacher>();
        for (int i = 0; i < departments.size(); i++) {
            Department d = departments.get(i);
            if (d.hasHead()) {
                heads.add(d.getHead());
            }
        }
        return heads;
    }

    public List<Group> getGroupsWithoutMonitor() {
        List<Group> result = new ArrayList<Group>();
        for (int i = 0; i < groups.size(); i++) {
            Group g = groups.get(i);
            if (!g.hasMonitor()) {
                result.add(g);
            }
        }
        return result;
    }

    public List<Department> getDepartmentsWithoutHead() {
        List<Department> result = new ArrayList<Department>();
        for (int i = 0; i < departments.size(); i++) {
            Department d = departments.get(i);
            if (!d.hasHead()) {
                result.add(d);
            }
        }
        return result;
    }

    public List<Student> getChildrenOfParent(Person parent) {
        List<Student> children = new ArrayList<Student>();
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            List<Person> parents = s.getParents();
            for (int j = 0; j < parents.size(); j++) {
                if (parents.get(j).getPassport().equals(parent.getPassport())) {
                    children.add(s);
                    break;
                }
            }
        }
        return children;
    }

    public List<Teacher> getTeachersWithStudentChildren() {
        List<Teacher> result = new ArrayList<Teacher>();
        for (int i = 0; i < teachers.size(); i++) {
            Teacher t = teachers.get(i);
            if (!t.getStudentChildren(students).isEmpty()) {
                result.add(t);
            }
        }
        return result;
    }

    public Person findPersonByName(String lastName) {
        for (int i = 0; i < people.size(); i++) {
            Person p = people.get(i);
            if (p.getLastName().equalsIgnoreCase(lastName)) {
                return p;
            }
        }
        return null;
    }
}
