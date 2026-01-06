package myHexagonal.core.driver_ports;
import myHexagonal.core.domain.Book;

public interface BookService {
    Book getBook(Long id);
}