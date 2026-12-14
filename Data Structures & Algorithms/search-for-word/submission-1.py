class Solution:
    def exist(self, board: List[List[str]], word: str) -> bool:

        def dfs(row, col, index):
            if index == len(word) -1:
                return board[row][col] == word[index]

            # mismatch
            if board[row][col] != word[index]:
                return False

            # store the original
            original = board[row][col]

            # mark current spot as visited
            board[row][col] ='#'

            #define directions
            directions = [(1,0), (-1,0), (0,1), (0,-1)]

            for directionX, directionY in directions:

                neighborX = row + directionX
                neighborY = col + directionY

                # if in bounds and unvisited and dfs works, return true
                if 0 <= neighborX < rows and 0 <= neighborY < cols and board[neighborX][neighborY] != '#' and dfs(neighborX, neighborY, index+1):
                    return True

            board[row][col] = original
            return False


        rows= len(board)
        cols = len(board[0])
        # dfs - explore all neighbors

        for row in range(rows):

            for col in range(cols):

               if dfs(row, col, 0):
                return True

        return False