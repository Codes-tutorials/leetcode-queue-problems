# GitHub Setup Guide - Queue Problems

## Quick Start: Push to GitHub

### Prerequisites
- Git installed on your machine
- GitHub account
- Repository created on GitHub named `leetcode-queue-problems`

### Step 1: Initialize Git (if not already done)
```bash
cd leetcode-queue-problems
git init
git config user.email "your-email@example.com"
git config user.name "Your Name"
```

### Step 2: Add All Files
```bash
git add .
```

### Step 3: Create Initial Commit
```bash
git commit -m "Initial commit: Queue Problems - 20 solutions with 60+ tests"
```

### Step 4: Add Remote Repository
Replace `YOUR_USERNAME` with your GitHub username:
```bash
git remote add origin https://github.com/YOUR_USERNAME/leetcode-queue-problems.git
```

### Step 5: Push to GitHub
```bash
git branch -M main
git push -u origin main
```

---

## Repository Information

- **Project**: LeetCode Queue Problems
- **Solutions**: 20 complete Java implementations
- **Test Cases**: 60+ (100% pass rate)
- **Categories**: 4 (Basic Operations, Deque Operations, Priority Queue, Advanced Patterns)
- **Difficulty**: Easy (5), Medium (11), Hard (4)

---

## What's Included

- ✅ 20 complete Java solutions
- ✅ 60+ test cases
- ✅ Comprehensive documentation
- ✅ .gitignore for Java projects
- ✅ README with quick start guide

---

## After First Push

### For Future Updates
```bash
git add .
git commit -m "Your commit message"
git push origin main
```

### Clone This Repository
```bash
git clone https://github.com/YOUR_USERNAME/leetcode-queue-problems.git
cd leetcode-queue-problems
javac solutions/java/*.java
java -cp solutions/java ImplementQueueUsingStacks
```

---

## Repository Structure
```
leetcode-queue-problems/
├── .gitignore
├── README.md
├── GITHUB_SETUP.md (this file)
├── solutions/
│   └── java/
│       ├── ImplementQueueUsingStacks.java
│       ├── SlidingWindowMaximum.java
│       ├── [18 more solutions...]
│       └── README.md
└── [documentation files]
```

---

## Need Help?

For Git documentation: https://git-scm.com/doc
For GitHub help: https://docs.github.com/en
