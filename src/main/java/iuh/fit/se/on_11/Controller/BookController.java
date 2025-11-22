package iuh.fit.se.on_11.Controller;

import iuh.fit.se.on_11.entity.Authors;
import iuh.fit.se.on_11.entity.Book;
import iuh.fit.se.on_11.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("authors", bookService.findAllAuthors());
        return "books"; // Thymeleaf template: books.html
    }

    @PostMapping("/books")
    public String addBook(@RequestParam String title,
                          @RequestParam Double price,
                          @RequestParam Long authorId) {
        Authors author = bookService.findAllAuthors()
                .stream()
                .filter(a -> a.getId().equals(authorId))
                .findFirst()
                .orElseThrow();
        Book book = new Book();
        book.setTitle(title);
        book.setPrice(price);
        book.setAuthor(author);
        bookService.save(book);
        return "redirect:/books";
    }
}

