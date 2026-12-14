class Solution:
    def numDistinctIslands(self, grid: List[List[int]]) -> int:
        def dfs(row, col, k):

            # mark as visited
            grid[row][col] = 0

            #record directions taken so far
            path.append(str(k))

            directions = [(1,0), (-1, 0), (0,1), (0,-1)]


            for x, y in directions:
                
                neighborX = row + x
                neighborY = col + y

                if(0 <= neighborX < rows and 0 <= neighborY < cols and grid[neighborX][neighborY]):
                    dfs(neighborX, neighborY, y)

            path.append(str(-k))


        unique_islands = set()
        path = []
        rows = len(grid)
        cols = len(grid[0])


        for i in range(rows):

            for j in range(cols):

                if grid[i][j]:
                    dfs(i,j,0)

                    unique_islands.add("".join(path))
                    path.clear()

        return len(unique_islands)

        


        