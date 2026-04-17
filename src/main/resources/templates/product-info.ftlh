<!DOCTYPE html>
<html>
<head>
<title>HEMAGONE</title>
</head>
<body>
<h1> HEMAGONE </h><hr>
<h4>Подробное описание</h4>
<#list images as img>
<img src="/image/${product.images[0].id}"  height="60px"/><br><br>
</#list>
<b> Название </b> ${product.title}<br>
<b> Описание </b> ${product.description}<br>
<b> Цена </b> ${product.price}<br>
<b> Город </b> ${product.city}<br>
<b> Владелец </b> ${product.author}<br>
<hr>
<hr3>Удалить товар</hr>
<form action="/product/delete/${product.id}" method="post">

<input type="submit" value="Удалить"/>
</form>
</body>
</html>