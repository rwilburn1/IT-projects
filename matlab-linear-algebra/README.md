# Applied Linear Algebra in MATLAB

Two MATLAB projects that apply linear algebra to computing problems: modeling traffic through a router network, and compressing an image with the singular value decomposition (SVD).

## [Project 1: Network flow](project-1-network-flow)
Models data flow through a five-router network as a system of linear equations, where flow into each router equals flow out (Ax = b).
- Built the coefficient matrix and solved the system by row reduction (`rref`), finding no free variables and a unique flow on every link
- Solved the system again with LU factorization, computing x = U⁻¹y

## [Project 2: SVD image compression](project-2-svd-image-compression)
- Built rank-k approximations of a matrix with `svd()` and measured the error (RMSE), showing that error drops as more singular values are kept
- Checked rank, invertibility and spanning properties of the SVD factors
- Loaded an image, found the rank k that meets a target compression ratio, then displayed the compressed image and measured its RMSE against the original

## Files
- `.mlx`: MATLAB Live Scripts (code, output and explanations)
- `.pdf`: exported reports, readable directly on GitHub
- `image_data.mat`: the image data used in Project 2

## Skills demonstrated
MATLAB, matrix modeling, Gaussian elimination, LU factorization, SVD, low-rank approximation and error analysis.

---
Completed for MAT 350: Applied Linear Algebra at Southern New Hampshire University.
