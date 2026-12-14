public class Main {
public static void main(String[] args) {
System.out.println("=== PART 1: Student & Course Management ===");

    Student s1 = new Student("Aibek Nurlanov", "240101", "Software Engineering");
    Student s2 = new Student("Madina Kasymova", "240102", "Computer Science");
    Student s3 = new Student("Dias Serikov", "240103", "Cybersecurity");
    Student s4 = new Student("Amina Tolegen", "240104", "Big Data Analysis");
    Student s5 = new Student("Nursultan Alimov", "240105", "Media Technologies");

    s1.updateGPA(3.85);
    s1.addCredits(45);

    s2.updateGPA(3.92);
    s2.addCredits(50);

    s3.updateGPA(3.10);
    s3.addCredits(38);

    s4.updateGPA(3.60);
    s4.addCredits(60);

    s5.updateGPA(2.95);
    s5.addCredits(30);

    Student[] studentList = {s1, s2, s3, s4, s5};
    for (Student s : studentList) {
        System.out.println(s.toString());
    }

    Course oopCourse = new Course("Object-Oriented Programming", "Nurbolat Amilbek", 5);
    for (int i = 0; i < studentList.length; i++) {
        oopCourse.addStudent(studentList[i], i);
    }

    System.out.println("\n--- Course Summary ---");
    System.out.println(oopCourse.toString());

    Student maxCredit = oopCourse.highestCreditStudent();
    System.out.println("Highest-Credit Student in Course: " + (maxCredit != null ? maxCredit.getName() + " (" + maxCredit.getCredits() + " credits)" : "None"));
    System.out.printf("Course Average GPA: %.2f\n", oopCourse.courseAverageGPA());

    System.out.println("\n=== PART 2: Array Data Processing Tasks ===");
    Student topGpaStudent = getTopStudent(studentList);
    int honorsCount = countHonors(studentList);
    int totalEarnedCredits = totalCredits(studentList);

    System.out.println("Top GPA Student: " + (topGpaStudent != null ? topGpaStudent.getName() + " (GPA: " + topGpaStudent.getGpa() + ")" : "None"));
    System.out.println("Number of Honors Students (GPA >= 3.5): " + honorsCount);
    System.out.println("Total Credits Earned by All Students: " + totalEarnedCredits);
}

public static Student getTopStudent(Student[] arr) {
    if (arr == null || arr.length == 0) return null;
    Student top = null;
    for (Student s : arr) {
        if (s != null) {
            if (top == null || s.getGpa() > top.getGpa()) {
                top = s;
            }
        }
    }
    return top;
}

public static int countHonors(Student[] arr) {
    if (arr == null) return 0;
    int count = 0;
    for (Student s : arr) {
        if (s != null && s.isHonors()) {
            count++;
        }
    }
    return count;
}

public static int totalCredits(Student[] arr) {
    if (arr == null) return 0;
    int sum = 0;
    for (Student s : arr) {
        if (s != null) {
            sum += s.getCredits();
        }
    }
    return sum;
}
}
