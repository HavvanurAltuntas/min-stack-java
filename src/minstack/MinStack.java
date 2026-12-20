/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// STUDENT_ID:244101054
// STUDENT_NAME:Havvanur Altuntaş

package minstack;

public class MinStack{

    // READY / HAZIR: a simple linked stack of int values (the same as the lab's LinkedStack).
    private static class IntStack{

        private class Node{
            int value;
            Node next;

            Node(int value){
                this.value=value;
            }
        }

        private Node top;
        private int size;

        void push(int value){
            Node node=new Node(value);
            node.next=top;
            top=node;
            size++;
        }

        int pop(){
            if(isEmpty()){
                throw new RuntimeException("Stack is empty");
            }
            int value=top.value;
            top=top.next;
            size--;
            return value;
        }

        int peek(){
            if(isEmpty()){
                throw new RuntimeException("Stack is empty");
            }
            return top.value;
        }

        boolean isEmpty(){
            return top==null;
        }

        int size(){
            return size;
        }
    }

    // READY / HAZIR
    private final IntStack values=new IntStack();   // all values
    private final IntStack mins=new IntStack();     // top = current minimum

    /** TODO 1: put value on top. Also push it to 'mins' when it is a new minimum (<=). */
    public void push(int value){
        // TODO
        values.push(value);
        if(mins.isEmpty()||value<=mins.peek()){
            mins.push(value);
        }
    }
    

    /** TODO 2: remove and return the top value. Empty: throw new RuntimeException("Stack is empty"). */
    public int pop(){
        // TODO
        if(isEmpty()){
            throw new RuntimeException("Stack is empty");
        }
        int removedValue=values.pop();
        if(removedValue==mins.peek()){
            mins.pop();
        }
        return removedValue;
    }

    /** TODO 3: return the smallest value in O(1). Empty: throw new RuntimeException("Stack is empty"). */
    public int getMin(){
        // TODO
        if(isEmpty()){
            throw new RuntimeException("Stack is empty");
        }
        return mins.peek();
    }

    // READY / HAZIR
    public int peek(){
        return values.peek();
    }

    // READY / HAZIR
    public boolean isEmpty(){
        return values.isEmpty();
    }

    // READY / HAZIR
    public int size(){
        return values.size();
    }
    
public static void main(String[] args){

     MinStack s=new MinStack();
        s.push(5);
        s.push(3);
        s.push(7);
        s.push(3);
        check("getMin() after 5 3 7 3",3,s.getMin());
        check("pop()",3,s.pop());
        check("getMin()",3,s.getMin());
        check("pop()",7,s.pop());
        check("pop()",3,s.pop());
        check("getMin()",5,s.getMin());
        check("size()",1,s.size());
        try{
            new MinStack().getMin();
            System.out.println("FAIL getMin() on empty stack must throw RuntimeException");
        }catch(RuntimeException e){
            System.out.println("OK   getMin() on empty stack throws: "+e.getMessage());
        }
    }

    private static void check(String what, int expected, int actual){
        System.out.printf("%s %-26s expected %-4d yours %d%n",
                expected == actual ? "OK  " : "FAIL", what, expected, actual);
    }
}
    
