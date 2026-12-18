class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<Integer, Set<Character>> boxes = new HashMap<>();
        for(int i = 0; i < 9; i++) {
            rows.put(i, new HashSet<>());
            cols.put(i, new HashSet<>());
            boxes.put(i, new HashSet<>());
        }

        for(int i  = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                char val = board[i][j];
                if (val == '.') continue;

                if (rows.get(i).contains(val)) return false;
                rows.get(i).add(val);

                if (cols.get(j).contains(val)) return false;
                cols.get(j).add(val);

                int k = i/3*3 + j/3;

                if (boxes.get(k).contains(val)) return false;
                boxes.get(k).add(val);



            }
        }

        return true;
    }
}
