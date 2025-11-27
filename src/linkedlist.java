class LinkedList<T> {
    private Node<T> head;
    private int size;     

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    public boolean add(T data) {
        Node<T> newNode = new Node<>(data);
        if (this.head == null) {
            this.head = newNode;
        } else {
            Node<T> current = this.head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        this.size++;
        return true;
    }

    public T get(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("Índice " + index + " fuera de rango.");
        }

        Node<T> current = this.head;
        int count = 0;
        while (count < index) {
            current = current.next;
            count++;
        }
        return current.data;
    }
    
    public boolean remove(T data) {
        if (this.head == null) {
            return false;
        }

        if (this.head.data.equals(data)) {
            this.head = this.head.next;
            this.size--;
            return true;
        }

        Node<T> current = this.head;
        Node<T> previous = null;

        while (current != null && !current.data.equals(data)) {
            previous = current;
            current = current.next;
        }

        if (current == null) {
            return false; 
        } else {
            previous.next = current.next;
            this.size--;
            return true;
        }
    }
    
    public boolean contains(T data) {
        Node<T> current = this.head;
        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
    
    public boolean isEmpty() {
        return this.head == null;
    }
    
    public void clear() {
        this.head = null;
        this.size = 0;
    }
    
    public int size() {
        return this.size;
    }
    
    @Override
    public String toString() {
        if (this.head == null) {
            return "LinkedList [] (size: 0)";
        }
        StringBuilder sb = new StringBuilder("LinkedList [");
        Node<T> current = this.head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("(size: ").append(this.size).append(")");
        return sb.toString();
    }
};