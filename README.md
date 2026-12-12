# Software Engineering Project Starter Code

This repo will start you off with an initial configuration that you'll modify as part of Checkpoint 1. As part of the modifications, you'll eventually delete the contents of this README and replace it with documentation for your brother.

# Computation 

This will use the system to find Prime Factors of the given number. 

## Input/Output
Input: A positive whole number
Output: A list of all the used prime numbers and how many times it was used

## Thought Process
Outer loop: this will be the loop that satrts from 2 to see if they can divide the input num.
Inner Loop: divides the input repeatedly by the factor as long as it divides evenly keeping track on how many times it was used. 

The larger the number the more it has to do 

## Examples

Example 1:
    input 6
    output 2*3

Example 2:
    input 360
    output 2*2*2*3*3*5 or 2^3*3^2*5 

Example 3:
    input 7
    output 7

## Threading
`MultiThreadedNetworkImp` runs calls to the computation component on a fixed pool of
**8 threads** (`MultiThreadedNetworkImp.MAX_THREADS`). Factoring is CPU-bound and each job
also does file I/O, so 8 keeps typical machines busy without creating many more threads
than cores. Results from `submitJobs` are always returned in the same order as the jobs.

compute server 50051, data store 50052

## Image
![compute_engine_architecture.png](../../Downloads/compute_engine_architecture.png)