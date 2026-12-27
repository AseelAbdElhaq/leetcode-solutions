# Write your MySQL query statement below
select email 
from Person 
GROUP BY email 
Having COUNT(email)>1;