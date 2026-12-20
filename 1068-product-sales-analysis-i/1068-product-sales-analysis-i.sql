select product_name, year, price
from sales s
JOIN product p
on s.product_id = p.product_id