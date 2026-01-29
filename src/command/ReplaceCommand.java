package command;

public class ReplaceCommand implements Command {
    private final TextDocument document;
    private final int position;
    private final String oldText;
    private final String newText;

    public ReplaceCommand(TextDocument document, int position, String oldText, String newText) {
        this.document = document;
        this.position = position;
        this.oldText = oldText;
        this.newText = newText;
    }

    @Override
    public void execute() {
        document.delete(position, oldText.length());
        document.insert(position, newText);
    }

    @Override
    public void undo() {
        document.delete(position, newText.length());
        document.insert(position, oldText);
    }

    @Override
    public String getDescription() {
        return "Replace \"" + oldText + "\" with \"" + newText + "\" at position " + position;
    }
}
