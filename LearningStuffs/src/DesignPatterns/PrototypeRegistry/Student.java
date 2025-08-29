package DesignPatterns.PrototypeRegistry;

public class Student implements Prototype{

    private int id;
    private String name;
    private  String age;
    private BatchType batch;

    public Student() {

    }
    public Student(int id, String name, String age, BatchType clas) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.batch = clas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public BatchType getBatch() {
        return batch;
    }

    public void setBatch(BatchType batch) {
        this.batch = batch;
    }

    public Student(Student t) {
        this.id = t.id;
        this.name = t.name;
        this.age = t.age;
        this.batch = t.batch;
    }

    @Override
    public Student copy() {
        return new Student(this);
    }
}
