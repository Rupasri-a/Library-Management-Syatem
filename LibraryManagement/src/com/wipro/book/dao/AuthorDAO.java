package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDAO {

    
    public AuthorBean getAuthor(int authorCode) {

        AuthorBean authorBean = null;
        String sql = "SELECT author_code, author_name, contact_no FROM author WHERE author_code = ?";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, authorCode);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                authorBean = new AuthorBean();
                authorBean.setAuthorCode(rs.getInt("author_code"));
                authorBean.setAuthorName(rs.getString("author_name"));
                authorBean.setContactNo(rs.getLong("contact_no"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return authorBean; 
    }

    public AuthorBean getAuthor(String authorName) {

        AuthorBean authorBean = null;
        String sql = "SELECT author_code, author_name, contact_no FROM author WHERE author_name = ?";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, authorName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                authorBean = new AuthorBean();
                authorBean.setAuthorCode(rs.getInt("author_code"));
                authorBean.setAuthorName(rs.getString("author_name"));
                authorBean.setContactNo(rs.getLong("contact_no"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return authorBean; 
    }
}