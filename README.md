# release-spike-lib

A toy Scala library, cross-built for Scala 2.13 and 3, used to demonstrate releasing from a separate release repository ([retronym/release-repo-spike](https://github.com/retronym/release-repo-spike)). This repository holds no publishing credentials.

To release: merge to `main` through a reviewed pull request, wait for CI, push an annotated tag `vX.Y.Z` on the merge commit, then dispatch the release workflow in the release repository.

Releases are cut from annotated tags on main.
