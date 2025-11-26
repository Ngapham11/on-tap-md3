<%--
  Created by IntelliJ IDEA.
  User: phuch
  Date: 11/27/2025
  Time: 12:21 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="f" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
    <title></title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
    <style>
        .errorCss{
            color: red;
        }
    </style>
</head>
<body>
<div class="container">
    <f:form method="post" modelAttribute="flightDto" enctype="multipart/form-data"
            action="${pageContext.request.contextPath}/add_flight">
        <div class="form-group">
            <f:hidden path="id" class="form-control"  />
        </div>
        <div class="form-group">
            <label >Flight Name</label>
            <f:input path="flightName" class="form-control" />
            <f:errors path="flightName" cssClass="errorCss"/>
        </div>
        <div class="form-group">
            <label >Starting Point</label>
            <f:input path="startingPoint" class="form-control" />
            <f:errors path="startingPoint" cssClass="errorCss"/>
        </div>
        <div class="form-group">
            <label >Destination</label>
            <f:input path="destination" class="form-control" />
            <f:errors path="destination" cssClass="errorCss"/>
        </div>
        <div class="form-group">
            <label >Departure Date</label>
            <f:input path="departureDate" type="date" class="form-control" />
            <f:errors path="departureDate" cssClass="errorCss"/>
        </div>
        <div class="form-group">
            <label >Travel Time</label>
            <f:input path="travelTime" class="form-control" />
            <f:errors path="travelTime" cssClass="errorCss"/>
        </div>
        <div class="form-group">
            <label >Time Unit</label>
            <f:input path="timeUnit" class="form-control" />
            <f:errors path="timeUnit" cssClass="errorCss"/>
        </div>
        <div class="form-group">
            <label >Image</label>
            <f:input path="image" type="file" class="form-control" />
            <f:errors path="image" cssClass="errorCss"/>
        </div>
        <div class="form-group">
            <label >Status</label>
            <f:select path="status">
                <f:options items="${statusList}"/>
            </f:select>
            <f:errors path="status" cssClass="errorCss"/>
        </div>
        <div>
            <button type="submit" class="btn btn-primary">Save</button>
        </div>
    </f:form>
</div>


</body>
</html>



