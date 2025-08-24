// https://www.scaler.com/academy/mentee-dashboard/class/408333/assignment/problems/4697

public class shortest_distance_maze {

     // ==========================================
    // APPROACH 1: BRUTE FORCE - DFS with Backtracking
    // ==========================================
    /**
     * Time Complexity: O(4^(N*M)) - Exponential due to exploring all possible paths
     * Space Complexity: O(N*M) - Recursion stack depth
     * 
     * This approach tries all possible paths from start to destination
     * using DFS with backtracking, keeping track of minimum distance.
     */
    public int solveBruteForce(int[][] A, int[] B, int[] C) {
        int n = A.length;
        int m = A[0].length;
        
        // Check if start or destination is a wall
        if (A[B[0]][B[1]] == 1 || A[C[0]][C[1]] == 1) {
            return -1;
        }
        
        // Directions: up, down, left, right
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        // Use a 2D array to track visited positions and their minimum distances
        int[][] visited = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(visited[i], Integer.MAX_VALUE);
        }
        
        // Start DFS from the starting position
        dfsBruteForce(A, B[0], B[1], C[0], C[1], 0, visited, directions);
        
        return visited[C[0]][C[1]] == Integer.MAX_VALUE ? -1 : visited[C[0]][C[1]];
    }
    
    private void dfsBruteForce(int[][] A, int row, int col, int targetRow, int targetCol, 
                              int currentDistance, int[][] visited, int[][] directions) {
        int n = A.length;
        int m = A[0].length;
        
        // If we've found a better path to current position, update it
        if (currentDistance < visited[row][col]) {
            visited[row][col] = currentDistance;
        } else {
            // If we've already found a better path, backtrack
            return;
        }
        
        // Try all four directions
        for (int[] dir : directions) {
            int newRow = row;
            int newCol = col;
            int distanceTraveled = 0;
            
            // Roll in the current direction until hitting a wall
            while (true) {
                int nextRow = newRow + dir[0];
                int nextCol = newCol + dir[1];
                
                // Check if next position is valid and not a wall
                if (nextRow >= 0 && nextRow < n && nextCol >= 0 && nextCol < m && A[nextRow][nextCol] == 0) {
                    newRow = nextRow;
                    newCol = nextCol;
                    distanceTraveled++;
                } else {
                    break; // Hit a wall or boundary
                }
            }
            
            // If we moved to a new position, continue DFS
            if (distanceTraveled > 0) {
                dfsBruteForce(A, newRow, newCol, targetRow, targetCol, 
                             currentDistance + distanceTraveled, visited, directions);
            }
        }
    }

// ==========================================
    // APPROACH 2: IMPROVED - BFS with Distance Tracking
    // ==========================================
    /**
     * Time Complexity: O(N*M) - Each cell is visited at most once
     * Space Complexity: O(N*M) - Queue and visited array
     * 
     * This approach uses BFS to find the shortest path, ensuring
     * we visit each position only once with the minimum distance.
     */
    public int solveImproved(int[][] A, int[] B, int[] C) {
        int n = A.length;
        int m = A[0].length;
        
        // Check if start or destination is a wall
        if (A[B[0]][B[1]] == 1 || A[C[0]][C[1]] == 1) {
            return -1;
        }
        
        // Directions: up, down, left, right
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        // Queue to store positions and their distances
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{B[0], B[1], 0}); // {row, col, distance}
        
        // Visited array to track minimum distance to each position
        int[][] visited = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(visited[i], Integer.MAX_VALUE);
        }
        visited[B[0]][B[1]] = 0;
        
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];
            int distance = current[2];
            
            // If we've already found a better path to this position, skip
            if (distance > visited[row][col]) {
                continue;
            }
            
            // Try all four directions
            for (int[] dir : directions) {
                int newRow = row;
                int newCol = col;
                int distanceTraveled = 0;
                
                // Roll in the current direction until hitting a wall
                while (true) {
                    int nextRow = newRow + dir[0];
                    int nextCol = newCol + dir[1];
                    
                    // Check if next position is valid and not a wall
                    if (nextRow >= 0 && nextRow < n && nextCol >= 0 && nextCol < m && A[nextRow][nextCol] == 0) {
                        newRow = nextRow;
                        newCol = nextCol;
                        distanceTraveled++;
                    } else {
                        break; // Hit a wall or boundary
                    }
                }
                
                // If we moved and found a better path, update and add to queue
                if (distanceTraveled > 0 && distance + distanceTraveled < visited[newRow][newCol]) {
                    visited[newRow][newCol] = distance + distanceTraveled;
                    queue.offer(new int[]{newRow, newCol, distance + distanceTraveled});
                }
            }
        }
        
        return visited[C[0]][C[1]] == Integer.MAX_VALUE ? -1 : visited[C[0]][C[1]];
    }

    // ==========================================
    // APPROACH 3: OPTIMAL - BFS with Priority Queue (Dijkstra's)
    // ==========================================
    /**
     * Time Complexity: O(N*M * log(N*M)) - Priority queue operations
     * Space Complexity: O(N*M) - Priority queue and visited array
     * 
     * This approach uses Dijkstra's algorithm with a priority queue
     * to always process the position with minimum distance first.
     */
    public int solveOptimal(int[][] A, int[] B, int[] C) {
        int n = A.length;
        int m = A[0].length;
        
        // Check if start or destination is a wall
        if (A[B[0]][B[1]] == 1 || A[C[0]][C[1]] == 1) {
            return -1;
        }
        
        // Directions: up, down, left, right
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        // Priority queue to always process minimum distance first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        pq.offer(new int[]{B[0], B[1], 0}); // {row, col, distance}
        
        // Visited array to track minimum distance to each position
        int[][] visited = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(visited[i], Integer.MAX_VALUE);
        }
        visited[B[0]][B[1]] = 0;
        
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int row = current[0];
            int col = current[1];
            int distance = current[2];
            
            // If we've reached the destination, return the distance
            if (row == C[0] && col == C[1]) {
                return distance;
            }
            
            // If we've already found a better path to this position, skip
            if (distance > visited[row][col]) {
                continue;
            }
            
            // Try all four directions
            for (int[] dir : directions) {
                int newRow = row;
                int newCol = col;
                int distanceTraveled = 0;
                
                // Roll in the current direction until hitting a wall
                while (true) {
                    int nextRow = newRow + dir[0];
                    int nextCol = newCol + dir[1];
                    
                    // Check if next position is valid and not a wall
                    if (nextRow >= 0 && nextRow < n && nextCol >= 0 && nextCol < m && A[nextRow][nextCol] == 0) {
                        newRow = nextRow;
                        newCol = nextCol;
                        distanceTraveled++;
                    } else {
                        break; // Hit a wall or boundary
                    }
                }
                
                // If we moved and found a better path, update and add to priority queue
                if (distanceTraveled > 0 && distance + distanceTraveled < visited[newRow][newCol]) {
                    visited[newRow][newCol] = distance + distanceTraveled;
                    pq.offer(new int[]{newRow, newCol, distance + distanceTraveled});
                }
            }
        }
        
        return -1; // Destination not reachable
    }

}
