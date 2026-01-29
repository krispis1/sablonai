package command;

public class DeleteCommand implements Command {
    private final TextDocument document;
    private final int position;
    private final int length;
    private String deletedText;

    public DeleteCommand(TextDocument document, int position, int length) {
        this.document = document;
        this.position = position;
        this.length = length;
    }

    @Override
    public void execute() {
        deletedText = document.delete(position, length);
    }

    @Override
    public void undo() {
        document.insert(position, deletedText);
    }

    @Override
    public String getDescription() {
        return "Delete " + length + " characters at position " + position;
    }
}
