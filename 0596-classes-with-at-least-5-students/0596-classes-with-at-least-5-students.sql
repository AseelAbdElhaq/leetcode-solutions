# Write your MySQL query statement below
select class
from Courses
Group by class 
HAVING COUNT(*)>=5
ORDER BY COUNT(*) DESC ;