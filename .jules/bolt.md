## 2024-06-07 - LinkedList O(1) Append Optimization
**Learning:** The custom `ProjectLinkedList` class (used as the underlying structure for `ProjectQueue` and `ProjectStack`) lacked a tail pointer. This meant `add()` operations took O(n) time, causing severe performance bottlenecks for sequential appends (e.g., when populating a large waitlist).
**Action:** Always check custom linked list implementations for a tail pointer. If absent, adding one is a low-risk, high-reward optimization that transforms O(n) append time to O(1).
