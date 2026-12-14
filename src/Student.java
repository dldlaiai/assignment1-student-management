public class Student {
private String name;
private String id;
private String major;
private double gpa;
private int credits;

public Student(String name, String id, String major) {
    this.name = name;
    this.id = id;
    this.major = major;
    this.gpa = 0.0;
    this.credits = 0;
}

public String getName() {
    return name;
}

public void setName(String name) {
    if (name != null && !name.trim().isEmpty()) {
        this.name = name;
    }
}

public String getId() {
    return id;
}

public void setId(String id) {
    if (id != null && !id.trim().isEmpty()) {
        this.id = id;
    }
}

public String getMajor() {
    return major;
}

public void setMajor(String major) {
    if (major != null && !major.trim().isEmpty()) {
        this.major = major;
    }
}

public double getGpa() {
    return gpa;
}

public void setGpa(double gpa) {
    if (gpa >= 0.0 && gpa <= 4.0) {
        this.gpa = gpa;
    } else {
        System.out.println("Error: GPA must be between 0.0 and 4.0.");
    }
}

public int getCredits() {
    return credits;
}

public void setCredits(int credits) {
    if (credits >= 0) {
        this.credits = credits;
    } else {
        System.out.println("Error: Credits cannot be negative.");
    }
}

public void addCredits(int c) {
    if (c > 0) {
        this.credits += c;
    } else {
        System.out.println("Error: Added credits must be positive.");
    }
}

public void updateGPA(double newGPA) {
    setGpa(newGPA);
}

public boolean isHonors() {
    return this.gpa >= 3.5;
}

@Override
public String toString() {
    return String.format("Student[ID=%s, Name='%s', Major='%s', GPA=%.2f, Credits=%d, Honors=%b]",
            id, name, major, gpa, credits, isHonors());
}
}
