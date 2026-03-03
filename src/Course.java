public class Course {
    public String name;
    public String instructor;
    public int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }
    public String getInstructor(){
        return instructor;
    }
    public int getCredits(){
        return credits;
    }
    public String toString(){
        String info = "name: " + name + "instructor: " + instructor + "credits: " + credits;
        return info;
    }
}
