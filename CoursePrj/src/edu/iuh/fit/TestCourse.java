/**
 * @description Lớp quản lý danh sách các khóa học trong trường học
 * @author Le Hai Dang
 * @version 1.0
 * @created 29-Aug-2024
 */
package edu.iuh.fit;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * @description Test class for Course
 *              This class contains the main method to test Course objects
 * @author Le Hai Dang
 * @version 1.0
 * @created 29-Aug-2024
 */
public class TestCourse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseList list = new CourseList();

        while (true) {
            System.out.println("\n===== MENU QUẢN LÝ KHÓA HỌC =====");
            System.out.println("1. Thêm khóa học");
            System.out.println("2. Xóa khóa học");
            System.out.println("3. Tìm khóa học theo mã");
            System.out.println("4. Tìm khóa học theo tên");
            System.out.println("5. Tìm khóa học theo khoa");
            System.out.println("6. Sắp xếp theo tên");
            System.out.println("7. Tìm khóa học có số tín chỉ lớn nhất");
            System.out.println("8. Tìm khoa có nhiều khóa học nhất");
            System.out.println("9. Xem danh sách khóa học");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập mã: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập tên: ");
                    String title = sc.nextLine();
                    System.out.print("Nhập tín chỉ: ");
                    int credit = sc.nextInt(); sc.nextLine();
                    System.out.print("Nhập khoa: ");
                    String dep = sc.nextLine();
                    list.addCourse(new Course(id, title, credit, dep));
                    break;
                case 2:
                    System.out.print("Nhập mã cần xóa: ");
                    String rid = sc.nextLine();
                    list.removeCourse(rid);
                    break;
                case 3:
                    System.out.print("Nhập mã cần tìm: ");
                    String fid = sc.nextLine();
                    Course c = list.findById(fid);
                    if (c != null) System.out.println(c);
                    else System.out.println("Không tìm thấy!");
                    break;
                case 4:
                    System.out.print("Nhập từ khóa: ");
                    String key = sc.nextLine();
                    ArrayList<Course> res1 = list.findByTitle(key);
                    if (!res1.isEmpty()) for (Course cc : res1) System.out.println(cc);
                    else System.out.println("Không tìm thấy!");
                    break;
                case 5:
                    System.out.print("Nhập khoa: ");
                    String fdep = sc.nextLine();
                    ArrayList<Course> res2 = list.findByDepartment(fdep);
                    if (!res2.isEmpty()) for (Course cc : res2) System.out.println(cc);
                    else System.out.println("Không tìm thấy!");
                    break;
                case 6:
                    list.sortByTitle();
                    System.out.println("Đã sắp xếp theo tên!");
                    break;
                case 7:
                    System.out.println("Khóa học nhiều tín chỉ nhất: " + list.findMaxCreditCourse());
                    break;
                case 8:
                    System.out.println("Khoa có nhiều khóa học nhất: " + list.findDepartmentWithMostCourses());
                    break;
                case 9:
                    for (Course cc : list.getCourses()) {
                        System.out.println(cc);
                    }
                    break;
                case 0:
                    System.out.println("Thoát!");
                    sc.close();
                    return;
                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}