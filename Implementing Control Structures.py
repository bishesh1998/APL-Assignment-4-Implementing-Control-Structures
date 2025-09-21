import random

DAYS = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"]
SHIFTS = ["morning", "afternoon", "evening"]

# Data structure to store schedule
schedule = {day: {shift: [] for shift in SHIFTS} for day in DAYS}
work_count = {}  # This line will track how many days each employee works


def add_employee(name, preferences):
    """Register a new employee and their shift preferences."""
    work_count[name] = 0
    for day, pref in zip(DAYS, preferences):
        schedule[day][pref].append(name)


def assign_random_if_needed():
    """Ensure at least 2 employees per shift per day."""
    for day in DAYS:
        for shift in SHIFTS:
            while len(schedule[day][shift]) < 2:
                # Here we will be finding the employees with fewer than 5 work days
                available = [e for e, count in work_count.items() if count < 5 and e not in schedule[day][shift]]
                if not available:
                    break  # Break if there is no one left to assign
                chosen = random.choice(available)
                schedule[day][shift].append(chosen)
                work_count[chosen] += 1


def enforce_rules():
    """We will enforce max 1 shift per day and max 5 days per week."""
    for day in DAYS:
        assigned_today = {}
        for shift in SHIFTS:
            for emp in schedule[day][shift][:]:
                # Here, we track if employee already has a shift that day
                if emp in assigned_today:
                    schedule[day][shift].remove(emp)
                    continue
                assigned_today[emp] = True

                # Check if employee already worked 5 days
                if work_count.get(emp, 0) >= 5:
                    schedule[day][shift].remove(emp)
                else:
                    work_count[emp] += 1


def print_schedule():
    print("\nFINAL WEEKLY SCHEDULE")
    print("=" * 30)
    for day in DAYS:
        print(f"{day}:")
        for shift in SHIFTS:
            print(f"  {shift.capitalize()}: {', '.join(schedule[day][shift]) if schedule[day][shift] else 'No one'}")
        print("-" * 30)


# Example Usage
# Manually add employees & preferences
add_employee("Alice", ["morning"] * 7)
add_employee("Bob", ["afternoon"] * 7)
add_employee("Charlie", ["evening"] * 7)
add_employee("Dana", ["morning"] * 7)

# Step 1: Enforce rules
enforce_rules()

# Step 2: Fill empty spots
assign_random_if_needed()

# Step 3: Print final schedule
print_schedule()
