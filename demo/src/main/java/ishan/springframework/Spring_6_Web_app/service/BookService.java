package ishan.springframework.Spring_6_Web_app.service;

import ishan.springframework.Spring_6_Web_app.domain.book;

public interface BookService {
    
    Iterable<book> findAllBooks();
}
