> 🇬🇧 [English version](README.md)

# Ironblood: Captive's Raid - Heroes — SDK CodinGame (Optimisation Solo)

Puzzle solo d'optimisation RPG tactique développé avec le **CodinGame Game Engine SDK (`v4.7.7`, Java 17 & PixiJS v6)**. Commandez une escouade asymétrique de **Héros** (`BARBARIAN`, `SCOUT`, `MYSTIC`, `HUNTRESS`) sur un graphe de **Zones** : localisez la **Captive**, éliminez le **Boss du Sanctuaire** et atteignez la Sortie avant l'expiration des `8–9` rounds face à l'IA Overlord et sa Rivière Runique.

> Seuls les 4 cas de test publics de l'IDE (`config/test1.json`..`config/test4.json`) et un bot de démarrage sans spoiler (`StarterBot.java`) sont publiés ici ; les solutions de référence et les validateurs cachés restent privés.

---

## Commandes Rapides

* **Viewer Web Local (`http://localhost:8888/test.html`)** :
  ```bash
  mvn test-compile exec:java -Dexec.mainClass="Main" -Dexec.classpathScope="test"
  ```
* **Simulation Batch (Tests Publics `test1`..`test4`)** :
  ```bash
  mvn test-compile exec:java -Dexec.mainClass="Main" -Dexec.classpathScope="test" -Dexec.args="--simulate"
  ```
* **Lancer Votre Bot Python** :
  ```bash
  mvn test-compile exec:java -Dexec.mainClass="Main" -Dexec.classpathScope="test" -Dexec.args="--simulate --python /chemin/vers/bot.py"
  ```

---

## Crédits & Liens

* **Inspiration des mécaniques** : Zones planaires, réserve unique Endurance/Blessures, postures `ACTIVE`/`REST`, limites d'effort, Gêne et Rivière Runique inspirées du jeu de plateau *Conan* (**Monolith Board Games**, conçu par **Frédéric Henry**).
* **Assets graphiques** : 100 % CC0 1.0 Universal par **Kenney.nl** ([`KENNEY_CC0_LICENSE.txt`](KENNEY_CC0_LICENSE.txt)).
* **Contribution CodinGame (Brouillon)** : https://www.codingame.com/contribute/view/158844f920de66be1dc6f47b5aae512c58ccbb
* **Jouer dans l'IDE CodinGame** : https://www.codingame.com/ide/demo/1606583ac3c5fb148e53d66cf306033068e1182
* **Puzzle Miroir (Côté Overlord)** : https://github.com/CGphilRG/codingame-ironblood-raid-overlord
* **Hub Vitrine GitHub Pages** : https://cgphilrg.github.io/codingame-sdk-puzzles/
