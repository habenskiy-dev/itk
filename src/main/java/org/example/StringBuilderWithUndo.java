package org.example;


public class StringBuilderWithUndo {

    private StringBuilder stringBuilder = new StringBuilder();
    private final History history = new StackHistory();

    public StringBuilderWithUndo append(String str) {
        history.save(this.stringBuilder.toString());
        this.stringBuilder.append(str);
        return this;
    }

    @Override
    public String toString() {
        return stringBuilder.toString();
    }

    public void undo() {
        this.stringBuilder = new StringBuilder(history.undo());
    }

    public static void main(String[] args) {
        StringBuilderWithUndo builder = new StringBuilderWithUndo();
        builder.append("Hello").append("%");
        System.out.println(builder);
        builder.append("world");
        System.out.println(builder);
        builder.undo();
        System.out.println(builder);
        builder.undo();
        System.out.println(builder);
        builder.undo();
        builder.undo();
        builder.undo();
        System.out.println(builder);
    }
}
