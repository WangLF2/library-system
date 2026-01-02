package com.library.librarysystem.service.impl;

import com.library.librarysystem.common.Constant;
import com.library.librarysystem.entity.BookInfo;
import com.library.librarysystem.repository.BookInfoRepository;
import com.library.librarysystem.service.BookInfoService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookInfoServiceImpl implements BookInfoService {
    @Resource
    private BookInfoRepository bookInfoRepository;

    @Override
    public List<BookInfo> findAllNormal() {
        return bookInfoRepository.findByStatus(Constant.BOOK_STATUS_NORMAL);
    }

    @Override
    public List<BookInfo> findAll() {
        return bookInfoRepository.findAll();
    }

    @Override
    public BookInfo getById(Long id) {
        BookInfo book = bookInfoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("图书不存在"));
        // 校验图书状态
        if (book.getStatus().equals(Constant.BOOK_STATUS_DOWN)) {
            throw new RuntimeException("该图书已下架，无法借阅");
        }
        // 校验库存
        if (book.getStock() <= 0) {
            throw new RuntimeException("该图书库存不足，无法借阅");
        }
        return book;
    }

    @Override
    public BookInfo getByIdForAdmin(Long id) {
        return bookInfoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("图书不存在"));
    }

    @Override
    public List<BookInfo> search(String keyword) {
        return bookInfoRepository.searchBook(keyword);
    }

    @Override
    public List<BookInfo> findByCategory(String category) {
        return bookInfoRepository.findByCategoryAndStatus(category, Constant.BOOK_STATUS_NORMAL);
    }

    @Override
    @Transactional
    public BookInfo addBook(BookInfo bookInfo) {
        // 校验ISBN是否已存在
        bookInfoRepository.findByIsbn(bookInfo.getIsbn()).ifPresent(book -> {
            throw new RuntimeException("ISBN已存在，请检查");
        });
        // 设置默认状态
        if (bookInfo.getStatus() == null) {
            bookInfo.setStatus(Constant.BOOK_STATUS_NORMAL);
        }
        if (bookInfo.getStock() == null) {
            bookInfo.setStock(0);
        }
        return bookInfoRepository.save(bookInfo);
    }

    @Override
    @Transactional
    public BookInfo updateBook(BookInfo bookInfo) {
        // 检查图书是否存在
        BookInfo existBook = getByIdForAdmin(bookInfo.getId());
        // 如果修改了ISBN，需要检查是否与其他图书重复
        if (!existBook.getIsbn().equals(bookInfo.getIsbn())) {
            bookInfoRepository.findByIsbn(bookInfo.getIsbn()).ifPresent(book -> {
                if (!book.getId().equals(bookInfo.getId())) {
                    throw new RuntimeException("ISBN已被其他图书使用");
                }
            });
        }
        return bookInfoRepository.save(bookInfo);
    }

    @Override
    @Transactional
    public void deleteBook(Long bookId) {
        BookInfo book = getByIdForAdmin(bookId);
        // 不真正删除，只是下架
        book.setStatus(Constant.BOOK_STATUS_DOWN);
        bookInfoRepository.save(book);
    }

    @Override
    @Transactional // 事务控制：库存操作失败则回滚
    public void reduceStock(Long bookId) {
        BookInfo book = getById(bookId);
        book.setStock(book.getStock() - 1);
        bookInfoRepository.save(book);
    }

    @Override
    @Transactional
    public void addStock(Long bookId) {
        BookInfo book = getById(bookId);
        book.setStock(book.getStock() + 1);
        bookInfoRepository.save(book);
    }
}