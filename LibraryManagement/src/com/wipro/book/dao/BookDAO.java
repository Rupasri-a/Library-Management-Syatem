package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {

    public int CreateBook(BookBean bookBean) {

        int result = 0;

        String sql = "INSERT INTO book_tbl (isbn, book_name, author_code, book_type, cost) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bookBean.getIsbn());
            ps.setString(2, bookBean.getBookName());
            ps.setInt(3, bookBean.getAuthor().getAuthorCode());
            ps.setString(4, String.valueOf(bookBean.getBookType()));
            ps.setFloat(5, bookBean.getCost());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                result = 1;   
            }

        } catch (SQLException e) {
            
            result = 0;
        } catch (Exception e) {
            result = 0;
        }

        return result;
    }

    public BookBean fetchBook(String isbn) {

        BookBean bookBean = null;

        String sql = "SELECT ISBN, Book_title, Author_code, Book_type, Book_cost "
                   + "FROM Book_tbl WHERE ISBN = ?";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                bookBean = new BookBean();
                bookBean.setIsbn(rs.getString("ISBN"));
                bookBean.setBookName(rs.getString("Book_title"));
                int authorCode = rs.getInt("Author_code");
                AuthorDAO authorDao = new AuthorDAO();
                AuthorBean authorBean = authorDao.getAuthor(authorCode);
                bookBean.setAuthor(authorBean);
                bookBean.setBookType(rs.getString("Book_type").charAt(0));

                bookBean.setCost(rs.getFloat("Book_cost"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bookBean;
    }
}

