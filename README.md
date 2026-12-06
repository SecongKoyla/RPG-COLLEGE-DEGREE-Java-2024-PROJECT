<h1 align="center">🎮 Academic Quest</h1>

<p align="center">
  <b>A Java-Based Terminal RPG</b> · Object-Oriented Programming 1
  <br>
  <i>Defeat procrastination. Overcome pressure. Survive the semester.</i>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Genre-Terminal%20RPG-blueviolet?style=for-the-badge" alt="Terminal RPG">
  <img src="https://img.shields.io/badge/Course-OOP%201-blue?style=for-the-badge" alt="OOP 1">
  <img src="https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge" alt="Status">
</p>

<p align="center">
  <img src="screenshots/01-title-screen.png" alt="Academic Quest Title Screen" width="700">
</p>

---

## 📖 About

**Academic Quest** is a terminal-based role-playing game built in Java for our **Object-Oriented Programming 1** course. Inspired by the struggles of university life, it turns procrastination, peer pressure, deadlines, and exams into enemies you must defeat.

Explore a university-themed map, pick your academic class, fight turn-based battles, unlock powerful abilities, and level up on your way to the final showdown with the **Overlord of Obligation**.

## 📑 Table of Contents

- [Features](#-features)
- [Screenshots](#-screenshots)
- [Character Classes](#-character-classes)
- [Enemies & Bosses](#-enemies--boss-progression)
- [Controls](#-controls)
- [Technologies & Concepts](#-technologies--concepts)
- [Installation](#-installation)
- [Project Structure](#-project-structure)
- [Project Members](#-project-members)

## ✨ Features

| | Feature | Description |
|---|---|---|
| 🗺️ | **Interactive University Map** | Explore locations with `W`, `A`, `S`, `D` movement. |
| ⚔️ | **Turn-Based Combat** | Fight enemies with class-specific attacks and abilities. |
| 🎓 | **Three Character Classes** | Play as BS Information Technology, BS Nursing, or BS Criminology. |
| 📈 | **Leveling & Upgrades** | Gain levels, boost your stats, and choose upgrades after each victory. |
| 🛒 | **Shop System** | Buy special abilities and powerful attacks. |
| 🔒 | **Progressive Unlocking** | Clear stages to unlock new areas and advance the story. |
| 🎲 | **Randomized Battle Events** | Random damage values, enemy attacks, and dynamic combat messages. |

## 📸 Screenshots

<table>
  <tr>
    <td align="center" width="50%">
      <img src="screenshots/01-title-screen.png" alt="Title Screen"><br>
      <sub><b>Title Screen</b></sub>
    </td>
    <td align="center" width="50%">
      <img src="screenshots/02-class-selection.png" alt="Class Selection"><br>
      <sub><b>Choose Your Class</b></sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="screenshots/03-university-map.png" alt="University Map"><br>
      <sub><b>University Map</b></sub>
    </td>
    <td align="center" width="50%">
      <img src="screenshots/04-map-exploration.png" alt="Map Exploration"><br>
      <sub><b>Exploring Locations</b></sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="screenshots/05-battle-start.png" alt="Battle Start"><br>
      <sub><b>Battle Begins</b></sub>
    </td>
    <td align="center" width="50%">
      <img src="screenshots/06-combat-menu.png" alt="Combat Menu"><br>
      <sub><b>Turn-Based Combat Menu</b></sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="screenshots/07-special-ability.png" alt="Special Ability"><br>
      <sub><b>Special Abilities</b></sub>
    </td>
    <td align="center" width="50%">
      <img src="screenshots/08-shop.png" alt="Shop System"><br>
      <sub><b>Shop System</b></sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="screenshots/09-level-up.png" alt="Level Up"><br>
      <sub><b>Level Up & Upgrades</b></sub>
    </td>
    <td align="center" width="50%">
      <img src="screenshots/10-prelim-boss.png" alt="Prelim Boss"><br>
      <sub><b>Prelim Boss: Gatekeeper of Uncertainty</b></sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="screenshots/11-final-boss.png" alt="Final Boss"><br>
      <sub><b>Final Boss: Overlord of Obligation</b></sub>
    </td>
    <td align="center" width="50%">
      <img src="screenshots/12-victory.png" alt="Victory Screen"><br>
      <sub><b>Victory Screen</b></sub>
    </td>
  </tr>
</table>

## 🧑‍🎓 Character Classes

Each class has its own combat style, abilities, and resource requirements.

| Class | Combat Style | Specialty |
|---|---|---|
| 💻 **BS Information Technology** | Technical & Offensive | Programming-inspired attacks and mana-based abilities |
| 🩺 **BS Nursing** | Healing & Balanced | Health restoration and medical-themed attacks |
| 🔍 **BS Criminology** | Aggressive & High-Damage | Investigation-inspired attacks and powerful abilities |

> 💡 Special abilities can be purchased in the in-game shop, giving you more options in combat.

## 👹 Enemies & Boss Progression

Face **nine enemies** drawn from the pressures of student life. Each has unique attacks, humorous dialogue, and battle descriptions based on familiar academic struggles.

| # | Enemy | Type |
|:-:|---|---|
| 1 | Procrastination Goblin | Minion |
| 2 | Peer Pressure Witch | Minion |
| 3 | **Gatekeeper of Uncertainty** | 🔥 **PRELIM BOSS** |
| 4 | The Deadline Thing | Minion |
| 5 | Sleepless Banshee | Minion |
| 6 | **Harbinger of Haste** | 🔥 **PREFINAL BOSS** |
| 7 | Exam Spectre | Minion |
| 8 | Burnout Cerberus | Minion |
| 9 | **Overlord of Obligation** | 👑 **FINAL BOSS** |

## 🎮 Controls

| Key | Action |
|:-:|---|
| `W` | Move Up |
| `A` | Move Left |
| `S` | Move Down |
| `D` | Move Right |

Navigate the university map, enter available locations, and progress by defeating enemies and unlocking new areas.

## 🛠️ Technologies & Concepts

- **Language:** Java
- **Course:** Object-Oriented Programming 1 (OOP 1)
- **Interface:** Interactive terminal-based gameplay
- **OOP Concepts Applied:**
  - Classes and Objects
  - Encapsulation
  - Inheritance
  - Polymorphism
  - Methods
  - Conditional Statements and Loops
  - Randomization

## 🚀 Installation

### Prerequisites

- [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) installed on your machine

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/SecongKoyla/RPG-COLLEGE-DEGREE-Java-2024-PROJECT.git
   ```

2. **Navigate to the source folder**
   ```bash
   cd RPG-COLLEGE-DEGREE-Java-2024-PROJECT/RPG-COLLEGE-DEGREE
   ```

3. **Compile the game**
   ```bash
   javac Main.java
   ```

4. **Run the game**
   ```bash
   java Main
   ```

> **Windows users:** use backslashes when navigating:
> ```bat
> cd RPG-COLLEGE-DEGREE-Java-2024-PROJECT\RPG-COLLEGE-DEGREE
> ```

> **Troubleshooting:** If `javac Main.java` reports missing classes, compile everything explicitly:
> ```bash
> javac Main.java models/*.java scenes/*.java util/*.java
> ```

## 📂 Project Structure

```
RPG-COLLEGE-DEGREE-Java-2024-PROJECT/
├── README.md
├── screenshots/            # Images used in this README
└── RPG-COLLEGE-DEGREE/
    ├── Main.java           # Game entry point
    ├── models/             # Characters, enemies, and game data
    ├── scenes/             # Game screens and stages
    └── util/               # Helper classes
```

## 👥 Project Members

Developed as a collaborative academic project for Object-Oriented Programming 1.

| Member |
|---|
| Marc Benn Secong |
| Isaac Raphael Cortes |
| Gave Hontiveros |
| Sharaine Allyson Salutan |

---

<p align="center">
  <b>🎮 Academic Quest</b>
  <br>
  <i>Every semester has its monsters. Are you ready to defeat yours?</i>
</p>
