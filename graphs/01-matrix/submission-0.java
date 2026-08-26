class Solution {
    public int[][] updateMatrix(int[][] mat) {

        int rows = mat.length;
        int cols = mat[0].length;

        Queue<int[]> queue = new ArrayDeque<int[]>();

        for (int r = 0 ; r < rows ; r++) {
            for (int c = 0; c < cols; c++) {
                if (mat[r][c] == 0) {
                    queue.offer(new int[]{r,c});
                } else {
                    mat[r][c] = -1; 
                }
            }
        }

        int[][] dirs = {{-1,0}, {0,1},{0,-1},{1,0}};
        while(!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                int r = cell[0];
                int c = cell[1];

                for (int[] dir : dirs) {
                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && mat[nr][nc] == -1) {

                        mat[nr][nc] = mat[r][c] + 1;
                        queue.offer(new int[] {nr,nc});
                    }
                }
            }
        }

        return mat;
        
    }
}
