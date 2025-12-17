package model;

public class Grade {
    ;
    private int grade;

    public Grade(int grade){
        this.grade=grade;
    }
    public int getGrade() {
        return grade;
    }
    public void  setGrade(){
        this.grade=grade;
    }

    @Override
    public String toString() {
        return "Grade " + grade;
    }
}
