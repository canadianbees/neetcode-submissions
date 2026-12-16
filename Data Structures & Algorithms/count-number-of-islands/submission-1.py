class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        rows = len(grid)
        cols = len(grid[0])

        num_islands = 0

        visited = set()

        for row in range(rows):

            for col in range(cols):

                cell = grid[row][col]
                coords = (row, col)

                if cell == "1" and coords not in visited:
                    self.search(grid, coords, visited)

                    num_islands += 1

        return num_islands

    def isSafe(self,x, y,grid, visited):
        rows = len(grid)
        cols = len(grid[0])
        return 0 <= x < rows and 0 <= y < cols and grid[x][y] == "1" and (x,y) not in visited

    def search(self,grid, coords, visited):
        #  check bounds
        curr_x, curr_y = coords
        if self.isSafe(curr_x, curr_y, grid, visited):
            visited.add(coords)

        # define directions
        directions = [(1,0), (-1,0), (0,-1), (0,1)]

        # get neighbors
        for x_coord, y_coord in directions:
            neighborX = curr_x + x_coord
            neighborY = curr_y + y_coord

            if self.isSafe(neighborX, neighborY, grid,visited):
                self.search(grid,(neighborX,neighborY), visited)



        # check if neighbors valid
        #  call dfs
        

    
                


        




        