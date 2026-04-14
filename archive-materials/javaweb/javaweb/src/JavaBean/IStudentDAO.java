package JavaBean;

import Servlet.Student;

import java.util.List;

public abstract class IStudentDAO {
    public abstract Student create(Student stu) throws Exception;
    public abstract void remove(Student stu) throws Exception;
    public abstract Student find(Student stu) throws Exception;
    public abstract List<Student>findAll() throws Exception;
    public abstract void update(Student stu) throws Exception;
}
