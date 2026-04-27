# 🎮 Tic Tac Toe (Java Console + AWT GUI)

> A clean and interactive Tic Tac Toe game built in Java as a college project, supporting both Console interaction and AWT-based GUI board. The game includes AI mode and Player vs Player mode, with a responsive button-based interface and conversational console experience.

---

## ✨ Features

- Play against AI
- Player vs Player mode
- Random coin toss (who starts first)
- Basic AI (win → block → random move)
- Move feedback (nice move / risky move)
- Play again loop
- Button-based GUI board (AWT)
- Turn indicator (AI / Player X / Player O)
- Colored UI (Red X, Blue O)
- Hover button animation
- Clean object-oriented structure
- Separate App, Logic and BoardUI classes

---

## 🗂 Project Structure

```
game/
 ├── App.java          // menu, game loop
 └── Logic.java       // Game logic, AI, board handling
 └── BoardUI.java    // AWT GUI board
```

---

## ▶️ How to Run

Compile:

```
javac game/*.java
```

Run:

```
java game.App
```

---

## 🎯 Controls

Click on the board buttons to place your mark.

The game window shows:

- AI turn — thinking...
- Player X turn
- Player O turn

---

## 🤖 AI Strategy

The AI follows a simple decision order:

1. Win if possible
2. Block opponent win
3. Pick random empty cell

This keeps gameplay fun while still beatable.

---

## 🧠 Code Design

- Single `Logic` object manages board state
- Board resets every game
- Turn-based loop structure

### Core Methods

- `startGame()` — entry point for each game
- `playWithAI()` — AI vs Player logic
- `playWithFriend()` — Player vs Player logic

### Helper methods:

- `initializeBoard()`
- `displayBoard()`
- `displayRules()`
- `checkWin()`
- `boardFull()`
- `canWin()`
- `isBadMove()`
- `evaluateMove()`

---

## 📌 Notes

- Designed specifically for **3×3 board**
- Console + AWT GUI based UI
- Uses AWT Frame and Button components
- Click-based input instead of numeric input
- Dynamic turn status display
- Uses `Thread.sleep()` for game feel
- ANSI colors used for better console experience

---

## 📚 Project Info

- Project: Tic Tac Toe (Java Console + AWT GUI)
- Language: Java
- Type: College Project
- Mode: AI + Player vs Player

## 🚧 Future Improvements

- Smarter AI (Minimax)
- Score tracking
- Difficulty levels

---

## 👤 Author

> **Abhisek Dash** :
> College Project — Tic Tac Toe (Java Console)

Built as a structured Java practice project focusing on:

- Clean architecture
- Game logic design
- Input handling
- AI decision making

---

Enjoy the game and have fun playing against the AI
