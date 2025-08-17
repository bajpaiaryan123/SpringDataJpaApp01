package in.aryanit.repo;

import org.springframework.data.repository.CrudRepository;

import in.aryanit.entity.Book;

public interface BookRepository extends CrudRepository<Book, Integer> {
	
	

}
