import java.util.Queue;

class Book {
    private String title;
    private String isbn;
    private String author;
    private int publicationYear;
    private boolean available;
    private int timesLoaned;
    static int contador = 0;
    private Queue<Usuario> waitingList;

    /**
     * Constructor completo para crear un libro
     * @param title El título del libro
     * @param isbn El identificador único ISBN
     * @param author El autor del libro
     * @param publicationYear El año de publicación
     */
    public Book(String title, String isbn, String author, int publicationYear) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
        this.timesLoaned = 0;
    }
    
    // Getters
    public String getTitle() {
        return title;
    }
    public String getIsbn() {
        return isbn;
    }
    public String getAuthor() {
        return author;
    }
    public int getPublicationYear() {
        return publicationYear;
    }
    public boolean isAvailable() {
        return available;
    }
    public int getTimesLoaned() {
        return timesLoaned;
    }
    
    // Setters
    public void setTitle(String title) {
        this.title = title;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    public void setTimesLoaned(int timesLoaned) {
        this.timesLoaned = timesLoaned;
    }
    
    /**
     * Presta el libro si está disponible
     * @return true si se pudo prestar, false si no estaba disponible
     */
    public boolean lend() {
        if (available) {
            available = false;
            timesLoaned++;
            return true;
        }
        return false;
    }
    
    /**
     * Devuelve el libro, marcándolo como disponible
     */
    public void returnBook() {
        available = true;
    }

    public boolean addUserToWaitList(Usuario usuario) {
        if (waitingList.contains(usuario)) { 
        System.out.println("Error: " + usuario.getName() + " ya está en la lista de espera.");
        return false;
    }

    waitingList.offer(usuario); 
    System.out.println("-> " + usuario.getName() + " agregado a la espera por '" + this.title + "'. Posición: " + waitingList.size());
    return true;
}

    public Usuario peekNextWaitingUser() {
        return waitingList.peek(); 
    }
    
    public int getWaitingListSize() {
        return waitingList.size();
    }
    
    /**
     * Representación legible del libro
     * @return String con la información del libro
     */
    @Override
public String toString() {
    String status = available ? "Disponible" : "Prestado";
    
    int esperaSize = (waitingList == null) ? 0 : waitingList.size(); 
    
    return String.format(
        "Título: %s | Autor: %s | ISBN: %s | Estado: %s (Espera: %d usuarios)",
        title, author, isbn, status, esperaSize
    );
}
}