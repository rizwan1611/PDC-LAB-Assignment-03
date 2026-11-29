# Question 4: Collective Communication via Scatter and Gather

## 1. Theoretical Mechanics of Scatter & Gather
- Scatter: One-to-all partitioning distributing sequential chunks from root.
- Gather: All-to-one aggregation consolidating worker buffers back into root.

## 2. Nine Mandatory Parameters
- Documented sendbuf, sendoffset, sendcount, sendtype, recvbuf, recvoffset, recvcount, recvtype, and root.

## 3. Four-Process Doubling Workflow
- Root scatters 16 integers into chunks of 4, workers double elements in place, and root gathers the 16 doubled results.

## 4. MPJ Express v0.44 Multicore Buffer Note
- Allocated non-null \sendData\ and \gatheredResult\ arrays across all ranks so \PureIntracomm.MST_Scatter\ unpacks buffers cleanly without \NullPointerException\.

## 5. Verified Execution Output
- Confirmed all 4 ranks double their local slices and root gathers \[2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32]\.
