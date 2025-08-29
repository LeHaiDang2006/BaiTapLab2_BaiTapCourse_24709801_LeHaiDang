package edu.iuh.fit;

/**
 * @description Lớp mô tả thông tin khóa học trong trường học
 * @author Le Hai Dang
 * @version 1.0
 * @created 29-Aug-2024
 */
public class Course {
    private String id;        // Mã khóa học
    private String title;     // Tên khóa học
    private int credit;       // Số tín chỉ (>0)
    private String department; // Khoa phụ trách

    public Course(String id, String title, int credit, String department) {
        this.id = id;
        this.title = title;
        this.credit = credit;
        this.department = department;
    }

    // Getter
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getCredit() {
        return credit;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return id + " - " + title + " - " + credit + " tín chỉ - " + department;
    }
}