import java.io.FileWriter;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.util.*;
import jdk.javadoc.doclet.DocletEnvironment;
import org.w3c.dom.Document;

class DocumentEditor {
    private List<String> documentElements;
    private String renderedDocument;

    public DocumentEditor() {
        this.documentElements = new ArrayList<>();
        this.renderedDocument = "";
    }

    public void addText(String text) {
        documentElements.add(text);
    }

    public void addImg(String path) {
        documentElements.add(path);
    }

    public String renderDocument() {
        if (renderedDocument.isEmpty()) {
            StringBuilder result = new StringBuilder();
            for (String element : documentElements) {
                if (element.length() > 4 && element.endsWith(".png") || element.endsWith(".jpg")) {
                    result.append("[Image: ").append(element).append("]\n");
                } else {
                    result.append(element).append("\n");
                }
            }
            renderedDocument = result.toString();
        }
        return renderedDocument;
    }

    public void saveToFile() {
        try {
            FileWriter writer = new FileWriter("document.txt");
            writer.write(renderDocument());
            writer.close();
            System.out.println("Saved to file!");
        } catch (IOException e) {
            System.err.println("Error: nable to open file for writing.");
        }
    }
}

// documentElements =
// [
// "Jagrata Deb",
// "Software Engineer",
// "Details...",
// "/desktop/img/profilepic.png",
// ]

// String
// renderedDocument = "Jagrata Deb/nSoftware
// Engineer/nDetails.../n/n/desktop/img/profilepic.png/n"

class BadDesign {
    public static void main(String[] args) {
        DocumentEditor document = new DocumentEditor();

        document.addText("Jagrata Deb");
        document.addText("Software Engineer");
        document.addText("Silchar, Assam, India");
        document.addText("+91 9365XXXXXX");
        document.addImg("desktop/img/profilepic.png");

        document.renderDocument();

        document.saveToFile();
    }
}