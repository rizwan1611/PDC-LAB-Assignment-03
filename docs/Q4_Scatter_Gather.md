# Question 4: Collective Communication via Scatter and Gather

## 1. Theoretical Mechanics of Scatter & Gather
- Scatter: One-to-all partitioning distributing sequential chunks from root.
- Gather: All-to-one aggregation consolidating worker buffers back into root.

## 2. Nine Mandatory Parameters
- Documented sendbuf, sendoffset, sendcount, sendtype, recvbuf, recvoffset, recvcount, recvtype, and root.
