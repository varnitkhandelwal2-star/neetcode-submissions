class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < order.length(); i++) {
            map.put(order.charAt(i), i);
        }

        for (int i = 0; i < words.length - 1; i++) {
            int min = Math.min(words[i].length(), words[i + 1].length());
            boolean found = false;

            for (int j = 0; j < min; j++) {
                if (words[i].charAt(j) != words[i + 1].charAt(j)) {
                    if (map.get(words[i].charAt(j)) < map.get(words[i + 1].charAt(j))) {
                        found = true;
                        break;
                    } else {
                        return false;
                    }
                }
            }

            if (!found && words[i].length() > words[i + 1].length()) {
                return false;
            }
        }
        return true;
    }
}