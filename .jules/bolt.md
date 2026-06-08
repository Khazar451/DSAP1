## 2024-06-08 - Optimized ProjectLinkedList Add Operation
**Learning:** The custom `ProjectLinkedList` lacked a tail pointer, causing O(n) traversal for every `add()` operation. This resulted in significant performance bottlenecks (e.g., O(n^2) when building lists, with 50,000 insertions taking ~3.4 seconds).
**Action:** Always verify if custom linked lists maintain a tail pointer when frequent tail insertions are expected. Updating the structure with a `tail` node allows O(1) appends, reducing the 50,000 insertion time to ~5ms.
