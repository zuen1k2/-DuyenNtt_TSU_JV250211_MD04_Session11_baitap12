<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title> Danh sach san pham</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f9f9f9;
        }

        h2 {
            text-align: center;
            color: #333;
        }

        div {
            margin: 15px 0;
            text-align: center;
        }

        button {
            background-color: #4CAF50;
            border: none;
            padding: 8px 14px;
            margin: 5px;
            border-radius: 5px;
        }

        button a {
            text-decoration: none;
            color: white;
        }

        button:hover {
            background-color: #45a049;
        }

        form {
            margin-top: 10px;
        }

        input[type="text"] {
            padding: 6px;
            width: 200px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        table {
            width: 90%;
            margin: 20px auto;
            border-collapse: collapse;
            background: white;
            box-shadow: 0px 2px 8px rgba(0,0,0,0.1);
        }

        table th, table td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: center;
        }

        table th {
            background-color: #4CAF50;
            color: white;
        }

        table tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        table tr:hover {
            background-color: #e8f5e9;
        }

        img {
            width: 80px;
            height: auto;
            border-radius: 6px;
        }
    </style>
</head>
<body>
<c:if test="${not empty message}">
    <script>
        alert("${message}");
    </script>
</c:if>
<h2> Danh sách sản phẩm</h2>
<div>
    <button><a href="products/add"> Thêm mới sản phẩm </a></button>
    <button><a href="auth/logout"> Đăng xuất </a></button>
</div>
    <div>
        <form action="products" method="get">
            <input type="text" name="searchNameProduct" placeholder="Tìm kiếm sản phẩm" value="${search}"/>
            <button type="submit"> Tìm kiếm</button>
        </form>
    </div>
<table>
    <tr>
        <th>Tên Sản Phẩm</th>
        <th>Giá</th>
        <th>Số Lượng</th>
        <th>Hình Ảnh</th>
        <th>Trạng Thái</th>
        <th>Hành Động</th>
    </tr>
    <c:forEach var="p" items="${products}">
        <tr>
            <td>${p.productName}</td>
            <td>${p.price}</td>
            <td>${p.stock}</td>
            <td><img src="${p.image}" alt="${p.productName}"></td>
            <td>${p.status ? 'Còn bán' : 'Ngừng bán'}</td>
            <td>
                <button ><a href="/products/edit/${p.id}">Sửa </a> </button>
                <button > <a href="/products/delete/${p.id}" onclick="return confirm('Bạn có chắc chắn muốn xóa sản phẩm này chứ?')"> Xóa</a></button>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
