package model;

public class Student {
    private String name;
    private int regNo;
    private String branch;

    public Student(String name, int regNo, String branch) {
        this.name = name;
        this.regNo = regNo;
        this.branch = branch;
    }

    public String getName() {
        return name;
    }

    public int getRegNo() {
        return regNo;
    }

    public String getBranch() {
        return branch;
    }
}
