/**
 * @description Lớp quản lý danh sách các khóa học trong trường học
 * @author Le Hai Dang
 * @version 1.0
 * @created 29-Aug-2024
 */
package edu.iuh.fit;

import java.util.ArrayList;


public class CourseList {
    private ArrayList<Course> courses;

    public CourseList() {
        courses = new ArrayList<>();
    }

    // Thêm khóa học
    public boolean addCourse(Course c) {
        for (Course x : courses) {
            if (x.getId().equalsIgnoreCase(c.getId())) {
                System.out.println("Khóa học đã tồn tại!");
                return false;
            }
        }
        courses.add(c);
        return true;
    }

    // Lấy danh sách
    public ArrayList<Course> getCourses() {
        return courses;
    }

    // Xóa khóa học theo ID
    public boolean removeCourse(String id) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equalsIgnoreCase(id)) {
                courses.remove(i);
                return true;
            }
        }
        System.out.println("Không tìm thấy khóa học để xóa!");
        return false;
    }

    // Tìm theo ID
    public Course findById(String id) {
        for (Course c : courses) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    // Tìm theo tên (chứa từ khóa)
    public ArrayList<Course> findByTitle(String keyword) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(c);
            }
        }
        return result;
    }

    // Tìm theo khoa
    public ArrayList<Course> findByDepartment(String dep) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getDepartment().equalsIgnoreCase(dep)) {
                result.add(c);
            }
        }
        return result;
    }

    // Sắp xếp theo tên (cách đơn giản: so sánh từng cặp rồi đổi chỗ)
    public void sortByTitle() {
        for (int i = 0; i < courses.size() - 1; i++) {
            for (int j = i + 1; j < courses.size(); j++) {
                if (courses.get(i).getTitle().compareToIgnoreCase(courses.get(j).getTitle()) > 0) {
                    Course temp = courses.get(i);
                    courses.set(i, courses.get(j));
                    courses.set(j, temp);
                }
            }
        }
    }

    // Tìm khóa học có số tín chỉ lớn nhất
    public Course findMaxCreditCourse() {
        if (courses.isEmpty()) return null;
        Course max = courses.get(0);
        for (Course c : courses) {
            if (c.getCredit() > max.getCredit()) {
                max = c;
            }
        }
        return max;
    }

    // Tìm khoa có nhiều khóa học nhất
    public String findDepartmentWithMostCourses() {
        if (courses.isEmpty()) return null;
        String result = "";
        int maxCount = 0;

        for (int i = 0; i < courses.size(); i++) {
            String dep = courses.get(i).getDepartment();
            int count = 0;
            for (int j = 0; j < courses.size(); j++) {
                if (courses.get(j).getDepartment().equalsIgnoreCase(dep)) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                result = dep;
            }
        }
        return result;
    }
}