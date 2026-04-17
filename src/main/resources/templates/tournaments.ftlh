<!DOCTYPE html>
<html>
<head>
<title>HEMAGONE</title>
</head>
<body>
<h1> HEMAGONE </h><hr>
<h4>Лучшие гладиаторы империи от Калининграда до Владивостока!</h4>
<form action"/" method= "get">
Найти тварь по кличке: <input type"text" name= "title"><br>
<input type= "submit" value="Поиск"/>
</form>
<#list products as product>
<div>
<p><b>${product.title}</b>${product.price} денариев| <a href="/product/${product.id}"> Узнать поближе...</a></p>
<div>
</#list>
<hr>
<h3>Породить новое исчадие ада</h3>
<form action="/product/create" method="post" enctype="multipart/form-data">
    Имя во Свинье: <input type="text" name="title"/><br><br>
    Вкратце и по сути: <input type="text" name="description"/><br><br>
    Цена: <input type="number" name="price"/><br><br>
    Город: <input type="text" name="city"/><br><br>
    Владелец: <input type="text" name="author"/><br><br>

  Первая фотография: <input type="file" name="imageFiles"/><br>
  Вторая фотография: <input type="file" name="imageFiles"/><br>
  Третья фотография: <input type="file" name="imageFiles"/><br>

    <input type="submit" value="Заполучить"/>
</form>
</body>
</html>