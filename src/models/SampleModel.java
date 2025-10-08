package models;

public class SampleModel {
    private String name;
    private int age;

    public SampleModel() {
        // Initialize default values if needed
        this.name = "Default Name";
        this.age = 0;
    }

    public SampleModel(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}