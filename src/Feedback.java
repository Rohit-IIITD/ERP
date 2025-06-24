import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Feedback<T> {
    private final Map<Student, T> fbMap = new HashMap<>();

    public void addFeedback(Student student, T feedback) {
        fbMap.put(student, feedback);
    }

    public T get(Student student) {
        return fbMap.get(student);
    }

    public List<T> getFbList() {
        return new ArrayList<>(fbMap.values());
    }
}