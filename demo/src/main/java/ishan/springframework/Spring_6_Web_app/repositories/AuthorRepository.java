package ishan.springframework.Spring_6_Web_app.repositories;

import ishan.springframework.Spring_6_Web_app.domain.author;
import org.springframework.data.repository.CrudRepository;

public interface AuthorRepository extends CrudRepository<author,Long> {

}
