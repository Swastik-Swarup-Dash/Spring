package ishan.springframework.Spring_6_Web_app.repositories;

import ishan.springframework.Spring_6_Web_app.domain.publisher;
import org.springframework.data.repository.CrudRepository;

public interface PublisherRepository extends CrudRepository<publisher, Long> {
}
