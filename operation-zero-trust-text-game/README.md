# Operation Zero Trust: Text Adventure Game

A cybersecurity-themed text adventure written in Python. The player moves through a corporate facility, from the Security Office through the Server Room and Data Center, collecting six items (ID badge, laptop, access keycard and more) before facing the villain in the Research Lab. Entering the lab without all six items ends the game.

## How it works
- The map is a dictionary of rooms, each linking to its neighbors and holding an optional item
- A game loop reads `go <direction>` and `get <item>` commands, validates them and updates the player's state
- Win and loss conditions are checked when the player enters the villain's room

## Run it
```bash
python3 operation_zero_trust.py
```

## Skills demonstrated
Python dictionaries and lists, control flow, input parsing and validation, and functions with docstrings.

---
Completed for a Python scripting course at Southern New Hampshire University.
