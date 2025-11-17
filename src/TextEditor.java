import java.util.Scanner;
import java.util.Stack;

public class TextEditor {

    private String text = "";
    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();

    public void show() {
        System.out.println("\n=== TEKS SAAT INI ===");
        System.out.println(text.isEmpty() ? "(kosong)" : text);
        System.out.println("====================\n");
    }

    public void write(String newText) {
        undoStack.push(text);
        redoStack.clear();
        if (!text.isEmpty()) {
            text += " "; 
        }
        text += newText;
        System.out.println("Teks berhasil ditambahkan.");
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
            System.out.println("Undo berhasil.");
        } else {
            System.out.println("Tidak ada aksi untuk di-undo.");
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
            System.out.println("Redo berhasil.");
        } else {
            System.out.println("Tidak ada aksi untuk di-redo.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TextEditor editor = new TextEditor();

        int pilihan;

        do {
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Write");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Show");
            System.out.println("5. Exit");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                System.out.print("Masukkan teks: ");
                String teks = input.nextLine();
                editor.write(teks);

            } else if (pilihan == 2) {
                editor.undo();

            } else if (pilihan == 3) {
                editor.redo();

            } else if (pilihan == 4) {
                editor.show();

            } else if (pilihan == 5) {
                System.out.println("Program selesai.");

            } else {
                System.out.println("Pilihan tidak valid.");
            }

            System.out.println();

        } while (pilihan != 5);

        input.close();
    }
}
