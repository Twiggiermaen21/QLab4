package myHexagonal.core.driver_ports;

import myHexagonal.core.domain.Book;
import myHexagonal.core.driven_ports.BookRepository;
import org.springframework.stereotype.Service; // <--- WAŻNE: Import

@Service
public class BookServiceImpl implements BookService {

    private BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book getBook(Long id) {
        return bookRepository.findById(id);
    }
}