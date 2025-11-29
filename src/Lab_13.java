import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Lab_13 {
    private static ArrayList<String> lines = new ArrayList<>();
    private static final String MENU_PROMPT = "A - Add  D - Delete  I - Insert  V - View  M - Move\nO - Open  S - Save  C - Clear  Q - Quit";
    private static final Scanner in = new Scanner(System.in);

    private static boolean needsToBeSaved = false;
    private static String currentFile = null;

    public static void main(String[] args) {
        boolean done = false;

        try {
            do {
                showList();
                showMenu();

                String cmd = SafeInput.getRegExString(in, "Enter menu choice: ", "[AaDdIiVvMmOoSsCcQq]");

                switch (cmd.toUpperCase()) {
                    case "A":
                        addItem();
                        break;
                    case "D":
                        deleteItem();
                        break;
                    case "I":
                        insertItem();
                        break;
                    case "V":
                        showList();
                        break;
                    case "M":
                        moveItem();
                        break;
                    case "O":
                        if (promptToSaveIfneedsToBeSaved()) {
                            openFile();
                        }
                        break;
                    case "S":
                        saveCurrentFile();
                        break;
                    case "C":
                        clearList();
                        break;
                    case "Q":
                        if (promptToSaveIfneedsToBeSaved()) {
                            System.out.println("Exiting.");
                            done = true;
                        }
                        break;
                }
            } while (!done);
        } catch (IOException e) {
            System.out.println("File operation failed: " + e.getMessage());
        }
    }

    private static void showList() {
        System.out.println("\n-----------------------------------");
        if (lines.isEmpty()) {
            System.out.println("The list is empty.");
        } else {
            for (int i = 0; i < lines.size(); i++) {
                System.out.printf("%2d %-75s%n", i + 1, lines.get(i));
            }
        }
        System.out.println("-----------------------------------\n");
        System.out.println("Current file: " + (currentFile == null ? "<none>" : currentFile) + "   " + (needsToBeSaved ? "[Unsaved changes]" : ""));
    }

    private static void showMenu() {
        System.out.println("\n-----------------------------------");
        System.out.println(MENU_PROMPT);
        System.out.println("-----------------------------------\n");
    }

    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add: ");
        lines.add(item);
        needsToBeSaved = true;
    }

    private static void deleteItem() {
        if (lines.isEmpty()) {
            System.out.println("The list is empty, nothing to delete.");
            return;
        }
        int itemNum = SafeInput.getRangedInt(in, "Enter item number to delete", 1, lines.size());
        String removed = lines.remove(itemNum - 1);
        System.out.println(removed + " was removed from the list.");
        needsToBeSaved = true;
    }

    private static void insertItem() {
        int pos = SafeInput.getRangedInt(in, "Enter the position to insert the item", 1, lines.size() + 1);
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to insert into the list");
        lines.add(pos - 1, item);
        needsToBeSaved = true;
    }

    private static void moveItem() {
        if (lines.size() < 2) {
            System.out.println("Need at least two items to move.");
            return;
        }
        int from = SafeInput.getRangedInt(in, "Enter the item number to move", 1, lines.size());
        int to = SafeInput.getRangedInt(in, "Enter the new position for the item", 1, lines.size());
        if (from == to) {
            System.out.println("Source and destination are the same. No change made.");
            return;
        }
        String item = lines.remove(from - 1);
        lines.add(to - 1, item);
        System.out.println("Moved item to position " + to + ".");
        needsToBeSaved = true;
    }

    private static void clearList() {
        if (lines.isEmpty()) {
            System.out.println("List already empty.");
            return;
        }
        String resp = SafeInput.getRegExString(in, "Are you sure you want to clear the list? (Y/N): ", "[YyNn]");
        if (resp.equalsIgnoreCase("Y")) {
            lines.clear();
            needsToBeSaved = true;
            System.out.println("List cleared.");
        } else {
            System.out.println("Clear canceled.");
        }
    }

    private static boolean promptToSaveIfneedsToBeSaved() throws IOException {
        if (!needsToBeSaved) return true;
        String resp = SafeInput.getRegExString(in, "Current list has unsaved changes. Save before continuing? (Y/N): ", "[YyNn]");
        if (resp.equalsIgnoreCase("Y")) {
            return saveCurrentFile();
        } else
        {
            return true;
        }
    }

    private static boolean saveCurrentFile() throws IOException {
        if (currentFile == null) {
            String fname = SafeInput.getNonZeroLenString(in, "Enter filename to save (without extension or with .txt): ");
            currentFile = ensureTxtExtension(fname);
        }
        saveFile(currentFile, lines);
        needsToBeSaved = false;
        System.out.println("Saved to " + currentFile);
        return true;
    }

    private static void openFile() throws IOException {
        String fname = SafeInput.getNonZeroLenString(in, "Enter filename to open (without extension or with .txt): ");
        String fx = ensureTxtExtension(fname);
        List<String> loaded = loadFile(fx);
        lines = new ArrayList<>(loaded);
        currentFile = fx;
        needsToBeSaved = false;
        System.out.println("Loaded " + fx + " (" + lines.size() + " lines).");
    }

    private static void saveFile(String filename, List<String> contents) throws IOException {
        Path p = Paths.get(filename);
        Files.write(p, contents, StandardCharsets.UTF_8);
    }

    private static List<String> loadFile(String filename) throws IOException {
        Path p = Paths.get(filename);
        return Files.readAllLines(p, StandardCharsets.UTF_8);
    }

    private static String ensureTxtExtension(String name) {
        if (name.toLowerCase().endsWith(".txt")) return name;
        return name + ".txt";
    }
}