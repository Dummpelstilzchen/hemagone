<!DOCTYPE html>
<html>
<head>
<title>HEMAGONE</title>
</head>
<body>
<h1> HEMAGONE </h><hr>
<h4>Личное дело</h4>
<#list images as img>
<img src="/image/${product.images[0].id}"  height="60px"/><br><br>
</#list>
<b> Кличка </b> ${product.title}<br>
<b> Коротко и по делу </b> ${product.description}<br>
<b> Цена </b> ${product.price}<br>
<b> Владения </b> ${product.city}<br>
<b> Владелец </b> ${product.author}<br>
<hr>
<hr3>Уничтожить тварь</hr>
<form action="/product/delete/${product.id}" method="post">

<input type="submit" value="Вынести мусор"/>
</form>
</body>
</html>