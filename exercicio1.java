

void main() {
    List<Integer> nums = Arrays.asList(1,2,3,4);

    nums.stream()
            .map(n -> n + 1)
            .filter(n -> n % 2 == 0)
            .forEach(System.out::println);
}