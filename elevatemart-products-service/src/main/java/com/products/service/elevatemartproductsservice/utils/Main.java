package com.products.service.elevatemartproductsservice.utils;

public class Main {
    /*
    public static void main(String[] args) {
//        1. Grouping elements by a property and counting occurrences:
        List<String> fruits = Arrays.asList("apple", "banana", "orange", "apple", "banana", "apple");
        Map<String, Long> fruitsCount=fruits.stream().collect(Collectors.groupingBy(fruit ->fruit,Collectors.counting()));
        System.out.println(fruitsCount);

//        2. Partitioning elements into two groups based on a predicate:
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean,List<Integer>> evenOddList=numbers.stream().collect(Collectors.partitioningBy(num ->num %2==0));
        System.out.println(evenOddList);

//        3. Concatenating elements into a single string:
        List<String> words = Arrays.asList("Java", "is", "awesome");
        String concatenated =words.stream().collect(Collectors.joining(" "));
        System.out.println("Concatenated String: " + concatenated);

//       sorting map
        Map<String,Integer> mapToSort = new HashMap<>();
        mapToSort.put("Apple",100);
        mapToSort.put("Grapes",120);
        mapToSort.put("Cherry",143);
        mapToSort.put("Banana",60);
        mapToSort.put("Mango",50);

        System.out.println(" ");
//        1.Approch to sort Map is using TreeMap
        System.out.println("1. Approch to sort Map is using TreeMap");
        Map<String,Integer> mapSortedByTree= new TreeMap<>(mapToSort);
        for(Map.Entry<String,Integer> entry:mapSortedByTree.entrySet()){
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }

//        2. Approch to sort Map is using List.sort(Map.Entry.comparingByKey()) && List.sort(Map.Entry.comparingByValue())
        System.out.println(" ");
        System.out.println("2. Approch to sort Map is using List.sort(Map.Entry.comparingByKey()) && List.sort(Map.Entry.comparingByValue())");
        List<Map.Entry<String,Integer>> mapList= new ArrayList<>(mapToSort.entrySet());
        mapList.sort(Collections.reverseOrder(Map.Entry.comparingByKey()));
        System.out.println("Sorted in Reverse order By key: ");
        for(Map.Entry<String,Integer> entry:mapList){
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }
        System.out.println(" ");
        mapList.sort(Map.Entry.comparingByValue());
        System.out.println("Sorted By value: ");
        for(Map.Entry<String,Integer> entry:mapList){
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }
//        3. Approch to sort Map by using Lambda expression.
        System.out.println(" ");
        System.out.println("3. Approch to sort Map by using Lambda expression.");
        List<Map.Entry<String,Integer>> mapListSorted=mapList.stream().sorted(Collections.reverseOrder(Map.Entry.comparingByValue())).collect(Collectors.toList());

        System.out.println("Sorted by reverse order by value:");
        for(Map.Entry<String,Integer> entry:mapListSorted){
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }


        Locale locale = Locale.FRANCE;
        NumberFormat format = NumberFormat.getCompactNumberInstance(locale, NumberFormat.Style.SHORT);
        System.out.println(format.format(1000));

        String text = "This is a multi-line\nstring";
        String indentedText = text.indent(2);
        System.out.println(indentedText);

        String text2 = "123";
        Integer transformedText = text2.transform(Integer::parseInt);
        System.out.println(transformedText);


        String originalString = "Hello, world!";
        System.out.println("Original String: " + originalString);

        // Apply encryption using transform() method
        String encryptedString = originalString.transform(encryptFunction);
        System.out.println("Encrypted String: " + encryptedString);

        List<Long> fibonachi=Stream.iterate(new long[]{0, 1}, fib -> new long[]{fib[1], fib[0] + fib[1]})
                .limit(20) // Limit the number of Fibonacci numbers generated
                .map(fib -> fib[0]).collect(Collectors.toList());// Extract the Fibonacci number
//        fibonachi.forEach(System.out::println);

        List<Integer> fibonachi2= Stream.iterate(new int[]{0,1},fib->new int[]{fib[1],fib[0]+fib[1]}).limit(5).map(fib->fib[0]).collect(Collectors.toList());
        fibonachi2.forEach(System.out::println);

        List<String> sentences = Arrays.asList(
                "Java is a programming language",
                "Stream API simplifies data processing",
                "FlatMap is a useful intermediate operation"
        );

        // Split each sentence into words and flatten the resulting streams into a single stream
        List<String> wordsSentence = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split("\\s+")))
                .collect(Collectors.toList());
        wordsSentence.forEach(System.out::println);
        List<Integer> num1= new ArrayList<>(Arrays.asList(1,2,3));
        List<Integer> num2= new ArrayList<>(Arrays.asList(4,5,6));
        List<Integer> num3= new ArrayList<>(Arrays.asList(7,8,9));
        List<List<Integer>> numbrs=new ArrayList<>();
        numbrs.add(num1);
        numbrs.add(num2);
        numbrs.add(num3);
        List<Integer> numberList= numbrs.stream().flatMap(List::stream).collect(Collectors.toList());
        numberList.forEach(System.out::println);
    }

    private static Function<String, String> encryptFunction = (input) -> {
        try {
            String key = "SecretKey1234567"; // This should be securely stored in a real application
            SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec);
            byte[] encryptedBytes = cipher.doFinal(input.getBytes());
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    };
     */
}
