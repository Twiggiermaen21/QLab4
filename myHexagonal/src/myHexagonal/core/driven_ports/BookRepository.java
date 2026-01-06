package myHexagonal.core.driven_ports;
import myHexagonal.core.domain.Book;

public interface BookRepository {
    Book findById(Long id);
}