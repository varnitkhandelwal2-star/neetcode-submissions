class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> visited = new HashSet<>();
        for (String d : deadends) visited.add(d);

        if (visited.contains("0000")) return -1;
        if (target.equals("0000")) return 0;

        Queue<String> queue = new LinkedList<>();
        queue.add("0000");
        visited.add("0000");
        int count = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            count++;

            for (int s = 0; s < size; s++) {
                String curr = queue.poll();

                for (int k = 0; k < 4; k++) {
                    char[] arr = curr.toCharArray();
                    int digit = arr[k] - '0';

                    arr[k] = (char) ((digit + 1) % 10 + '0');
                    String next1 = new String(arr);
                    if (next1.equals(target)) return count;
                    if (!visited.contains(next1)) {
                        visited.add(next1);
                        queue.add(next1);
                    }

                    arr[k] = (char) ((digit + 9) % 10 + '0');
                    String next2 = new String(arr);
                    if (next2.equals(target)) return count;
                    if (!visited.contains(next2)) {
                        visited.add(next2);
                        queue.add(next2);
                    }
                }
            }
        }
        return -1;
    }
}