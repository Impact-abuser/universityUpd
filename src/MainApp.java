import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.List;

public class MainApp extends Application {

    private Directory dir;

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) {
        dir = createTestData();

        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Tab tabStudents    = new Tab("Студенты",      buildStudentsTab());
        Tab tabTeachers    = new Tab("Преподаватели", buildTeachersTab());
        Tab tabSearch      = new Tab("Поиск",         buildSearchTab());
        Tab tabStructure   = new Tab("Структура",     buildStructureTab());

        tabPane.getTabs().add(tabStudents);
        tabPane.getTabs().add(tabTeachers);
        tabPane.getTabs().add(tabSearch);
        tabPane.getTabs().add(tabStructure);

        Label title = new Label("Справочник отдела кадров");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.WHITE);
        title.setPadding(new Insets(12, 20, 12, 20));

        HBox header = new HBox(title);
        header.setStyle("-fx-background-color: #2c3e50;");
        header.setAlignment(Pos.CENTER_LEFT);

        VBox root = new VBox(header, tabPane);
        VBox.setVgrow(tabPane, Priority.ALWAYS);

        Scene scene = new Scene(root, 900, 650);
        stage.setTitle("Отдел кадров — Университет");
        stage.setScene(scene);
        stage.show();
    }

    private VBox buildStudentsTab() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(15));

        TableView<Student> table = new TableView<Student>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Student, String> colName  = new TableColumn<Student, String>("ФИО");
        TableColumn<Student, String> colFac   = new TableColumn<Student, String>("Факультет");
        TableColumn<Student, String> colGroup = new TableColumn<Student, String>("Группа");
        TableColumn<Student, String> colDept  = new TableColumn<Student, String>("Проф. кафедра");
        TableColumn<Student, String> colPar   = new TableColumn<Student, String>("Родители");

        colName.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getFullName()));
        colFac.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getGroup().getFaculty().getName()));
        colGroup.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getGroup().getName()));
        colDept.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getGroup().getMainDepartment().getName()));
        colPar.setCellValueFactory(cell -> {
            List<Person> parents = cell.getValue().getParents();
            if (parents.isEmpty()) {
                return new javafx.beans.property.SimpleStringProperty("нет");
            }
            String names = "";
            for (int i = 0; i < parents.size(); i++) {
                if (i > 0) names = names + ", ";
                names = names + parents.get(i).getFullName();
            }
            return new javafx.beans.property.SimpleStringProperty(names);
        });

        table.getColumns().add(colName);
        table.getColumns().add(colFac);
        table.getColumns().add(colGroup);
        table.getColumns().add(colDept);
        table.getColumns().add(colPar);
        VBox.setVgrow(table, Priority.ALWAYS);

        Label lblSort = new Label("Сортировка:");
        lblSort.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        Button btnName  = new Button("По ФИО");
        Button btnFac   = new Button("По факультету");
        Button btnGroup = new Button("По группе");
        Button btnDept  = new Button("По кафедре");

        styleButton(btnName);
        styleButton(btnFac);
        styleButton(btnGroup);
        styleButton(btnDept);

        CheckBox chkNoParents = new CheckBox("Только без родителей");
        chkNoParents.setFont(Font.font("Arial", 13));

        loadStudents(table, "name", false);

        btnName.setOnAction(e -> loadStudents(table, "name",       chkNoParents.isSelected()));
        btnFac.setOnAction(e  -> loadStudents(table, "faculty",    chkNoParents.isSelected()));
        btnGroup.setOnAction(e -> loadStudents(table, "group",     chkNoParents.isSelected()));
        btnDept.setOnAction(e  -> loadStudents(table, "department",chkNoParents.isSelected()));
        chkNoParents.setOnAction(e -> loadStudents(table, "name",  chkNoParents.isSelected()));

        HBox buttons = new HBox(10, lblSort, btnName, btnFac, btnGroup, btnDept, chkNoParents);
        buttons.setAlignment(Pos.CENTER_LEFT);

        box.getChildren().add(buttons);
        box.getChildren().add(table);
        return box;
    }

    private void loadStudents(TableView<Student> table, String by, boolean noParentsOnly) {
        List<Student> list;
        if (noParentsOnly) {
            list = dir.getStudentsWithoutParents(by);
        } else {
            list = dir.getStudentsSortedBy(by);
        }
        ObservableList<Student> data = FXCollections.observableArrayList(list);
        table.setItems(data);
    }

    private VBox buildTeachersTab() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(15));

        TableView<Teacher> table = new TableView<Teacher>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Teacher, String> colName  = new TableColumn<Teacher, String>("ФИО");
        TableColumn<Teacher, String> colPos   = new TableColumn<Teacher, String>("Должность");
        TableColumn<Teacher, String> colDept  = new TableColumn<Teacher, String>("Кафедра");
        TableColumn<Teacher, String> colFac   = new TableColumn<Teacher, String>("Факультет");
        TableColumn<Teacher, String> colHead  = new TableColumn<Teacher, String>("Заведующий?");

        colName.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getFullName()));
        colPos.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getPosition()));
        colDept.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getDepartment().getName()));
        colFac.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getDepartment().getFaculty().getName()));
        colHead.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().isHead() ? "Да" : "Нет"));

        table.getColumns().add(colName);
        table.getColumns().add(colPos);
        table.getColumns().add(colDept);
        table.getColumns().add(colFac);
        table.getColumns().add(colHead);
        VBox.setVgrow(table, Priority.ALWAYS);

        Label lblSort = new Label("Сортировка:");
        lblSort.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        Button btnName = new Button("По ФИО");
        Button btnFac  = new Button("По факультету");
        Button btnDept = new Button("По кафедре");

        styleButton(btnName);
        styleButton(btnFac);
        styleButton(btnDept);

        loadTeachers(table, "name");

        btnName.setOnAction(e -> loadTeachers(table, "name"));
        btnFac.setOnAction(e  -> loadTeachers(table, "faculty"));
        btnDept.setOnAction(e -> loadTeachers(table, "department"));

        HBox buttons = new HBox(10, lblSort, btnName, btnFac, btnDept);
        buttons.setAlignment(Pos.CENTER_LEFT);

        box.getChildren().add(buttons);
        box.getChildren().add(table);
        return box;
    }

    private void loadTeachers(TableView<Teacher> table, String by) {
        List<Teacher> list = dir.getTeachersSortedBy(by);
        ObservableList<Teacher> data = FXCollections.observableArrayList(list);
        table.setItems(data);
    }

    private VBox buildSearchTab() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(15));

        Label lblParent = new Label("Найти детей-студентов по фамилии родителя:");
        lblParent.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        TextField tfParent = new TextField();
        tfParent.setPromptText("Введите фамилию...");
        tfParent.setMaxWidth(250);

        Button btnFind = new Button("Найти");
        styleButton(btnFind);

        TextArea taResult = new TextArea();
        taResult.setEditable(false);
        taResult.setPrefHeight(120);
        taResult.setFont(Font.font("Courier New", 12));

        btnFind.setOnAction(e -> {
            String lastName = tfParent.getText().trim();
            if (lastName.equals("")) {
                taResult.setText("Введите фамилию!");
                return;
            }
            Person parent = dir.findPersonByName(lastName);
            if (parent == null) {
                taResult.setText("Человек с фамилией «" + lastName + "» не найден.");
                return;
            }
            List<Student> children = dir.getChildrenOfParent(parent);
            if (children.isEmpty()) {
                taResult.setText("У " + parent.getFullName() + " нет детей-студентов.");
                return;
            }
            String result = "Дети " + parent.getFullName() + ":\n";
            for (int i = 0; i < children.size(); i++) {
                Student s = children.get(i);
                result = result + "  • " + s.getFullName()
                        + " — группа " + s.getGroup().getName() + "\n";
            }
            taResult.setText(result);
        });

        HBox searchRow = new HBox(10, tfParent, btnFind);
        searchRow.setAlignment(Pos.CENTER_LEFT);

        Label lblTeachers = new Label("Преподаватели, имеющие детей-студентов:");
        lblTeachers.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        TextArea taTeachers = new TextArea();
        taTeachers.setEditable(false);
        taTeachers.setPrefHeight(160);
        taTeachers.setFont(Font.font("Courier New", 12));
        VBox.setVgrow(taTeachers, Priority.ALWAYS);

        List<Teacher> withKids = dir.getTeachersWithStudentChildren();
        if (withKids.isEmpty()) {
            taTeachers.setText("Таких преподавателей нет.");
        } else {
            String text = "";
            for (int i = 0; i < withKids.size(); i++) {
                Teacher t = withKids.get(i);
                text = text + t.getFullName() + " (" + t.getPosition() + "):\n";
                List<Student> kids = t.getStudentChildren(dir.getStudents());
                for (int j = 0; j < kids.size(); j++) {
                    text = text + "    • " + kids.get(j).getFullName()
                            + " — " + kids.get(j).getGroup().getName() + "\n";
                }
            }
            taTeachers.setText(text);
        }

        Separator sep = new Separator();

        box.getChildren().add(lblParent);
        box.getChildren().add(searchRow);
        box.getChildren().add(taResult);
        box.getChildren().add(sep);
        box.getChildren().add(lblTeachers);
        box.getChildren().add(taTeachers);
        return box;
    }

    private VBox buildStructureTab() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(15));

        Label lblHeads = new Label("Заведующие кафедрами:");
        lblHeads.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        TextArea taHeads = new TextArea();
        taHeads.setEditable(false);
        taHeads.setPrefHeight(130);
        taHeads.setFont(Font.font("Courier New", 12));

        List<Teacher> heads = dir.getAllHeads();
        if (heads.isEmpty()) {
            taHeads.setText("Заведующих нет.");
        } else {
            String text = "";
            for (int i = 0; i < heads.size(); i++) {
                Teacher t = heads.get(i);
                text = text + "  • " + t.getFullName()
                        + " — «" + t.getDepartment().getName() + "»\n";
            }
            taHeads.setText(text);
        }

        Separator sep1 = new Separator();

        Label lblNoMon = new Label("Группы без старосты:");
        lblNoMon.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        TextArea taNoMon = new TextArea();
        taNoMon.setEditable(false);
        taNoMon.setPrefHeight(100);
        taNoMon.setFont(Font.font("Courier New", 12));

        List<Group> noMon = dir.getGroupsWithoutMonitor();
        if (noMon.isEmpty()) {
            taNoMon.setText("Все группы имеют старосту.");
        } else {
            String text = "";
            for (int i = 0; i < noMon.size(); i++) {
                Group g = noMon.get(i);
                text = text + "  • " + g.getName()
                        + " (" + g.getFaculty().getName() + ")\n";
            }
            taNoMon.setText(text);
        }

        Separator sep2 = new Separator();

        Label lblNoDep = new Label("Кафедры без заведующего:");
        lblNoDep.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        TextArea taNoDep = new TextArea();
        taNoDep.setEditable(false);
        taNoDep.setPrefHeight(100);
        taNoDep.setFont(Font.font("Courier New", 12));
        VBox.setVgrow(taNoDep, Priority.ALWAYS);

        List<Department> noDep = dir.getDepartmentsWithoutHead();
        if (noDep.isEmpty()) {
            taNoDep.setText("Все кафедры имеют заведующего.");
        } else {
            String text = "";
            for (int i = 0; i < noDep.size(); i++) {
                Department d = noDep.get(i);
                text = text + "  • " + d.getName()
                        + " (" + d.getFaculty().getName() + ")\n";
            }
            taNoDep.setText(text);
        }

        box.getChildren().add(lblHeads);
        box.getChildren().add(taHeads);
        box.getChildren().add(sep1);
        box.getChildren().add(lblNoMon);
        box.getChildren().add(taNoMon);
        box.getChildren().add(sep2);
        box.getChildren().add(lblNoDep);
        box.getChildren().add(taNoDep);
        return box;
    }

    private void styleButton(Button btn) {
        btn.setStyle(
                "-fx-background-color: #2980b9;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 12px;" +
                        "-fx-padding: 6 14 6 14;" +
                        "-fx-cursor: hand;" +
                        "-fx-background-radius: 4;"
        );

        btn.setOnMouseEntered(e ->
                btn.setStyle(
                        "-fx-background-color: #1a6ab0;" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 12px;" +
                                "-fx-padding: 6 14 6 14;" +
                                "-fx-cursor: hand;" +
                                "-fx-background-radius: 4;"
                )
        );
        btn.setOnMouseExited(e ->
                btn.setStyle(
                        "-fx-background-color: #2980b9;" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 12px;" +
                                "-fx-padding: 6 14 6 14;" +
                                "-fx-cursor: hand;" +
                                "-fx-background-radius: 4;"
                )
        );
    }

    private Directory createTestData() {
        Directory directory = new Directory();

        Faculty fac1 = new Faculty("Информатика и вычислительная техника");
        Faculty fac2 = new Faculty("Экономика");
        directory.addFaculty(fac1);
        directory.addFaculty(fac2);

        Department dept1 = new Department("Программная инженерия", fac1, true);
        Department dept2 = new Department("Математика", fac1, false);
        Department dept3 = new Department("Экономическая теория", fac2, true);
        fac1.addDepartment(dept1);
        fac1.addDepartment(dept2);
        fac2.addDepartment(dept3);
        directory.addDepartment(dept1);
        directory.addDepartment(dept2);
        directory.addDepartment(dept3);

        Group g1 = new Group("ИВТ-21", fac1, dept1);
        Group g2 = new Group("ИВТ-22", fac1, dept1);
        Group g3 = new Group("ЭК-21",  fac2, dept3);
        fac1.addGroup(g1);
        fac1.addGroup(g2);
        fac2.addGroup(g3);
        directory.addGroup(g1);
        directory.addGroup(g2);
        directory.addGroup(g3);

        Student s1 = new Student("Иванов",  "Иван",    "Иванович",      "М", "1234 567890", "ул. Ленина 1",    g1);
        Student s2 = new Student("Петрова", "Анна",    "Сергеевна",     "Ж", "2345 678901", "пр. Мира 5",      g1);
        Student s3 = new Student("Новиков", "Дмитрий", "Александрович", "М", "5678 901234", "ул. Советская 7", g3);
        g1.addStudent(s1);
        g1.addStudent(s2);
        g3.addStudent(s3);
        directory.addStudent(s1);
        directory.addStudent(s2);
        directory.addStudent(s3);
        directory.addPerson(s1);
        directory.addPerson(s2);
        directory.addPerson(s3);

        Teacher t1 = new Teacher("Сидоров", "Алексей", "Петрович", "М", "3456 789012", "ул. Пушкина 10", dept1, "Доцент");
        Teacher t2 = new Teacher("Козлова", "Мария",   "Игоревна", "Ж", "4567 890123", "ул. Гагарина 3", dept2, "Профессор");
        Teacher t3 = new Teacher("Новиков", "Дмитрий", "Александрович", "М", "5678 901234", "ул. Советская 7", dept3, "Старший преподаватель");
        directory.addTeacher(t1);
        directory.addTeacher(t2);
        directory.addTeacher(t3);
        directory.addPerson(t1);
        directory.addPerson(t2);

        dept1.setHead(t1);
        dept2.setHead(t2);

        g1.setMonitor(s1);

        Person otec = new Person("Иванов", "Иван", "Петрович", "М", "6789 012345", "пр. Победы 2");
        directory.addPerson(otec);
        s1.addParent(otec);

        return directory;
    }
}