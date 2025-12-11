## Wordle App from Scratch

### License
Copyright <2025> <Group 5>

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the “Software”), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED “AS IS”, WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.

The reason for the MIT License is due to the nature of the Wordle project. The project is structured based on the game by the New York Times, and is a publicly used and coded project from MSOE. From these reasons, we chose the MIT License to best describe the limitations of this project. 

### About the Project  
This repository contains Group 5's Wordle implementation for Software Tools and Processes with Dr. Jonathon Flynn.  
We expanded the classic Wordle gameplay with additional features and challenge modes.

### Features
#### Core Gameplay  
- Accepts valid 5-letter word guesses  
- Colors update based on the reference word  
- Win/loss pop-ups with automatic reset  
- Supports keyboard and on-screen entry  
- Dictionary validation for valid guesses  
#### Bonus Modes  
- **Hard Mode:** Must use revealed hints in subsequent guesses  
- **Evil Mode:** The reference word shifts dynamically to maximize difficulty  

**NOTE**
The AI Solver when logging in as an ADMIN does not work when launching from the JAR file, but it works when it is launched from IntelliJ.

### Installation
#### Requirements  
- Java Development Kit (JDK) 23  
- JavaFX 23.0.2  

#### Setup Steps  
1. Download and install JDK 23  
2. Install JavaFX 23.0.2  
3. In IntelliJ:  
   - Go to **Project Structure → Libraries** and add the JavaFX `lib` folder  
   - Ensure the Project SDK and Module SDK are set to JDK 23  
4. Run the project using IntelliJ or your configured run configuration

### How to Play

1. Launch the app — a random reference word is generated.  
2. Use your keyboard or click letters on screen to enter a guess.  
3. Press Enter on the UI once; then your physical Enter key will work.  
4. Colors update to reflect correctness.  
5. Keep guessing until you solve the word or run out of attempts.  
6. A win/lose window appears; closing it resets the game.  
7. Try **Hard Mode** and **Evil Mode** for more challenging gameplay.

### Team
**Group 5 Members**  
- Madison Mina — minam@msoe.edu  
- Miles Trompeter — trompeterm@msoe.edu  
- Josiah Reinholz — reinholzj@msoe.edu  
- Juan Otapa-Melgar — otapa-melgarj@msoe.edu  
- Eli Vang — vanget@msoe.edu  

**Project Guide**  
- Dr. Jonathon Flynn
