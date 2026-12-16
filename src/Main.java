import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // print non repeated char in string
    // ex - abbcdee,  out - a
    public static void main(String[] args) {
        String s = "asdas";

        Map<Character, Long> map =  s.chars().mapToObj(e -> (char) e).
      collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,
                Collectors.counting()));

       char res =  map.entrySet().stream().filter(e -> e.getValue() == 1).findFirst().get().getKey();

    }
}