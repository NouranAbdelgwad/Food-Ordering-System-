# Online Food Ordering System (Java, console)
Team project - Java Programming II. In-memory data (no database). Roles: Admin, Customer.

## Run
```
javac -d out $(find src -name "*.java")      # Windows PowerShell: javac -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp out app.Main
```
Or open the folder in IntelliJ / VS Code and run `app.Main`.

## Architecture (one direction only)
`ui -> services -> repositories -> models`
- **ui**: Scanner + println only, no business rules.
- **services**: logic + validation, **never** Scanner/println. Throw `AppException` on errors.
- **repositories**: store objects in ArrayList/HashMap.
- **models**: plain data classes, private fields.
- Everything is created once in `app/AppContext.java`.

## Who owns what
Open the file you own: the comment at the top says OWNER, PURPOSE and TODO. Details: the team guide PDF.

## Git workflow (beginner version)
1. `git clone <repo-url>`  then  `git checkout -b feature/your-feature`
2. Edit ONLY your files. Compile: `javac -d out $(find src -name "*.java")`
3. `git add .` -> `git commit -m "Add restaurant CRUD service"` -> `git push -u origin feature/your-feature`
4. Open a Pull Request on GitHub. Member 1 reviews and merges. Never push straight to `main`.
5. Before starting new work: `git checkout main` -> `git pull`.

## Demo logins
admin / admin123 and customer / customer123 (demo only - set up in Main by Member 1)
