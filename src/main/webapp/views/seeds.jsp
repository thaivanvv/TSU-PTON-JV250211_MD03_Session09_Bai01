<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 26/08/2025
  Time: 2:54 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>List Seed</title>
    <style>
        form{
            display: flex;
            flex-direction: column;
            gap: 10px;
            margin-bottom: 10px;
        }
        input{
            width: 400px;
            opacity: 0.5;
            height: 40px;
        }
        button{
            height: 40px;
            width: 120px;
            background-color: dodgerblue;
            color: white;
        }
        #addBtn{
            text-decoration: none;
            height: 40px;
            width: 120px;
            background-color: dodgerblue;
            color: white;
            margin-bottom: 10px;
        }
        table{
            border: 1px solid gray;
            width: 90%;
        }
        thead{
            width: 40px;
            background-color: #197519;
            color: white;
        }
        td{
            padding: 10px;
        }
        #editBtn{
            padding: 5px;
            color: black;
            background-color: goldenrod;
        }
        #delBtn{
            padding: 5px;
            color: #bab6b6;
            background-color: #bd1f1f;
        }
        #page_container{
            display: flex;
            flex-direction: row;
            font-size: 30px;
            gap: 15px;
            margin-top: 15px;
        }
        .active{
            color: black;
        }
        .pageBtn{
            color: blue;
        }
    </style>
</head>
<body>
    <form action="/seeds" method="get">
        <input type="text" name="searchName" value="${searchName}" id="searchName">
        <button type="submit">Search</button>
    </form>
    <a id="addBtn" type="button" href="/seeds/add">Add New Seed</a>
    <table>
        <thead>
            <tr>
                <td>ID</td>
                <td>Seed Name</td>
                <td>Quantity</td>
                <td>Category</td>
                <td>Active</td>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="seed" items="${seeds}" varStatus="loop">
                <tr>
                    <td>${loop.index + 1}</td>
                    <td>${seed.seedName}</td>
                    <td>${seed.quantity}</td>
                    <td>${seed.category.cateName}</td>
                    <td class="actBtnContainer">
                        <a href="/seeds/edit/${seed.id}" type="button" id="editBtn">Edit</a>
                        <a href="/seeds/delete/${seed.id}" type="button" id="delBtn">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
        <div id="page_container">
            <c:forEach var="p" items="${pages}">
                <a class="${page == p ? "active" : "pageBtn"}" href="/seeds?page=${p}&size=${size}&searchName=${searchName}">${p}</a>
            </c:forEach>
        </div>

        <c:if test="${not empty message}">
            <script>
                alert("${message}");
            </script>
        </c:if>
</body>
</html>
