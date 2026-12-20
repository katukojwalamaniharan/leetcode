select product_name, year, price
from sales s
LEFT JOIN product p
on s.product_id = p.product_id