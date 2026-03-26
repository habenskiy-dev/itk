package org.example;

import java.util.EmptyStackException;
import java.util.Stack;

public class StackHistory implements History {
    private final Stack<String> buffer = new Stack<>();

    @Override
    public void save(String str) {
        buffer.push(str);
    }

    @Override
    public String undo() {
        try {
            return buffer.pop();
        } catch (EmptyStackException e) {
            return "";
        }
    }
}
