package application.maze;

public class Stack<T>{

    private T[] stack;
    private int size;
    private int capacity;
    
    // Suppress unchecked warnings for the stack constructor.
    @SuppressWarnings("unchecked")

    // Constructor for the stack class. Initializes the stack array and sets the size and capacity.
    public Stack(int capacity){
        this.stack = (T[]) new Object[capacity];
        this.size = 0;
        this.capacity = capacity;
    }

    // Pushes or adds a value onto the stack. If the stack is full, print an error message.
    public void push(T value){
        if (!this.stackFull()){
            this.stack[size] = value;
            size++;
        }
        else{
            System.err.println("OVERFLOW");
        }
    }

    // Pops or deletes a value from the stack. If the stack is empty, print an error message and return null.
    public T pop(){
        T element = null;

        if (!this.stackEmpty()){
            element = this.stack[size - 1];
            size--;
        }
        else{
            System.err.println("UNDERFLOW");
        }
    
        return element;
    }

    // Returns the top element of the stack without removing it. If the stack is empty, print an error message and return null. 
    public T top(){
        T element = null;

        if (!this.stackEmpty()){
            element = this.stack[size - 1];
        }
        else{
            System.err.println("UNDERFLOW");
        }

        return element;
    }

    // Returns true if the stack is empty, false otherwise.
    public boolean stackEmpty(){
        return this.size == 0;
    }

    // Returns true if the stack is full, false otherwise.
    public boolean stackFull(){
        return this.size == this.capacity;
    }

    // Clears the stack by setting the size to 0;
    public void clear(){
    	size = 0;
    }

    // Prints the elements of the stack from bottom to top.
    public void printElements(){
        for (int i = 0; i < this.size; i++){
            T value = this.stack[i];

            System.out.print(value);

            if (i != this.size - 1){
                System.out.print(", ");
            }
        }
    }   
}