// CS25407406 - Practical Session No. 2
// Step 2: A small multi-object program, with a trace of the
// stack and heap memory used by each object.

class Student {
    int rollNo;        // instance variable (inside object on the heap)
    String name;       // reference variable (object contents on the heap)
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }
}

class Course {
    String title;
    Student[] enrolled;   // array object lives on the heap

    Course(String title, Student[] enrolled) {
        this.title = title;
        this.enrolled = enrolled;
    }
}

public class MemoryTrace {
    public static void main(String[] args) {
        // --- Creation phase -------------------------------------------
        Student s1 = new Student(101, "Ash", 88.5);
        Student s2 = new Student(102, "Bhav", 91.0);
        Student[] list = { s1, s2 };
        Course c = new Course("OOP through Java", list);

        printTrace("After objects are created", c, s1, s2);

        // --- Pass to method: stack frames are pushed -------------------
        show(c);
    }

    static void show(Course c) {
        Student top = c.enrolled[0];   // reference copy only, no new object
        Student other = c.enrolled[1];
        System.out.println("show(): top student = " + top.name);
        printTrace("Inside show() (extra stack frame active)", c, top, other);
    }

    static void printTrace(String when, Course c, Student a, Student b) {
        System.out.println("=== " + when + " ===");
        System.out.printf(
            "STACK (local variables)                 HEAP (objects)%n" +
            "main:  c  -> @%x                        Course@%x  { title=\"%s\", enrolled->Student[] }%n" +
            "main:  s1 -> @%x                        Student@%x { rollNo=%d, name=\"%s\", marks=%.1f }%n" +
            "main:  s2 -> @%x                        Student@%x { rollNo=%d, name=\"%s\", marks=%.1f }%n" +
            "main:  list -> @%x                      Student[]@%x { [0]->s1, [1]->s2 }%n%n",
            System.identityHashCode(c), System.identityHashCode(c), c.title,
            System.identityHashCode(a), System.identityHashCode(a), a.rollNo, a.name, a.marks,
            System.identityHashCode(b), System.identityHashCode(b), b.rollNo, b.name, b.marks,
            System.identityHashCode(c.enrolled), System.identityHashCode(c.enrolled));
    }
}
