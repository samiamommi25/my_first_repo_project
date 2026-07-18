module data.my_first_repo_project {
    requires javafx.controls;
    requires javafx.fxml;


    opens data.my_first_repo_project to javafx.fxml;
    exports data.my_first_repo_project;
}