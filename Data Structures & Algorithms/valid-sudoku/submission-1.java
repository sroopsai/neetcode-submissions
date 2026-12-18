class Solution {
    public boolean isValidSudoku(char[][] board) {
        List<Set<Integer>> rows = new ArrayList<>();
        List<Set<Integer>> cols = new ArrayList<>();
        List<Set<Integer>> boxes = new ArrayList<>();

        for(int i = 0; i < 9; i++) {
            rows.add(new HashSet<>());
            cols.add(new HashSet<>());
            boxes.add(new HashSet<>());

        }

        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                Set<Integer> row = rows.get(i);

                Set<Integer> col = cols.get(j);
                Set<Integer> box = boxes.get(i/3*3 + j/3); 
                if (board[i][j] == '.') {
                    // skip
                    continue;
                }
                int num = board[i][j] - '0';
                if (row.contains(num)) return false;
                if (col.contains(num)) return false;
                if (box.contains(num)) return false;
                row.add(num);
                col.add(num);
                box.add(num);


            }
        }

        return true;
    }
}
