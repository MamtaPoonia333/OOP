# OOPS Project Collection

This repository contains multiple small Java examples demonstrating OOP concepts (classes, inheritance, abstract classes, nested classes, linked lists, queues, etc.).

Files included (examples):
- `Person.java` (module2.Person)
- `WashingMachine.java` (abstract class + nested FrontLoadWashingMachine)
- `queue.java` (simple linked-list queue)
- `ListNode.java`, `LLsorting.java`, `vehicle.java`, etc.

How to run
1. Compile a file (from project root):
   ```powershell
   javac module2\Person.java
   java module2.Person
   ```
2. Or compile and run other files similarly, e.g.: 
   ```powershell
   javac WashingMachine.java
   java WashingMachine
   ```

Creating a GitHub repository and pushing
- Option A (recommended if you have GitHub CLI `gh`):
  1. `gh repo create <repo-name> --public --source=. --remote=origin --push`

- Option B (manual via website):
  1. Create a new repo on github.com (new repository -> give it a name).
  2. Follow the instructions to add a remote and push:
     ```powershell
     git remote add origin https://github.com/<username>/<repo>.git
     git branch -M main
     git push -u origin main
     ```

Notes
- Add your GitHub username and repository name when pushing.
- Configure git if you haven't yet:
  ```powershell
  git config --global user.name "Your Name"
  git config --global user.email "you@example.com"
  ```
