---
description: 'Adding or removing files to a new feature'
---
When there are new files that should be included in a new commit, add that file using the `git add` command. 
For example, if you have a new file, or a file that has been updated, called `src/main/java/calculator/entities/file.java`,
you would run:

## Adding a file to the staging area
```bash
git add `src/main/java/calculator/entities/file.java`
```

When all files have been added to the staging area, you can commit the changes with a descriptive message. Read the [Git Commit Instructions](./git-commit-instructions.md) for guidance on writing good commit messages.

## Commit the changes
```bash
git commit -m "feature: add feature to allow something to happen"
```

When you're ready to push the changes to the remote repository, you can use the `git push` command. Make sure you are pushing to the correct branch, which should be a feature branch that you have created for this work.

## Push the changes to the remote repository
```bash
git push origin feature/your-feature-branch
```
