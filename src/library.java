class Library {
    private String name;
    static boolean archived=false;
    private LinkedList<Book> books;
    
    /**
     * Constructor para crear una biblioteca
     * @param name El nombre de la biblioteca
     * @param books 
     */
    public Library(String name, LinkedList<Book> books) {
        this.name = name;
        this.books = books;
    }
    
    // Getters
    public String getName() {
        return name;
    }
    public LinkedList<Book> getBooks() {
        return books; 
    }   
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    /**
     * Agrega un libro a la biblioteca
     * @param book El libro a agregar
     * @return true si se agregó exitosamente
     */
    public boolean addBook(Book book) {
        if (book != null) {
            // Se asume que no queremos duplicados (por ISBN).
            if (findBookByIsbn(book.getIsbn()) == null) {
                 return books.add(book);
            }
            return false;
        }
        return false;
   
    }
    
    /**
     * Elimina un libro de la biblioteca
     * @param book El libro a eliminar
     * @return true si se eliminó exitosamente
     */
    public boolean removeBook(Book book) {
        return books.remove(book);
    }
    
    /**
     * Busca un libro por ISBN
     * @param isbn El ISBN a buscar
     * @return El libro encontrado o null si no existe
     */
    public Book findBookByIsbn(String isbn) {
        for (int i = 0; i < books.size(); i++) {
           try{
            Book book = books.get(i);
            if (book.getIsbn().equals(isbn)) {
                    return book;
                }
            } catch (IndexOutOfBoundsException e) {
           } 
        }
        return null;
    }

    /**
     * Busca libros por título (búsqueda parcial)
     * @param title El título o parte del título a buscar
     * @return Lista enlazada con los libros encontrados
     */
    public LinkedList<Book> findBooksByTitle(String title) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
             try {
                Book book = books.get(i);
                if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                    foundBooks.add(book);
                }
            } catch (IndexOutOfBoundsException e) {}
        }
        return foundBooks;
    }
    
    /**
     * Busca libros por autor
     * @param authorName El nombre del autor a buscar
     * @return Lista enlazada con los libros del autor
     */
    public LinkedList<Book> findBooksByAuthor(String authorName) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            try {
                Book book = books.get(i);
                // Búsqueda exacta del autor (insensible a mayúsculas/minúsculas)
                if (book.getAuthor().equalsIgnoreCase(authorName)) {
                    foundBooks.add(book);
                }
            } catch (IndexOutOfBoundsException e) {}
        }
        return foundBooks;
    }
    
    /**
     * Obtiene todos los libros disponibles para préstamo
     * @return Lista enlazada con los libros disponibles
     */
    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> availableBooks = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            try {
                Book book = books.get(i);
                if (book.isAvailable()) {
                    availableBooks.add(book);
                }
            } catch (IndexOutOfBoundsException e) {}
        }
        return availableBooks;
    }
    
    /**
     * Obtiene todos los libros prestados
     * @return Lista enlazada con los libros prestados
     */
    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> loanedBooks = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            try {
                Book book = books.get(i);
                if (!book.isAvailable()) {
                    loanedBooks.add(book);
                }
            } catch (IndexOutOfBoundsException e) {}
        }
        return loanedBooks;
    }
    
    /**
     * Obtiene estadísticas de la biblioteca
     * @return String con las estadísticas
     */
    public String getStatistics() {
        int totalBooks = books.size();
        int availableBooks = getAvailableBooks().size();
        int loanedBooks = getLoanedBooks().size();
        
        return String.format(
            "Estadísticas de la Biblioteca:\n" +
            "- Total de Libros: %d\n" +
            "- Libros Disponibles: %d\n" +
            "- Libros Prestados: %d\n",
            name, totalBooks, availableBooks, loanedBooks
        );
    }
    
    /**
     * Representación legible de la biblioteca
     * @return String con la información de la biblioteca
     */
    @Override
    public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("");
    sb.append("BIBLIOTECA: ").append(this.name).append("\n");
    sb.append("Total de libros en colección: ").append(this.books.size()).append("\n");
    sb.append("");
    
    // 2. Mostrar la lista completa de libros usando LinkedList.toString()
    sb.append("Libros en la colección:");
    
    sb.append(this.books.toString()); 
    
    sb.append("");
    return sb.toString();
    }
};
