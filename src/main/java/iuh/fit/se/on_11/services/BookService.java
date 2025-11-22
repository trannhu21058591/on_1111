package iuh.fit.se.on_11.services;

import iuh.fit.se.on_11.Repository.AuthorRepository;
import iuh.fit.se.on_11.Repository.BookRepository;
import iuh.fit.se.on_11.entity.Authors;
import iuh.fit.se.on_11.entity.Book;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public List<Authors> findAllAuthors() {
        return authorRepository.findAll();
    }

    public Book save(Book book) {
        return bookRepository.save(book);
    }




}
