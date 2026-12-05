import java.util.*;

class FileSizeCalculator {

    static int calculateSize(Object item) {

        if (item instanceof Integer) {
            return (Integer) item;  // Base case
        }

        Map<String, Object> directory =
            (Map<String, Object>) item;

        int total = 0;

        for (Object value : directory.values()) {
            total += calculateSize(value); // Recursive case
        }

        return total;
    }

    public static void main(String[] args) {

        Map<String, Object> project = new LinkedHashMap<>();
        Map<String, Object> src = new LinkedHashMap<>();
        Map<String, Object> docs = new LinkedHashMap<>();
        Map<String, Object> guides = new LinkedHashMap<>();

        src.put("main.java", 100);
        src.put("utils.java", 50);

        guides.put("setup.pdf", 200);

        docs.put("readme.txt", 10);
        docs.put("guides", guides);

        project.put("src", src);
        project.put("docs", docs);
        project.put("config.xml", 20);

        System.out.println("Total Directory Size: "
                + calculateSize(project) + " KB");
    }
}
