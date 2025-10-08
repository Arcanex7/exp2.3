import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class LambdaAndStreamDemo {

    // ---------- Part A: Employee Sorting ----------
    static class Employee {
        String name;
        int age;
        double salary;

        Employee(String name, int age, double salary) {
            this.name = name;
            this.age = age;
            this.salary = salary;
        }

       
        public double getSalary() {
            return salary;
        }

        @Override
        public String toString() {
            return name + " | Age: " + age + " | Salary: " + salary;
        }
    }

    static void sortEmployees() {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 30, 70000),
            new Employee("Bob", 25, 50000),
            new Employee("Charlie", 35, 80000),
            new Employee("Dave", 28, 60000)
        );

        System.out.println("Sort by Name:");
        employees.stream()
            .sorted(Comparator.comparing(e -> e.name))
            .forEach(System.out::println);

        System.out.println("\nSort by Age:");
        employees.stream()
            .sorted(Comparator.comparingInt(e -> e.age))
            .forEach(System.out::println);

        System.out.println("\nSort by Salary (Descending):");
        employees.stream()
            .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
            .forEach(System.out::println);
    }

    // ---------- Part B: Student Filtering and Sorting ----------
    static class Student {
        String name;
        double marks;

        Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return name + " | Marks: " + marks;
        }
    }

    static void filterAndSortStudents() {
        List<Student> students = Arrays.asList(
            new Student("Aria", 82.5),
            new Student("Brian", 68.0),
            new Student("Catherine", 91.0),
            new Student("Daniel", 74.0),
            new Student("Eva", 88.0)
        );

        System.out.println("\nStudents with marks > 75%, sorted by marks:");
        students.stream()
            .filter(s -> s.marks > 75)
            .sorted(Comparator.comparingDouble(s -> s.marks))
            .map(s -> s.name)
            .forEach(System.out::println);
    }

    // ---------- Part C: Product Stream Operations ----------
    static class Product {
        String name;
        double price;
        String category;

        Product(String name, double price, String category) {
            this.name = name;
            this.price = price;
            this.category = category;
        }

        @Override
        public String toString() {
            return name + " | " + category + " | $" + price;
        }
    }

    static void processProducts() {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 1200.0, "Electronics"),
            new Product("Phone", 800.0, "Electronics"),
            new Product("Shirt", 40.0, "Clothing"),
            new Product("Pants", 60.0, "Clothing"),
            new Product("Fridge", 1500.0, "Appliances"),
            new Product("Microwave", 300.0, "Appliances")
        );

        System.out.println("\nGroup by Category:");
        Map<String, List<Product>> grouped = products.stream()
            .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((category, productList) -> {
            System.out.println(category + ":");
            productList.forEach(p -> System.out.println("  " + p));
        });

        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxByCategory = products.stream()
            .collect(Collectors.groupingBy(
                p -> p.category,
                Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
            ));
        maxByCategory.forEach((category, productOpt) -> {
            System.out.println(category + ": " + productOpt.orElse(null));
        });

        double averagePrice = products.stream()
            .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: $" + averagePrice);
    }

    // ---------- Main Method ----------
    public static void main(String[] args) {
        System.out.println("===== Part A: Employee Sorting =====");
        sortEmployees();

        System.out.println("\n===== Part B: Student Filtering and Sorting =====");
        filterAndSortStudents();

        System.out.println("\n===== Part C: Product Stream Operations =====");
        processProducts();
    }
}
