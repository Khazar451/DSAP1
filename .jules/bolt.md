## 2024-06-09 - Ensure Compiled Artifacts Are Not Tracked
**Learning:** When compiling Java applications manually for testing and benchmarking, running `javac` will generate `.class` files in the repository. Careless staging (like `git add .`) will include these binary artifacts in the commit, causing code review failures and polluting the git history.
**Action:** Use extreme caution when staging files after testing. Prefer `git add [specific files]` over generic add commands, or ensure a proper `.gitignore` file is created to filter out build artifacts automatically.
