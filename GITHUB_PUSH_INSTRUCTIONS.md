# Steps to Push Recipe Manager to GitHub

## Prerequisites
1. Install Git from https://git-scm.com/downloads
2. Configure Git (if first time):
   ```
   git config --global user.name "Your Name"
   git config --global user.email "your.email@example.com"
   ```

## Steps to Push

### 1. Initialize Git Repository
```bash
git init
```

### 2. Add Remote Repository
```bash
git remote add origin https://github.com/AryanChakravarty/RecipeManager.git
```

### 3. Add All Files (respects .gitignore)
```bash
git add .
```

### 4. Commit Files
```bash
git commit -m "Initial commit: Recipe Manager Spring Boot application"
```

### 5. Set Main Branch (if needed)
```bash
git branch -M main
```

### 6. Push to GitHub
```bash
git push -u origin main
```

## Files Included
- All source code (.java files)
- Configuration files (pom.xml, application.properties)
- Templates (HTML files)
- Styles (CSS files)
- Documentation (README.md, assignment.md)
- Maven wrapper (mvnw, mvnw.cmd)
- .gitignore file

## Files Excluded (by .gitignore)
- target/ directory (compiled classes)
- .class files
- IDE configuration files
- Build artifacts

## Alternative: Using GitHub Desktop
1. Download GitHub Desktop from https://desktop.github.com/
2. Sign in with your GitHub account
3. File > Add Local Repository
4. Select your project folder
5. Commit and push

