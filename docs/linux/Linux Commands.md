# Linux Commands

> Practical reference for Java backend development. Examples work in Bash on Linux and generally in Git Bash on Windows. Git Bash is not a full Linux environment.

## 1. Directory navigation

### `pwd` — Print working directory

```bash
pwd
```

Displays the current directory.

### `cd` — Change directory

```bash
cd manual-java
cd ..
cd ../..
cd ~
```

- `..`: parent directory.
- `.`: current directory.
- `~`: home directory.

### `ls` — List directory contents

```bash
ls
ls -l
ls -a
ls -la
```

- `-l`: detailed listing.
- `-a`: include hidden files.

## 2. Creating directories and files

### `mkdir` — Create directories

```bash
mkdir manual-java
mkdir -p docs/linux
```

`-p` creates missing parent directories and does not report an error if the directory already exists.

### `touch` — Create an empty file or update timestamps

```bash
touch Main.java
```

If the file already exists, its timestamps are updated without deleting its contents.

## 3. Reading and writing files

### `cat` — Display file contents

```bash
cat Main.java
```

### Output redirection

```bash
echo 'Hello Java' > notes.txt
echo 'Another line' >> notes.txt
```

- `>`: creates or overwrites the destination file.
- `>>`: creates or appends to the destination file.

### Heredoc — Provide multiline input

```bash
cat > Main.java <<'END'
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Java!");
    }
}
END
```

`<<'END'` supplies multiline input until a line containing only `END`. Quoting the delimiter prevents shell expansions inside the input. The `>` redirects the output into `Main.java`, overwriting it if it exists.

## 4. Moving and renaming files

### `mv` — Move or rename a file

```bash
mv Main.java Main.java.bak
mv Main.java.bak Main.java
mv -i Main.java another-directory/
```

`-i` prompts before overwriting an existing destination.

## 5. Practical Java workflow

```bash
mkdir -p manual-java
cd manual-java
cat > Main.java <<'END'
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from Git Bash!");
    }
}
END
ls -l
javac Main.java
ls -l
java Main
javap -c Main.class
```

`javac`, `java`, `javap` and `jar` are JDK tools, not Linux-specific commands. They also work on Windows with a suitable JDK installed.

## 6. Quick reference

| Command or syntax | Purpose |
|---|---|
| `pwd` | Show current directory |
| `cd` | Change directory |
| `ls` | List directory contents |
| `mkdir -p` | Create directory hierarchy |
| `touch` | Create an empty file or update timestamps |
| `cat` | Display file contents |
| `echo` | Print text |
| `>` | Redirect output, overwriting destination |
| `>>` | Redirect output, appending to destination |
| `<<` | Supply multiline input using a heredoc |
| `mv` | Move or rename files |

---

This reference will grow as new commands are introduced during Java backend interview preparation.
