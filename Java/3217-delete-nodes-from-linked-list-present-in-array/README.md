<h2><a href="https://leetcode.com/problems/delete-nodes-from-linked-list-present-in-array/">3217. Delete Nodes From Linked List Present in Array</a></h2><img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr>

<div><p>You are given an array of integers <code>nums</code> and the <code>head</code> of a linked list. Return the <code>head</code> of the modified linked list after removing all nodes from the linked list that have a value that exists in <code>nums</code>.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,2,3], head = [1,2,3,4,5]
<strong>Output:</strong> [4,5]
<strong>Explanation:</strong>
Remove the nodes with values 1, 2, and 3.
</pre>

<img src="https://assets.leetcode.com/uploads/2024/06/11/linkedlistexample0.png" alt="Example 1" />

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [1], head = [1,2,1,2,1,2]
<strong>Output:</strong> [2,2,2]
<strong>Explanation:</strong>
Remove the nodes with value 1.
</pre>

<img src="https://assets.leetcode.com/uploads/2024/06/11/linkedlistexample1.png" alt="Example 2" />

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> nums = [5], head = [1,2,3,4]
<strong>Output:</strong> [1,2,3,4]
<strong>Explanation:</strong>
No node has value 5.
</pre>

<img src="https://assets.leetcode.com/uploads/2024/06/11/linkedlistexample2.png" alt="Example 3" />

<p><strong>Constraints:</strong></p>

<ul>
<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
<li><code>1 &lt;= nums[i] &lt;= 10<sup>5</sup></code></li>
<li>All elements in <code>nums</code> are unique.</li>
<li>The number of nodes in the given list is in the range <code>[1, 10<sup>5</sup>]</code>.</li>
<li><code>1 &lt;= Node.val &lt;= 10<sup>5</sup></code></li>
<li>The input is generated such that there is at least one node in the linked list that has a value not present in <code>nums</code>.</li>
</ul>
</div>
