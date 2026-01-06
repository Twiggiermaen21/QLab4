package myHexagonal.db_driven_adapter;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myHexagonal.core.domain.Book;
import myHexagonal.core.domain.BookDoesNotExistException;
import myHexagonal.core.driven_ports.BookRepository;
import myHexagonal.db_driven_adapter.domain.BookEntity;
import myHexagonal.db_driven_adapter.jparepository.HAAJpaRepository;

@Component
public class JpaBookRepository implements BookRepository {
   
@Autowired //enlaza repositorio y servicio
private HAAJpaRepository haaJpaRepository;
    @Override
public Book findById(Long id) {
Optional<BookEntity> bookEntityOptional = haaJpaRepository.findById(id);
BookEntity bookEntity = bookEntityOptional.orElseThrow(BookDoesNotExistException::new);
return bookEntity.toBook();
}
}
