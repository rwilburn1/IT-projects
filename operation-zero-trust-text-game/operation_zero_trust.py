# Robert Wilburn
# TextBasedGame


def show_instructions():
    """Display game objective and valid command formats."""
    print("Operation Zero Trust")
    print("Collect all 6 items before entering the Research Lab.")
    print("Commands:")
    print("  go North | go South | go East | go West")
    print("  get <item name>")
    print("-" * 40)


def show_status(current_room, inventory, rooms):
    """Display player location, inventory, and room item (if present)."""
    print(f"\nYou are in {current_room}")
    print(f"Inventory: {inventory}")

    # Show the collectible item in the room only if it has not been collected.
    current_item = rooms[current_room].get("item")
    if current_item:
        print(f"You see: {current_item}")

    print("-" * 40)


def main():
    """Run the main game loop until the player wins or loses."""
    # Dictionary maps each room to connected rooms and its item (if any).
    rooms = {
        "Security Office": {
            "East": "Server Room",
            "South": "Break Room",
            "item": "ID badge"
        },
        "Server Room": {
            "West": "Security Office",
            "South": "Training Center",
            "item": "Laptop"
        },
        "Break Room": {
            "North": "Security Office",
            "East": "Training Center",
            "item": "Safety gear"
        },
        "Training Center": {
            "North": "Server Room",
            "West": "Break Room",
            "East": "Data Center",
            "South": "Hallway",
            "item": "Training certification"
        },
        "Data Center": {
            "West": "Training Center",
            "South": "Research Wing",
            "item": "Access keycard"
        },
        "Research Wing": {
            "North": "Data Center",
            "West": "Hallway",
            "item": "Research notes"
        },
        "Hallway": {
            "North": "Training Center",
            "East": "Research Wing",
            "South": "Research Lab"
        },
        # Villain room intentionally has no item.
        "Research Lab": {}
    }

    start_room = "Security Office"
    villain_room = "Research Lab"
    required_item_count = 6

    current_room = start_room
    inventory = []

    show_instructions()

    while True:
        show_status(current_room, inventory, rooms)

        # End condition: entering the villain room triggers win/loss check.
        if current_room == villain_room:
            if len(inventory) == required_item_count:
                print("You defeated the villain!")
                print("YOU WIN!")
            else:
                print("You were not prepared.")
                print("GAME OVER.")
            print("Thanks for playing.")
            break

        user_command = input("Enter your move: ").strip()

        # Handle movement commands in the format: go <direction>
        if user_command.lower().startswith("go "):
            direction = user_command[3:].strip().title()

            if direction in rooms[current_room]:
                current_room = rooms[current_room][direction]
            else:
                print("You cannot go that way.")

        # Handle item collection commands in the format: get <item name>
        elif user_command.lower().startswith("get "):
            requested_item = user_command[4:].strip()
            room_item = rooms[current_room].get("item")

            if room_item is None:
                print("There is no item to collect here.")
            elif requested_item.lower() == room_item.lower():
                inventory.append(room_item)
                rooms[current_room]["item"] = None
                print(f"{room_item} added to inventory.")
            else:
                print("That item is not in this room.")

        else:
            print("Invalid command. Use 'go <direction>' or 'get <item name>'.")


if __name__ == "__main__":
    main()
