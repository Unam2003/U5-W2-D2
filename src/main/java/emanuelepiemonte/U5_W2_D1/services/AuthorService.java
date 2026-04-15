package emanuelepiemonte.U5_W2_D1.services;

import emanuelepiemonte.U5_W2_D1.entities.Author;
import emanuelepiemonte.U5_W2_D1.exceptions.BadRequestException;
import emanuelepiemonte.U5_W2_D1.exceptions.NotFoundException;
import emanuelepiemonte.U5_W2_D1.payloads.NewAuthorPayload;
import emanuelepiemonte.U5_W2_D1.repositories.AuthorRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AuthorService {
    //private List<Author> authorsDB = new ArrayList<>();
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public Page<Author> findAll(int page, int size, String sortBy) {
        if (size > 100 || size < 0) size = 10;
        if (page < 0) page = 0;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return this.authorRepository.findAll(pageable);
    }

    public Author saveAuthor(NewAuthorPayload body) {
        if (this.authorRepository.existsByEmail(body.getEmail()))
            throw new BadRequestException("L'indirizzo email " + body.getEmail() + " è già in uso!");
        Author newAuthor = new Author(body.getName(), body.getLastname(), body.getEmail(), body.getDateOfBirth());
        //this.authorsDB.add(newAuthor);
        Author saveAuthor = this.authorRepository.save(newAuthor);
        log.info("L'autore " + newAuthor.getIdAuthor() + " è stato creato correttamente");
        return newAuthor;
    }

    public Author findById(long authorId) {
//        Author found = null;
//
//        for (Author author : authorsDB) {
//            if (author.getId() == authorId) found = author;
//        }
//        if (found == null) throw new NotFoundException(authorId);
//        return found;
        return this.authorRepository.findById(authorId).orElseThrow(() -> new NotFoundException(authorId));
    }

    public Author findByIdAndUpdate(long authorId, NewAuthorPayload body) {
        Author found = this.findById(authorId);

        if (!found.getEmail().equals(body.getEmail())) {
            if (this.authorRepository.existsByEmail(body.getEmail()))
                throw new BadRequestException("L'inditizzo email " + body.getEmail() + " è già in uso");
        }

        found.setName(body.getName());
        found.setLastname(body.getLastname());
        found.setEmail(body.getEmail());
        found.setDateOfBirth(body.getDateOfBirth());

        Author updateAuthor = this.authorRepository.save(found);
        log.info("L'utente " + updateAuthor.getIdAuthor() + " è stato modificato correttamente");
        return updateAuthor;
    }

    public void findByIdAndDelete(long authorId) {
        Author found = this.findById(authorId);
        this.authorRepository.delete(found);
    }
}




