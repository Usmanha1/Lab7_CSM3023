/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lab.dao;

import com.lab.bean.SubjectBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/student_system";
    private String jdbcUsername = "root";
    private String jdbcPassword = "admin"; 

    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public void insertSubject(SubjectBean subject) throws SQLException {
        String sql = "INSERT INTO registered_subjects (matric_no, subject_code, subject_name) VALUES (?, ?, ?)";
        try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, subject.getMatricNo());
            preparedStatement.setString(2, subject.getSubjectCode());
            preparedStatement.setString(3, subject.getSubjectName());
            preparedStatement.executeUpdate();
        }
    }

    public List<SubjectBean> selectAllSubjects(String matricNo) {
        List<SubjectBean> subjects = new ArrayList<>();
        String sql = "SELECT * FROM registered_subjects WHERE matric_no = ?";
        try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, matricNo);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                SubjectBean subject = new SubjectBean();
                subject.setId(rs.getInt("id"));
                subject.setMatricNo(rs.getString("matric_no"));
                subject.setSubjectCode(rs.getString("subject_code"));
                subject.setSubjectName(rs.getString("subject_name"));
                subjects.add(subject);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subjects;
    }

    public SubjectBean selectSubject(int id) {
        SubjectBean subject = null;
        String sql = "SELECT * FROM registered_subjects WHERE id = ?";
        try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                subject = new SubjectBean();
                subject.setId(rs.getInt("id"));
                subject.setMatricNo(rs.getString("matric_no"));
                subject.setSubjectCode(rs.getString("subject_code"));
                subject.setSubjectName(rs.getString("subject_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subject;
    }

    public boolean updateSubject(SubjectBean subject) throws SQLException {
        boolean rowUpdated;
        String sql = "UPDATE registered_subjects SET subject_code = ?, subject_name = ? WHERE id = ? AND matric_no = ?";
        try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, subject.getSubjectCode());
            statement.setString(2, subject.getSubjectName());
            statement.setInt(3, subject.getId());
            statement.setString(4, subject.getMatricNo());
            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }

    public boolean deleteSubject(int id, String matricNo) throws SQLException {
        boolean rowDeleted;
        String sql = "DELETE FROM registered_subjects WHERE id = ? AND matric_no = ?";
        try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setString(2, matricNo);
            rowDeleted = statement.executeUpdate() > 0;
        }
        return rowDeleted;
    }
}