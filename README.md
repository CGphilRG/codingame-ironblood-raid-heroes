> 🇫🇷 [Version française](README_fr.md)

# Ironblood: Captive's Raid - Heroes — CodinGame Optimization SDK

A solo optimization tactical RPG puzzle built with the **CodinGame Game Engine SDK (`v4.7.7`, Java 17 & PixiJS v6)**. Command an asymmetric squad of **Heroes** (`BARBARIAN`, `SCOUT`, `MYSTIC`, `HUNTRESS`) across interconnected **Zones**: locate the hidden **Captive**, slay the **Sanctum Boss**, and extract alive before `8–9` rounds expire against the Runic River Overlord AI.

> Only the 4 public IDE test cases (`config/test1.json`..`config/test4.json`) and a non-spoiler `StarterBot.java` are published in this repository. Reference solutions and hidden validators (`test5`..`test14`) remain private.

---

## Quick Commands

* **Local Web Viewer (`http://localhost:8888/test.html`)**:
  ```bash
  mvn test-compile exec:java -Dexec.mainClass="Main" -Dexec.classpathScope="test"
  ```
* **Batch Simulation (Public Tests `test1`..`test4`)**:
  ```bash
  mvn test-compile exec:java -Dexec.mainClass="Main" -Dexec.classpathScope="test" -Dexec.args="--simulate"
  ```
* **Run with Your Python Bot**:
  ```bash
  mvn test-compile exec:java -Dexec.mainClass="Main" -Dexec.classpathScope="test" -Dexec.args="--simulate --python /path/to/bot.py"
  ```

---

## Credits & Links

* **Mechanics Inspiration**: Asymmetric Zones, single stamina/wound Gem Pool, `ACTIVE`/`REST` stances, Exertion Limits, Hindrance, and Runic River conveyor inspired by the board game *Conan* (**Monolith Board Games**, designed by **Frédéric Henry**).
* **Graphic Assets**: 100% CC0 1.0 Universal from **Kenney.nl** ([`KENNEY_CC0_LICENSE.txt`](KENNEY_CC0_LICENSE.txt)).
* **CodinGame Contribution (Draft)**: https://www.codingame.com/contribute/view/158844f920de66be1dc6f47b5aae512c58ccbb
* **Play in CodinGame IDE**: https://www.codingame.com/ide/demo/1606583ac3c5fb148e53d66cf306033068e1182
* **Mirror Puzzle (Overlord Side)**: https://github.com/CGphilRG/codingame-ironblood-raid-overlord
* **CodinGame SDK Puzzles Showcase Hub**: https://cgphilrg.github.io/codingame-sdk-puzzles/
