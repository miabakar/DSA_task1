import java.util.Scanner;

class Student {
    String name;
    int merit;

    Student(String name, int merit) {
        this.name = name;
        this.merit = merit;
    }
}

public class AdmissionHeap {
    private Student[] heap;
    private int size;

    public AdmissionHeap(int capacity) {
        heap = new Student[capacity];
        size = 0;
    }

    public void insert(String name, int merit) {
        Student student = new Student(name, merit);
        heap[size] = student;
        int current = size;
        size++;

        while (current > 0) {
            int parent = (current - 1) / 2;

            if (heap[current].merit > heap[parent].merit) {
                Student temp = heap[current];
                heap[current] = heap[parent];
                heap[parent] = temp;
                current = parent;
            } else {
                break;
            }
        }
    }

    public Student extractMax() {
        if (size == 0)
            return null;

        Student max = heap[0];
        heap[0] = heap[size - 1];
        size--;

        heapify(0);

        return max;
    }

    private void heapify(int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < size && heap[left].merit > heap[largest].merit)
            largest = left;

        if (right < size && heap[right].merit > heap[largest].merit)
            largest = right;

        if (largest != i) {
            Student temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;

            heapify(largest);
        }
    }

    public void displayHeap() {
        System.out.println("\nStudents in Max Heap:");
        for (int i = 0; i < size; i++) {
            System.out.println(heap[i].name + " (" + heap[i].merit + ")");
        }
    }

    public void displayTopStudent() {
        if (size > 0) {
            System.out.println("\nHighest Merit Student: "
                    + heap[0].name + " (" + heap[0].merit + ")");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        AdmissionHeap admission = new AdmissionHeap(n + 10);

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter merit score: ");
            int merit = sc.nextInt();
            sc.nextLine();

            admission.insert(name, merit);
        }

        admission.displayHeap();
        admission.displayTopStudent();

        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter student name: ");
        String newName = sc.nextLine();

        System.out.print("Enter merit score: ");
        int newMerit = sc.nextInt();

        admission.insert(newName, newMerit);

        admission.displayHeap();
        admission.displayTopStudent();

        Student selected = admission.extractMax();
        System.out.println("\nSeat Allocated To: "
                + selected.name + " (" + selected.merit + ")");

        admission.displayTopStudent();

        sc.close();
    }
}