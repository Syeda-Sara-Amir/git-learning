

# **Git \& GitHub – Complete Notes** 






## **Basic Command Line (Shell) Commands**




### **What is a Command Line?**

A command line (also called terminal, shell, or command prompt) is a text-based interface for interacting with your computer. Instead of clicking icons, you type commands to perform tasks.



**Why is it used?**



- Power \& Control: Direct access to system functions (more than GUIs offer)

- Automation: Script repetitive tasks with single commands

- Development: Most development tools work through command line

- Remote Access: Control servers/computers without graphical interface

- Precision: Exact control over file operations



Following are some mostly used cmd(command prompt) commands.



### **File \& Directory Navigation:**



- **ls** – Show contents of the current folder

- **ls -a** – Show all files, including hidden ones (files starting with .)

- **cd <directory>** – Change directory (go into a folder)

- **cd ..** – Move up one directory

- **cd or cd ~** – Go to home directory

- **pwd** – Print current working directory (shows full path)



### **File \& Directory Operations:**



- **mkdir <foldername>** – Create a new folder/directory

- **touch <filename>** – Create a new empty file

- **rm <filename>** – Remove a file (use carefully)

- **rm -rf <foldername>** – Remove folder and everything inside it 

- **cp <source> <destination>** – Copy a file

- **mv <source> <destination>** – Move or rename a file

- **cat <filename>** – Display file contents

- **nano <filename> or vim <filename>** – Edit file in terminal

- **clear or Ctrl+L** – Clear terminal screen



## **Git Basics**



Git is a version control system that helps us keep track of changes made in code, it also helps multiple people work on a single project without conflicts and enables open source work. Some terminologies you should know:

##### Repositories:

&nbsp;	A repository (repo) is a folder/directory that Git tracks. It contains:

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	**1)** Your project files

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	**2)** A hidden .git folder with version history

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	**3)** Configuration files



##### there are two types of repos:

&nbsp;	**Local Repository (on your computer):**

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;		- Created with git init or git clone

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;		- Stores complete history in .git folder

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;		- You commit changes locally first



&nbsp;	**Remote Repository (on GitHub/GitLab):**

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;		- Cloud backup of your code

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;		- Shared with collaborators

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;		- You push local changes to it





Your Computer:   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;       GitHub:
```text
┌─────────────┐         ┌─────────────┐
│  Local Repo │         │  Remote Repo│
│             │         │   (origin)  │
│  git add    │         │             │
│  git commit │         │             │
│             │  push   │             │
│  Changes ───────────► │             │
│             │         │             │
│             │  pull   │             │
│  Changes ◄─────────── │             │
└─────────────┘         └─────────────┘

```



### **Initialization \& Status:**



You initialize Git in your folder to tell Git: "Start tracking changes in THIS specific folder." Without initialization, Git doesn't know which files to track or where to save the version history.



- **git init** – Initialize an empty Git repository in current directory

- **git status** – Show which files are modified, staged, or untracked



there are 4 stages of files:

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	- Unstage - (git is tracking these files, but they arent ready to be commited)

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	- Stage - (git is tracking these files, they are ready to be commited)

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	- Commit - (git took a picture, now that picture is permanently stored in history of changes)

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	- Push - (when you send a commit from local repo to a remote repo)



### **Staging Changes:**



- **git add .** – Stage all changes in current directory

- **git add <filename>** – Stage a specific file

- **git add \*.js** – Stage all JavaScript files

- **git restore --staged <filename>** – Unstage a file (remove from staging area without committing)

To get out of the stage phase you can either commit the chnages(if you are satisfied with the changes) or you can restore the file so that it is unstaged(when you arent satisfied with it and have to work on it more or dont want to commit at all)

**Why do we need to git add before committing?**

Think of staging as preparing items for a photo. You select which changes go into the "snapshot" (commit). This lets you commit related changes together, not everything at once. Tools like Lazygit and Neovim with Git plugins visualize this staging area, making it easier to manage.\

**What is i stage a file and then make some changes in it?**

The file moves into two states at once:
```text
# After modifying a staged file
git status
```

Shows something like:

```text
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        modified:   myfile.txt  # ← This version is staged

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
        modified:   myfile.txt  # ← This newer version is unstaged
```

**What's happening:**

Original staged version - Still in staging area (index)

New modifications - In your working directory, but not staged



### **Committing Changes:**



- **git commit -m "message"** – Commit staged changes with a message

- **git commit -am "message"** – Stage tracked files AND commit in one command (-a flag)

- **git commit --amend** – Modify the most recent commit (change message or add missed files)



**What is a commit?**

A commit is a snapshot of your project at a specific time. Each commit has a unique hash ID.



### **Viewing History:**



- **git log** – Show all commits (press q to exit)

- **git log** --oneline – Show condensed commit history

- **git log --graph** – Show commit history with branch visualization

- **git show <commit-hash>** – Show details of a specific commit


### **Branching Strategy:**



**Why Use Branches?**

the default branch that is made is main/master. Never commit directly to main/master branch. The main branch should always contain stable, working code. When you work on a feature, create a new branch:
You can go to https://learngitbranching.js.org to learn more about how git branches work. The HEAD always points towards the latest commit and the branch you commited it to. 

![branch Diagram]("images\branches.png")

as you can see i have made multiple branches, i want you to think of branches like this picture. you can also downlode a vs code extention GitLens that gives you live preview of how your branches and commit look like

##### **Types of Branches**


- Main branch – For users/stable releases

- Feature branches – For development, bug fixes, experiments

- Pull requests – How features get merged into main after review



### **Branch Commands:**



- **git branch** – List all branches

- **git branch <branch-name>** – Create new branch

- **git checkout <branch-name>** – Switch to branch

- **git checkout -b <branch-name>** – Create AND switch to new branch

- **git branch -d <branch-name>** – Delete branch (if merged)

- **git branch -D <branch-name>** – Force delete branch (even if not merged)



### **Undoing Changes:**



- **git reset <commit-hash>** – Move HEAD to specified commit, keeping changes in the unstaged area (when you run this and see git status, the committes that were after the commit hashcode you put will show up as unstaged)

- **git reset --hard <commit-hash>** – Move HEAD and discard all changes (dangerous)

- **git revert <commit-hash>** – Create a new commit that undoes a previous commit (safer for shared history)


### **Stashing:**

Stashing is used when you have a lot of staged or unstaged changes that you don’t want to commit or work on right now. Git saves those changes temporarily and gives you a clean working directory so you can work on something else.

- **git stash** – Temporarily save uncommitted changes

- **git stash pop** – Restore most recent stash and remove it from stash list

- **git stash list** – Show all stashes

- **git stash apply** – Apply stash without removing it from list

- **git stash clear** – Delete all stashes



## GitHub \& Remote Repositories




### **Connecting Local to Remote:**



**1.** Create repository on GitHub.com

**2.** Copy its URL (ie https://github.com/Syeda-Sara-Amir/git-learning)

**3.** git remote add <url-name> <url> – Connect local repo to GitHub (convention: if you are connecting your own repo then name it origin - git remote add origin https://github.com/Syeda-Sara-Amir/git-learning)

**4.** git remote -v – Show all connected remote repositories

when you do git remote -v you will notice that you can (fetch) and (push)


### **Pushing to GitHub:**

**Recap:** to push is to send your commit history and new changes made from local repo to remote repo(the one you connected too)


- **git push origin <branch-name>** – Push commits to GitHub

- **git push -u origin main** – Push and set upstream (so future pushes can just be git push)

**Important: Commits are local until you push. Pushing makes them visible on GitHub.com.**




## Forking \& Contributing to Projects




### **How to Contribute to Open Source:**

Some termanologies you should know: 
**Forking** is making your own copy of someone else’s repository on GitHub so you can work on it without affecting the original.
**Cloning** is downloading a repository to your computer so you can edit and run the code locally.

I will be uploading a simple program that you can contribute too, feel free to practice. 

**1. Fork – Click "Fork" on GitHub to copy project to your account**

**2. Clone – git clone <your-fork-url> (downloads to your computer)**

**3. Add remotes:**
```text
git remote add origin <your-fork-url>

git remote add upstream <original-project-url>
```

**But why are we connecting to both our own repo and the original repo?**

You connect to both URLs because they serve different purposes.

**Your fork URL (origin):**

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ where you push your changes (you have permission)

**Original project URL (upstream)**

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ where you pull updates from (you don’t have permission to push)

**Why do we need to pull updates?**

Big projects are updated frequently. If you start coding on an old copy, your changes might conflict with new updates. Pulling updates from the original repository keeps your code up-to-date and compatible.

**4. Create feature branch – git checkout -b feature-name**

**5. Make changes and commit – Work on your branch**

**6. Push to your fork – git push origin feature-name (NOT to upstream)(you can not push to upstream, it will not let you)**

**7. Create Pull Request – On GitHub, click "Compare \& pull request"**

**what are pull requests?**

A pull request is a way to propose your changes from your fork or branch to the original project. It lets the project maintainers review, discuss, and merge your changes safely. Pull request = “I want you to merge my changes into your project.”


### **Understanding Remotes:**



**origin** – Your fork (where you push)

**upstream** – Original project (where you pull updates from)



If we run **git remote -v**. we get the output:

```text
origin    https://github.com/YOU/project.git (fetch)
origin    https://github.com/YOU/project.git (push)
upstream  https://github.com/ORG/project.git (fetch)
upstream  https://github.com/ORG/project.git (push)
```

**Permission note: You can fetch from both, but can only push to origin (your fork). Pushing to upstream will fail unless you're a maintainer.**



## Pull Requests (PRs)




### **Creating a Pull Request:**



After pushing to your fork:



1)  Go to your fork on GitHub

2) Click "Compare \& pull request"

3) You'll see:

```text
Base repository: Company repo (original)

Base: main (branch in original)

Head repository: Your fork

Compare: Your feature branch
```

4) Add description, click "Create pull request"



(Visual: Base repo ← Your repo, with branch selector)



**Branch-per-Feature Rule:**

One branch = One pull request.

If you work on 10 features in one branch and make 10 commits, reviewers can't discuss them separately. GitHub won't let you open multiple PRs from the same branch. Always create a new branch for each feature.



## **Syncing Your Fork:**



### Manual Method (Terminal)


```text
# Switch to main branch
git checkout main

# Get latest from original project
git fetch upstream

# Update local main to match upstream
git reset --hard upstream/main

# Push updates to your fork
git push origin main --force
```


**why push origin main --force?**
git push --force is used to overwrite the remote branch with your local branch, usually after rewriting commit history (like rebasing or squashing).

**Why reset --hard?**

git fetch downloads updates but doesn't change your branch. reset --hard makes your local branch exactly match the remote, discarding any local commits that aren't in upstream.



**Reset Options:**

- hard – Discard all local changes (working directory matches commit exactly)

- soft – Keep changes staged (ready to commit)

- mixed (default) – Keep changes in working directory but unstaged



### Easier Methods: 



#### **Using git pull:**

```text
git checkout main
git pull upstream main
git push origin main
```



#### **GitHub Web Interface:**

On your fork, click "Fetch upstream" → "Fetch and merge" (does everything automatically)



**Important: Always sync your fork before creating a new branch!**



## Rewriting History \& Squashing Commits: 




### **Removing a Commit:**


```text
git log  # Copy hash of commit BEFORE the one to remove

git reset <hash-you-copied>

git status  # Changes from removed commit appear unstaged

git add .

git stash  # Or commit if you want to keep changes

git push origin <branch> --force  # Force push required
```



### **Squashing Commits (Combine Multiple):**


#### **Method 1: Reset \& Re-commit:**

```text
git reset <hash-before-commits-to-squash>

git add .

git commit -m "Combined feature commit"
```

Afer resetting all the changes made will be in the unstage area, you can then commit them all once



#### **Method 2: Interactive Rebase (More Control)**


```text
git rebase -i <hash-of-parent-commit>
```


Editor opens showing:


```text
pick abc123 First commit

pick def456 Second commit  

pick ghi789 Third commit
```

Change the ones you wanna merge to squash/s and the one you wanna merge INTO to pick


```text
pick abc123 First commit

squash def456 Second commit

squash ghi789 Third commit
```

so second and third will be merged into first and become one commit

Save → Git combines them → Edit final commit message → Save.

**why do we need squashing/ merging of commits**
Squashing or merging commits is used to combine multiple small or messy commits into a cleaner set. This makes your commit history easier to read and understand, and helps keep your project tidy before sending a pull request.



### **Interactive rebase commands:**



**pick** – Keep commit as-is

**squash** – Merge into previous commit

**edit** – Pause to amend commit

**drop** – Remove commit entirely



## Merge Conflicts




**What Are Merge Conflicts?**

When Git cannot automatically merge changes (e.g., same file edited differently in two branches). 



Git shows:

```text
<<<<<<< HEAD
Your version of code
=======
Their version of code
>>>>>>> branch-name
```


#### **Resolving Conflicts:**



1. Identify conflicts: git status shows conflicted files
2. Open files and look for <<<<<<<, =======, >>>>>>> markers
3. Edit to keep desired changes (remove markers)
4. Stage resolved files: git add <filename>
5. Complete merge: git commit (Git opens editor with merge message)



#### **Preventing Conflicts:**



- Sync frequently with upstream

- Make small, focused commits

- Communicate with team about what you're editing

- Use feature branches



## Workflow Summary




### **Standard Contribution Flow:**



1. Fork project on GitHub
2. Clone your fork: git clone <your-fork-url>
3. Add upstream: git remote add upstream <original-url>
4. Sync: git checkout main \&\& git pull upstream main
5. Create branch: git checkout -b feature-branch
6. Make changes, commit: git add . \&\& git commit -m "msg"
7. Push: git push origin feature-branch
8. Create PR on GitHub
9. After PR merged, sync your fork again



## Pro Tips


git diff – See unstaged changes

git diff --staged – See staged changes

.gitignore file – List files Git should ignore (node\_modules/, .env, etc.)

git config --global alias.<shortcut> <command> – Create shortcuts (e.g., git config --global alias.st status)



**Remember: Always work on branches, never directly on main. Keep your fork synced, and create one PR per feature branch.**





