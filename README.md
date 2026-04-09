# 🎮 Tic Tac Toe (Java Console)

> A console-based clean, interactive **Tic Tac Toe** game built in Java as a **college project**, with both **AI mode** and **Player vs Player** support. Designed with readable structure, modular logic, and a conversational console experience.

---

## ✨ Features

- Play against AI
- Player vs Player mode
- Random coin toss (who starts first)
- Basic AI (win → block → random move)
- Move feedback (nice move / risky move)
- Play again loop
- Position guide (1–9 grid)
- Colored console output (X and O highlighted)
- Clean object-oriented structure
- Separate `App` and `Logic` classes

---

## 🗂 Project Structure

```
game/
 ├── App.java      // menu, game loop
 └── Logic.java    // Game logic, AI, board handling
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

Use numbers **1–9** to place your mark:

```
 1 | 2 | 3
---+---+---
 4 | 5 | 6
---+---+---
 7 | 8 | 9
```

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
- Console-based UI
- Uses `Scanner` for input
- Uses `Thread.sleep()` for game feel
- ANSI colors used for better console experience

---

## 📚 Project Info

- Project: Tic Tac Toe (Console)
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
