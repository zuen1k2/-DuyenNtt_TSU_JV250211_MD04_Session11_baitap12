<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title> Cap nhat thong tin sach </title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            padding: 20px;
        }
        h2 {
            text-align: center;
            color: #333;
        }
        form {
            max-width: 600px;
            margin: 0 auto;
            background-color: white;
            padding: 20px;
            border-radius: 5px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }
        input, select {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        button {
            background-color: #4CAF50;
            color: white;
            border: none;
            padding: 10px;
            width: 100%;
            cursor: pointer;
        }
        button:hover {
            background-color: #45a049;
        }
        .error {
            color: red;
            margin-bottom: 15px;
            text-align: center;
        }
    </style>

</head>
<body>
<h2> Cập nhật sản phẩm</h2>
<c:if test="${empty not message}">
    <script>
        alert("${message}")
    </script>
</c:if>

<form:form action="/products/edit/${id}" method="post" modelAttribute="product" enctype="multipart/form-data">
    <form:label path="productName" />productName
    <form:input path="productName"/>
    <form:errors path="productName" cssClass="error"/>

    <form:label path="price"/>price
    <form:input path="price"/>
    <form:errors path="price" cssClass="error"/>

    <form:label path="stock" />stock
    <form:input path="stock"/>
    <form:errors path="stock" cssClass="error"/>

    <form:label path="status"/> status
    <form:select path="status">
        <form:option value="true"> active</form:option>
        <form:option value="false"> inactive</form:option>
    </form:select>

    <input type="file" name="image">
    <form:errors path="image" cssClass="error"/>
    <p> Hình ảnh cũ:</p>
    <img src="${image}" alt="Hình ảnh sản phẩm cũ" width="150" height="150">
    <button type="submit"> Cập nhật sản phẩm </button>

</form:form>
</body>
</html>
