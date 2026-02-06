package ishan.springframework.Spring_6_Web_app.bootstrap;

import ishan.springframework.Spring_6_Web_app.domain.author;
import ishan.springframework.Spring_6_Web_app.domain.book;
import ishan.springframework.Spring_6_Web_app.domain.publisher;
import ishan.springframework.Spring_6_Web_app.repositories.AuthorRepository;
import ishan.springframework.Spring_6_Web_app.repositories.BookRepository;
import ishan.springframework.Spring_6_Web_app.repositories.PublisherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {

    private AuthorRepository authorRepository;
    private BookRepository bookRepository;
    private PublisherRepository publisherRepository;

    public BootstrapData(AuthorRepository authorRepository, BookRepository bookRepository, PublisherRepository publisherRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.publisherRepository = publisherRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        author ishan = new author();
        ishan.setFirstname("Ishan");
        ishan.setLastname("Sharma");


        book springBoot = new book();
        springBoot.setTitle("Spring Boot Guide");
        springBoot.setIsbn("123456789");


        author ishan2 = new author();
        ishan2.setFirstname("Ishan2");
        ishan2.setLastname("Sharma2");


        book springBoot2 = new book();
        springBoot2.setTitle("Spring Boot Guide2");
        springBoot2.setIsbn("1234567892");


        author ishan3 = new author();
        ishan3.setFirstname("Ishan3");
        ishan3.setLastname("Sharma3");

        book springBoot3 = new book();
        springBoot3.setTitle("Spring Boot Guide3");
        springBoot3.setIsbn("1234567893");


        author ishansaved = authorRepository.save(ishan);
        book springBootSaved = bookRepository.save(springBoot);

        author ishansaved2 = authorRepository.save(ishan2);
        book springBootSaved2 = bookRepository.save(springBoot2);

        author ishansaved3 = authorRepository.save(ishan3);
        book springBootSaved3 = bookRepository.save(springBoot3);

        publisher publisher = new publisher();
        publisher.setPublishername("SFG Publishing");
        publisher.setCity("St Petersburg");
        publisher.setState("FL");

        publisher publisherSaved = publisherRepository.save(publisher);

        ishansaved.getBooks().add(springBootSaved);
        ishansaved2.getBooks().add(springBootSaved2);
        ishansaved3.getBooks().add(springBootSaved3);

        springBootSaved.getAuthors().add(ishansaved);
        springBootSaved2.getAuthors().add(ishansaved2);
        springBootSaved3.getAuthors().add(ishansaved3);

        springBootSaved.setPublisher(publisherSaved);
        springBootSaved2.setPublisher(publisherSaved);
        springBootSaved3.setPublisher(publisherSaved);

        bookRepository.save(springBootSaved);
        bookRepository.save(springBootSaved2);
        bookRepository.save(springBootSaved3);

        authorRepository.save(ishansaved);
        authorRepository.save(ishansaved2);
        authorRepository.save(ishansaved3);

        System.out.println("In BootStrap");
        System.out.println("Number of Authors: " + authorRepository.count());
        System.out.println("Number of Books: " + bookRepository.count());
        System.out.println("Number of Publishers: " + publisherRepository.count());

    }
}
