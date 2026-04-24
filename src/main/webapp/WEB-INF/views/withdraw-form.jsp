<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Rút tiền ngân hàng</title>
  <style>.error-text { color: red; font-weight: bold; }</style>
</head>
<body>
<h2>Rút tiền về tài khoản liên kết</h2>

<form:form action="withdraw" modelAttribute="withdrawRequest" method="post">
  <div>
    <label>Nhập số tiền muốn rút (VNĐ):</label><br/>
    <form:input path="withdrawAmount" type="number" placeholder="Ví dụ: 100000" />


    <form:errors path="withdrawAmount" cssClass="error-text" />
  </div>

  <br/>
  <button type="submit">Xác nhận rút tiền</button>
</form:form>

<hr>
<ul>
  <li>Tối thiểu: 50.000 VNĐ</li>
  <li>Phải là bội số của 10.000 VNĐ</li>
</ul>
</body>
</html>