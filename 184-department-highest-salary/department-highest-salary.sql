# Write your MySQL query statement below
SELECT d.name AS Department ,e.name AS Employee,e.salary AS salary
FROM Employee e
LEFT JOIN Department d
ON e.departmentId = d.id
WHERE salary=(
    SELECT MAX(e2.salary) FROM Employee e2
    WHERE e2.departmentId=e.departmentId
);
