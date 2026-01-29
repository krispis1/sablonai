package command;

public class CommandDemo {
    public static void main(String[] args) {
        TextDocument document = new TextDocument();
        CommandHistory history = new CommandHistory();
        
        Command insertHello = new InsertCommand(document, 0, "Hello");
        history.execute(insertHello);
        System.out.println(document.getText());

        Command insertWorld = new InsertCommand(document, document.length(), "World");
        history.execute(insertWorld);
        System.out.println(document.getText());

        history.undo();

        System.out.println(document.getText());

        history.redo();

        System.out.println(document.getText());
    }
}
