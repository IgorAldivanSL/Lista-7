import java.util.*;
import java.util.stream.*;


void main() {
    List<String> nomes = Arrays.asList("ana", "joao");

    List<Integer> tamanhos = nomes.stream()
            .map(nome -> nome.length())
            .collect(Collectors.toList());

    System.out.println(tamanhos);

}
