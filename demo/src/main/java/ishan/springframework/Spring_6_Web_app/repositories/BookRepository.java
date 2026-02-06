package ishan.springframework.Spring_6_Web_app.repositories;

import ishan.springframework.Spring_6_Web_app.domain.book;
import org.springframework.data.repository.CrudRepository;

public interface BookRepository extends CrudRepository<book,Long> {

}
