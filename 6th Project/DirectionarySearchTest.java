import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isEndOfWord;
}

class Trie {
    private final TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }

        TrieNode current = root;
        for (char ch : word.toLowerCase().toCharArray()) {
            current.children.putIfAbsent(ch, new TrieNode());
            current = current.children.get(ch);
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }

        TrieNode current = root;
        for (char ch : word.toLowerCase().toCharArray()) {
            if (!current.children.containsKey(ch)) {
                return false;
            }
            current = current.children.get(ch);
        }
        return current.isEndOfWord;
    }

    public boolean startsWith(String prefix) {
        if (prefix == null || prefix.isEmpty()) {
            return false;
        }

        TrieNode current = root;
        for (char ch : prefix.toLowerCase().toCharArray()) {
            if (!current.children.containsKey(ch)) {
                return false;
            }
            current = current.children.get(ch);
        }
        return true;
    }

    public List<String> getSuggestions(String prefix) {
        List<String> suggestions = new ArrayList<>();
        if (prefix == null) {
            return suggestions;
        }

        TrieNode current = root;
        String normalizedPrefix = prefix.toLowerCase();
        for (char ch : normalizedPrefix.toCharArray()) {
            if (!current.children.containsKey(ch)) {
                return suggestions;
            }
            current = current.children.get(ch);
        }

        collectWords(current, new StringBuilder(normalizedPrefix), suggestions);
        return suggestions;
    }

    private void collectWords(TrieNode node, StringBuilder prefix, List<String> result) {
        if (node.isEndOfWord) {
            result.add(prefix.toString());
        }

        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
            prefix.append(entry.getKey());
            collectWords(entry.getValue(), prefix, result);
            prefix.deleteCharAt(prefix.length() - 1);
        }
    }
}

public class DirectionarySearchTest {
    public static void main(String[] args) {
        Trie dictionary = new Trie();
        dictionary.insert("apple");
        dictionary.insert("application");
        dictionary.insert("apply");
        dictionary.insert("ball");
        dictionary.insert("bat");
        dictionary.insert("bun");
        dictionary.insert("cat");
        dictionary.insert("card");
        dictionary.insert("care");
        dictionary.insert("dog");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n======= DICTIONARY ======");
            System.out.println("1. Add Word");
            System.out.println("2. Search Word");
            System.out.println("3. Check Prefix");
            System.out.println("4. Auto Complete");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            String line = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Word: ");
                    String word = sc.nextLine().trim();
                    dictionary.insert(word);
                    System.out.println("Word added.");
                    break;
                case 2:
                    System.out.print("Enter Word: ");
                    String searchWord = sc.nextLine().trim();
                    if (dictionary.search(searchWord)) {
                        System.out.println("Word found.");
                    } else {
                        System.out.println("Word not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter Prefix: ");
                    String prefix = sc.nextLine().trim();
                    if (dictionary.startsWith(prefix)) {
                        System.out.println("Prefix exists.");
                    } else {
                        System.out.println("Prefix not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter Prefix: ");
                    String autoPrefix = sc.nextLine().trim();
                    List<String> suggestions = dictionary.getSuggestions(autoPrefix);
                    if (suggestions.isEmpty()) {
                        System.out.println("No suggestions.");
                    } else {
                        System.out.println("Suggestions:");
                        for (String s : suggestions) {
                            System.out.println("- " + s);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Dictionary closed.");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select 1-5.");
                    break;
            }
        }
    }
}
