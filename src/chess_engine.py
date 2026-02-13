import pygame
import sys
import copy

pygame.init()

WIDTH = 640
HEIGHT = 640
ROWS = 8
COLS = 8
SQUARE = WIDTH // COLS

WHITE = (240, 240, 240)
GRAY = (100, 100, 100)
GREEN = (50, 200, 50)
BLUE = (50, 50, 200)

screen = pygame.display.set_mode((WIDTH, HEIGHT))
pygame.display.set_caption("Python Chess Engine")

FONT = pygame.font.SysFont("Arial", 44)


def draw_board():
    for row in range(ROWS):
        for col in range(COLS):
            color = WHITE if (row + col) % 2 == 0 else GRAY
            pygame.draw.rect(screen, color, (col * SQUARE, row * SQUARE, SQUARE, SQUARE))


def draw_pieces(board):
    for r in range(8):
        for c in range(8):
            piece = board[r][c]
            if piece != "--":
                text = FONT.render(piece[1], True, BLUE if piece[0] == "w" else GREEN)
                screen.blit(text, (c * SQUARE + 20, r * SQUARE + 10))


def create_board():
    return [
        ["bR","bN","bB","bQ","bK","bB","bN","bR"],
        ["bP"]*8,
        ["--"]*8,
        ["--"]*8,
        ["--"]*8,
        ["--"]*8,
        ["wP"]*8,
        ["wR","wN","wB","wQ","wK","wB","wN","wR"]
    ]


def in_bounds(r, c):
    return 0 <= r < 8 and 0 <= c < 8


def get_moves(board, r, c):
    piece = board[r][c]
    moves = []
    if piece == "--":
        return moves

    color = piece[0]
    enemy = "b" if color == "w" else "w"
    p = piece[1]

    directions = []

    if p == "P":
        dir = -1 if color == "w" else 1
        if in_bounds(r+dir, c) and board[r+dir][c] == "--":
            moves.append((r+dir, c))
        for dc in [-1, 1]:
            if in_bounds(r+dir, c+dc) and board[r+dir][c+dc].startswith(enemy):
                moves.append((r+dir, c+dc))

    if p == "R":
        directions = [(1,0),(-1,0),(0,1),(0,-1)]

    if p == "B":
        directions = [(1,1),(1,-1),(-1,1),(-1,-1)]

    if p == "Q":
        directions = [(1,0),(-1,0),(0,1),(0,-1),(1,1),(1,-1),(-1,1),(-1,-1)]

    if p == "N":
        knight_moves = [(2,1),(2,-1),(-2,1),(-2,-1),(1,2),(1,-2),(-1,2),(-1,-2)]
        for dr, dc in knight_moves:
            nr, nc = r+dr, c+dc
            if in_bounds(nr,nc) and not board[nr][nc].startswith(color):
                moves.append((nr,nc))

    if p == "K":
        king_moves = [(1,0),(-1,0),(0,1),(0,-1),(1,1),(1,-1),(-1,1),(-1,-1)]
        for dr, dc in king_moves:
            nr, nc = r+dr, c+dc
            if in_bounds(nr,nc) and not board[nr][nc].startswith(color):
                moves.append((nr,nc))

    for dr, dc in directions:
        for i in range(1,8):
            nr, nc = r+dr*i, c+dc*i
            if not in_bounds(nr,nc):
                break
            if board[nr][nc] == "--":
                moves.append((nr,nc))
            elif board[nr][nc].startswith(enemy):
                moves.append((nr,nc))
                break
            else:
                break

    return moves


piece_values = {"P":1,"N":3,"B":3,"R":5,"Q":9,"K":0}


def evaluate(board):
    score = 0
    for row in board:
        for piece in row:
            if piece != "--":
                value = piece_values[piece[1]]
                score += value if piece[0] == "w" else -value
    return score


def minimax(board, depth, maximizing):
    if depth == 0:
        return evaluate(board), None

    best_move = None
    if maximizing:
        max_eval = -9999
        for r in range(8):
            for c in range(8):
                if board[r][c].startswith("w"):
                    for move in get_moves(board,r,c):
                        new_board = copy.deepcopy(board)
                        new_board[move[0]][move[1]] = new_board[r][c]
                        new_board[r][c] = "--"
                        eval_score, _ = minimax(new_board, depth-1, False)
                        if eval_score > max_eval:
                            max_eval = eval_score
                            best_move = (r,c,move)
        return max_eval, best_move
    else:
        min_eval = 9999
        for r in range(8):
            for c in range(8):
                if board[r][c].startswith("b"):
                    for move in get_moves(board,r,c):
                        new_board = copy.deepcopy(board)
                        new_board[move[0]][move[1]] = new_board[r][c]
                        new_board[r][c] = "--"
                        eval_score, _ = minimax(new_board, depth-1, True)
                        if eval_score < min_eval:
                            min_eval = eval_score
                            best_move = (r,c,move)
        return min_eval, best_move


def main():
    board = create_board()
    selected = None
    turn = "w"
    running = True

    while running:
        draw_board()
        draw_pieces(board)
        pygame.display.flip()

        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                running = False

            if event.type == pygame.MOUSEBUTTONDOWN and turn == "w":
                col = event.pos[0] // SQUARE
                row = event.pos[1] // SQUARE

                if selected:
                    moves = get_moves(board, selected[0], selected[1])
                    if (row, col) in moves:
                        board[row][col] = board[selected[0]][selected[1]]
                        board[selected[0]][selected[1]] = "--"
                        turn = "b"
                    selected = None
                else:
                    if board[row][col].startswith("w"):
                        selected = (row, col)

        if turn == "b":
            _, move = minimax(board, 2, False)
            if move:
                r,c,(nr,nc) = move
                board[nr][nc] = board[r][c]
                board[r][c] = "--"
            turn = "w"

    pygame.quit()
    sys.exit()


if __name__ == "__main__":
    main()

