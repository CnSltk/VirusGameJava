# AntiPlague: Virus Spread Game

A desktop strategy game made with **Java Swing**. A virus starts in one country and spreads around the world. Earn points as it spreads and spend them on upgrades to make it stronger.

## Gameplay
- The virus starts in **Canada** and spreads to neighboring countries over time.
- The game covers 10 countries: Canada, USA, Brazil, UK, France, Germany, China, India, Japan and Australia.
- Moving shapes on the world map show the virus traveling between countries.
- You earn **points** as more people get infected.
- Spend points on **upgrades**:
  | Upgrade | Cost | Effect |
  |---|---|---|
  | Increase Spread Rate | 100 | +5% spread |
  | Increase Infection Rate | 150 | +5% infection |
  | Increase Lethality | 200 | +5% lethality |
- The game ends when every country is fully infected.

## Features
- Main menu, game screen and high scores screen
- Live timer and points counter
- Pause button
- Shortcut: **Ctrl + Shift + Q** returns to the main menu

## Project structure (MVC)
| Folder | What it holds |
|---|---|
| `model/` | Game logic: countries, virus, upgrades, game state |
| `view/` | Swing screens: main menu, game, high scores |
| `Controller/` | Connects the model and the views and runs the game timer |
| `Animation/` | The moving "transport" shapes between countries |

## Run it
Open the project in IntelliJ IDEA and run `Main.java`, or from the terminal:
```bash
cd src
javac -d out Main.java Animation/*.java Controller/*.java model/*.java view/*.java
cp worldmap.gif out/
java -cp out Main
```
