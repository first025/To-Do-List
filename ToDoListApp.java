/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author First
 */
import java.util.ArrayList;
import java.util.Scanner;

public class ToDoListApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n=== To-Do List ===");
            System.out.println("1. เพิ่มงาน");
            System.out.println("2. แสดงงานทั้งหมด");
            System.out.println("3. ลบงาน");
            System.out.println("0. ออกจากโปรแกรม");
            System.out.print("เลือกเมนู: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // กันปัญหา Enter ค้าง

            switch (choice) {
                case 1:
                    System.out.print("พิมพ์งานที่ต้องการเพิ่ม: ");
                    String newTask = scanner.nextLine();
                    tasks.add(newTask);
                    System.out.println("เพิ่มงานเรียบร้อย!");
                    break;

                case 2:
                    System.out.println("\n--- งานทั้งหมด ---");
                    if (tasks.isEmpty()) {
                        System.out.println("ยังไม่มีงานในรายการ");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i+1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- ลบงาน ---");
                    if (tasks.isEmpty()) {
                        System.out.println("ไม่มีงานให้ลบ");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i+1) + ". " + tasks.get(i));
                        }
                        System.out.print("เลือกหมายเลขงานที่ต้องการลบ: ");
                        int removeIndex = scanner.nextInt();
                        if (removeIndex > 0 && removeIndex <= tasks.size()) {
                            tasks.remove(removeIndex - 1);
                            System.out.println("ลบงานเรียบร้อย!");
                        } else {
                            System.out.println("หมายเลขไม่ถูกต้อง");
                        }
                    }
                    break;

                case 0:
                    System.out.println("ออกจากโปรแกรม...");
                    break;

                default:
                    System.out.println("เลือกเมนูไม่ถูกต้อง ลองใหม่อีกครั้ง");
            }

        } while (choice != 0);

        scanner.close();
    }
}

