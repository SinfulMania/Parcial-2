class Usuario {
    private String name;
    
    public Usuario(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}

public class parcial {
    public static void main(String[] args) {
        LinkedList<Book> bookList = new LinkedList<>(); 
        Library library = new Library("Biblioteca Central de Algoritmos", bookList);
        Book b1 = new Book("Patrones de Diseño", "100-111", "Gang of Four", 1994);
        Book b2 = new Book("Cien Años de Soledad", "200-222", "Gabriel García Márquez", 1967);
        Book b3 = new Book("Clean Code", "300-333", "Robert C. Martin", 2008);
        Book b4 = new Book("Codigo limpio: Edición Revisada", "400-444", "Robert C. Martin", 2017);
        Usuario usuarioA = new Usuario("Alice");
        Usuario usuarioB = new Usuario("Bob");
        Usuario usuarioC = new Usuario("Charlie");
        
        System.out.println("Total de Libros Instanciados: " + library.getBooks());
        
        System.out.println("Libreria:");
        
        library.addBook(b1); 
        library.addBook(b2); 
        library.addBook(b3);
        library.addBook(b4); 
        
        System.out.println("Estado de la Biblioteca después de añadir libros:");
        System.out.println();
        
        System.out.println("Consulta de estado");
        System.out.println("Total de libros(size): " + library.getBooks().size());
        System.out.println("¿La lista está vacía? " + library.getBooks().isEmpty());

        System.out.println("Busqueda por ISBN");
        Book foundBook = library.findBookByIsbn("300-333");
        System.out.println("Libro encontrado por ISBN 300-333: " + (foundBook != null ? foundBook.getTitle() : "No encontrado"));

        System.out.println("Busqueda por autor");
        LinkedList<Book> martinBooks = library.findBooksByAuthor("Robert C. Martin");
        System.out.println("Libros de Robert C. Martin (total: " + martinBooks.size() + "):");
        System.out.println(martinBooks); 

        System.out.println("Busqueda por titulo");
        LinkedList<Book> cleanBooks = library.findBooksByTitle("Clean");
        System.out.println("Libros que contienen 'Clean' (total: " + cleanBooks.size() + "):");
        System.out.println(cleanBooks); 
        
        System.out.println("Gestion de prestamos y espera");
        
        b3.lend();
        System.out.println("Estado de b3 después de prestar: " + b3.isAvailable()); 
        System.out.println("Intento de segundo préstamo de b3: " + b3.lend()); 
        
        System.out.println("Cola de espera");
        b3.addUserToWaitList(usuarioA); 
        b3.addUserToWaitList(usuarioB); 
        b3.addUserToWaitList(usuarioC); 

        System.out.println("Próximo en la espera: " + b3.peekNextWaitingUser()); 
        System.out.println("Tamaño de la cola: " + b3.getWaitingListSize()); 
        

    
        System.out.println("\n--- DEVOLUCIÓN Y PRÉSTAMO AUTOMÁTICO ---");
        b3.returnBook();
        
        System.out.println("Tamaño de la cola restante: " + b3.getWaitingListSize());
        System.out.println("Próximo en la espera: " + b3.peekNextWaitingUser()); 
        System.out.println("Estado de b3: " + b3.isAvailable());

        b3.returnBook();
        System.out.println("Próximo en la espera: " + b3.peekNextWaitingUser());

        System.out.println("Estadisticas");

        LinkedList<Book> availabe = library.getAvailableBooks();
        LinkedList<Book> loaned = library.getLoanedBooks();
        
        System.out.println(library.getStatistics());

        System.out.println("Eliminar elementos");
        System.out.println("Intentando eliminar 'Cien Años': " + library.removeBook(b2));
        System.out.println("Total de libros después de eliminar b2: " + library.getBooks().size()); 
        System.out.println(library);

        System.out.println("Eliminar todo");
        library.getBooks().clear();
        System.out.println("Tamaño después del clear: " + library.getBooks().size());
        System.out.println("¿Lista vacía? " + library.getBooks().isEmpty());
    }
};