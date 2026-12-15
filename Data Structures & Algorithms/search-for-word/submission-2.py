class Solution:
    def exist(self, board: List[List[str]], word: str) -> bool:
        
        def search(row, col, index):

            # check if we are at the last character
            if index == len(word)-1:
                return board[row][col] == word[index]


            # if the current letter in the board doesnt line up with the word
            if board[row][col] != word[index]:
                return False

            original = board[row][col]
            board[row][col] = '#'


            directions = [(1,0), (-1,0), (0,1), (0,-1)]

            for x, y in directions:
                neighborX = row + x
                neighborY = col + y

                # check if in bounds and hasnt been visited and if we can do search
                if( 0 <= neighborX < rows and 0 <= neighborY < cols and board[neighborX][neighborY] != '#' 
                and search(neighborX, neighborY, index +1)):
                    return True


            board[row][col] = original

            return False

        rows = len(board)
        cols = len(board[0])


        for row in range(rows):
            for col in range(cols):

                if search(row, col, 0):
                    return True

        return False


