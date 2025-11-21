import java.util.ArrayList;
import java.util.List;

public class JSONParser {

    public static class BaseValuePair {
        public int base;
        public int value;

        public BaseValuePair(int base, int value) {
            this.base = base;
            this.value = value;
        }
    }

    // Extremely simple manual parser for pure Java (no libraries)
    public static List<BaseValuePair> parseYValues(String json) {
        List<BaseValuePair> list = new ArrayList<>();

        json = json.replace("\n", "").replace("\r", "").replace(" ", "");

        String target = "\"Y_values\":[";

        int start = json.indexOf(target);
        if (start == -1) return list;

        start += target.length();
        int end = json.indexOf("]", start);
        String arrayContent = json.substring(start, end);

        String[] objects = arrayContent.split("\\},\\{");

        for (String obj : objects) {
            obj = obj.replace("{", "").replace("}", "");

            String[] fields = obj.split(",");

            int base = 0, value = 0;

            for (String field : fields) {
                if (field.startsWith("\"base\":")) {
                    base = Integer.parseInt(field.replace("\"base\":", ""));
                } else if (field.startsWith("\"value\":")) {
                    value = Integer.parseInt(field.replace("\"value\":", ""));
                }
            }

            list.add(new BaseValuePair(base, value));
        }

        return list;
    }
}
