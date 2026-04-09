import java.util.*;
import java.util.stream.*;

void main() {

    List<Integer> nums = Arrays.asList(5, 10, 15, 20);

    List<Integer> resultado = nums.stream()
            .filter(n -> n > 10)
            .map(n -> n / 5)
            .collect(Collectors.toList());

    System.out.println(resultado);
}