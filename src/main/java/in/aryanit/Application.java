package in.aryanit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.aryanit.entity.Book;
import in.aryanit.repo.BookRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context 
		                           = SpringApplication.run(Application.class, args);
		
		BookRepository repo = context.getBean(BookRepository.class);
		
		//System.out.println(repo.getClass().getName());
	
	    Book b = new Book();
	    b.setBookId(102);
	    b.setBookName("Python");
		b.setBookPrice(2532.34);
		
		
		repo.save(b);
	}

}
