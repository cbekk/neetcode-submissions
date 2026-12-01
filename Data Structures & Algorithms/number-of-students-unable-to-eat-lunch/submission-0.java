class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q = new LinkedList<>();
        int num = students.length;

        for (int i = 0; i < students.length; i++) {
            q.add(students[i]);
        }

        for (int j = 0; j < sandwiches.length; j++) {
            int count = 0;

            while (count < q.size() && q.peek() != sandwiches[j]) {
                q.add(q.remove());
                count++;
            }

            if (q.peek() == sandwiches[j]) {
                q.remove();
                num--;
            } else {
                break;
            }
        }
        return num;
    }
}