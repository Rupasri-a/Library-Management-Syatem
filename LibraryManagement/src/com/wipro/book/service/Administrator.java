package com.wipro.book.service;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.BookDAO;

public class Administrator {

    public String addBook(BookBean bookBean) {

        if (bookBean == null ||
            bookBean.getBookName() == null || bookBean.getBookName().isEmpty() ||
            bookBean.getIsbn() == null || bookBean.getIsbn().isEmpty() ||
            (bookBean.getBookType() != 'G' && bookBean.getBookType() != 'T') ||
            bookBean.getCost() == 0 ||
            bookBean.getAuthor() == null ||
            bookBean.getAuthor().getAuthorName() == null ||
            bookBean.getAuthor().getAuthorName().isEmpty()) {

            return "INVALID";
        }

        BookDAO bookDao = new BookDAO();
        int result = bookDao.CreateBook(bookBean);

        if (result == 1)
            return "SUCCESS";
        else
            return "FAILURE";
    }

    public BookBean viewBook(String isbn) {

        BookDAO bookDao = new BookDAO();
        BookBean bookBean = bookDao.fetchBook(isbn);

        if (bookBean != null)
            return bookBean;
        else
            return null;
    }
}
