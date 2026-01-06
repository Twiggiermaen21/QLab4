package myHexagonal;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import myHexagonal.core.driven_ports.BookRepository;
import myHexagonal.core.driver_ports.BookService;
import myHexagonal.core.driver_ports.BookServiceImpl;

@Configuration
public class SpringBeans {
        @Bean
        BookService bookService(final BookRepository bookRepository) {
            return new BookServiceImpl(bookRepository);

        
        
        }



}