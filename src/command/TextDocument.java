package command;

public class TextDocument {
    private final StringBuilder buffer;

    public TextDocument() {
        this.buffer = new StringBuilder();
    }

    public TextDocument(String initialText) {
        this.buffer = new StringBuilder(initialText);
    }

    public void insert(int position, String text) {
        if (position < 0 || position > buffer.length()) {
            throw new IllegalArgumentException("Invalid position: " + position);
        }
        buffer.insert(position, text);
    }

    public String delete(int position, int length) {
        if (position < 0 || position > buffer.length()) {
            throw new IllegalArgumentException("Invalid position: " + position);
        }
        if (length < 0 || position + length > buffer.length()) {
            throw new IllegalArgumentException("Invalid length: " + length);
        }
        String deleted = buffer.substring(position, position + length);
        buffer.delete(position, position + length);
        return deleted;
    }

    public String getText() {
        return buffer.toString();
    }

    public int length() {
        return buffer.length();
    }
}
