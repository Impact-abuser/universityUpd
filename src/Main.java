import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Directory dir = new Directory();

        Faculty fac1 = new Faculty("Информатика и вычислительная техника");
        Faculty fac2 = new Faculty("Экономика");
        dir.addFaculty(fac1);
        dir.addFaculty(fac2);

        Department dept1 = new Department("Программная инженерия", fac1, true);
        Department dept2 = new Department("Математика", fac1, false);
        Department dept3 = new Department("Экономическая теория", fac2, true);
        fac1.addDepartment(dept1);
        fac1.addDepartment(dept2);
        fac2.addDepartment(dept3);
        dir.addDepartment(dept1);
        dir.addDepartment(dept2);
        dir.addDepartment(dept3);

        Group g1 = new Group("ИВТ-21", fac1, dept1);
        Group g2 = new Group("ИВТ-22", fac1, dept1);
        Group g3 = new Group("ЭК-21",  fac2, dept3);
        fac1.addGroup(g1);
        fac1.addGroup(g2);
        fac2.addGroup(g3);
        dir.addGroup(g1);
        dir.addGroup(g2);
        dir.addGroup(g3);

        Student s1 = new Student("Иванов",  "Иван",    "Иванович",      "М", "1234 567890", "ул. Ленина 1",     g1);
        Student s2 = new Student("Петрова", "Анна",    "Сергеевна",     "Ж", "2345 678901", "пр. Мира 5",       g1);
        Student s3 = new Student("Новиков", "Дмитрий", "Александрович", "М", "5678 901234", "ул. Советская 7",  g3);
        g1.addStudent(s1);
        g1.addStudent(s2);
        g3.addStudent(s3);
        dir.addStudent(s1);
        dir.addStudent(s2);
        dir.addStudent(s3);
        dir.addPerson(s1);
        dir.addPerson(s2);
        dir.addPerson(s3);

        Teacher t1 = new Teacher("Сидоров", "Алексей", "Петрович", "М", "3456 789012", "ул. Пушкина 10", dept1, "Доцент");
        Teacher t2 = new Teacher("Козлова", "Мария",   "Игоревна", "Ж", "4567 890123", "ул. Гагарина 3", dept2, "Профессор");
        Teacher t3 = new Teacher("Новиков", "Дмитрий", "Александрович", "М", "5678 901234", "ул. Советская 7", dept3, "Старший преподаватель");
        dir.addTeacher(t1);
        dir.addTeacher(t2);
        dir.addTeacher(t3);
        dir.addPerson(t1);
        dir.addPerson(t2);

        dept1.setHead(t1);
        dept2.setHead(t2);

        g1.setMonitor(s1);

        Person otec = new Person("Иванов", "Иван", "Петрович", "М", "6789 012345", "пр. Победы 2");
        dir.addPerson(otec);
        s1.addParent(otec);

        showMenu(dir);
    }

    static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    static void showMenu(Directory dir) {
        boolean running = true;
        while (running) {
            System.out.println("\n========================================");
            System.out.println("   СПРАВОЧНИК ОТДЕЛА КАДРОВ");
            System.out.println("========================================");
            System.out.println("1. Список всех студентов");
            System.out.println("2. Студенты без родителей");
            System.out.println("3. Список преподавателей");
            System.out.println("4. Все заведующие кафедрами");
            System.out.println("5. Группы без старост / кафедры без зав.");
            System.out.println("6. Найти детей по фамилии родителя");
            System.out.println("7. Преподаватели с детьми-студентами");
            System.out.println("0. Выход");

            String input = readLine("Ваш выбор: ");

            if (input.equals("1")) {
                menuStudents(dir);
            } else if (input.equals("2")) {
                menuStudentsNoParents(dir);
            } else if (input.equals("3")) {
                menuTeachers(dir);
            } else if (input.equals("4")) {
                menuHeads(dir);
            } else if (input.equals("5")) {
                menuNoMonitorNoHead(dir);
            } else if (input.equals("6")) {
                menuChildrenOfParent(dir);
            } else if (input.equals("7")) {
                menuTeachersWithChildren(dir);
            } else if (input.equals("0")) {
                System.out.println("До свидания!");
                running = false;
            } else {
                System.out.println("Неверный ввод.");
            }
        }
    }

    static void menuStudents(Directory dir) {
        String s = readLine("Сортировка: [1] ФИО  [2] Факультет  [3] Группа  [4] Кафедра\nВыбор: ");
        List<Student> list = dir.getStudentsSortedBy(sortKey(s, false));
        System.out.println("\n--- Все студенты (" + list.size() + ") ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("  " + list.get(i));
        }
    }

    static void menuStudentsNoParents(Directory dir) {
        String s = readLine("Сортировка: [1] ФИО  [2] Факультет  [3] Группа  [4] Кафедра\nВыбор: ");
        List<Student> list = dir.getStudentsWithoutParents(sortKey(s, false));
        System.out.println("\n--- Студенты без родителей (" + list.size() + ") ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("  " + list.get(i));
        }
    }

    static void menuTeachers(Directory dir) {
        String s = readLine("Сортировка: [1] ФИО  [2] Факультет  [3] Кафедра\nВыбор: ");
        List<Teacher> list = dir.getTeachersSortedBy(sortKey(s, true));
        System.out.println("\n--- Все преподаватели (" + list.size() + ") ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("  " + list.get(i));
        }
    }

    static void menuHeads(Directory dir) {
        List<Teacher> heads = dir.getAllHeads();
        System.out.println("\n--- Заведующие кафедрами (" + heads.size() + ") ---");
        for (int i = 0; i < heads.size(); i++) {
            Teacher t = heads.get(i);
            System.out.println("  " + t.getFullName() + " — зав. кафедры «" + t.getDepartment().getName() + "»");
        }
    }

    static void menuNoMonitorNoHead(Directory dir) {
        List<Group> groups = dir.getGroupsWithoutMonitor();
        System.out.println("\n--- Группы без старосты (" + groups.size() + ") ---");
        for (int i = 0; i < groups.size(); i++) {
            System.out.println("  " + groups.get(i));
        }

        List<Department> depts = dir.getDepartmentsWithoutHead();
        System.out.println("\n--- Кафедры без заведующего (" + depts.size() + ") ---");
        for (int i = 0; i < depts.size(); i++) {
            System.out.println("  " + depts.get(i));
        }
    }

    static void menuChildrenOfParent(Directory dir) {
        String lastName = readLine("Введите фамилию родителя: ");
        Person parent = dir.findPersonByName(lastName);
        if (parent == null) {
            System.out.println("Не найден.");
            return;
        }
        List<Student> children = dir.getChildrenOfParent(parent);
        System.out.println("\n--- Дети у " + parent.getFullName() + " (" + children.size() + ") ---");
        for (int i = 0; i < children.size(); i++) {
            System.out.println("  " + children.get(i));
        }
    }

    static void menuTeachersWithChildren(Directory dir) {
        List<Teacher> list = dir.getTeachersWithStudentChildren();
        System.out.println("\n--- Преподаватели с детьми-студентами (" + list.size() + ") ---");
        for (int i = 0; i < list.size(); i++) {
            Teacher t = list.get(i);
            List<Student> ch = t.getStudentChildren(dir.getStudents());
            System.out.println("  " + t.getFullName() + ":");
            for (int j = 0; j < ch.size(); j++) {
                Student s = ch.get(j);
                System.out.println("    -> " + s.getFullName() + " (" + s.getGroup().getName() + ")");
            }
        }
    }

    static String sortKey(String input, boolean isTeacher) {
        if (input.equals("1")) {
            return "name";
        } else if (input.equals("2")) {
            return "faculty";
        } else if (input.equals("3")) {
            if (isTeacher) {
                return "department";
            } else {
                return "group";
            }
        } else if (input.equals("4")) {
            return "department";
        } else {
            return "name";
        }
    }
}
