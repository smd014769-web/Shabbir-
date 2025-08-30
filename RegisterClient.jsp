<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>REGISTER FORM</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"/>
</head>
<body>
<div style="width: 30%; margin: 50px auto;">
	<h2 class="text-primary">REGISTER PAGE</h2>
	<form action="RegisterAddServe" method="post">
		<input type="text" name="uname" class="form-control" placeholder="ENTER YOUR NAME">
		<input type="password" name="pass" class="form-control" placeholder="ENTER YOUR CID">
		<input type="text" name="nm" class="form-control" placeholder="SET YOUR PASSWORD">
		
		<input type="submit" class="form-control" class="btn btn-outline-primary" name="Register" value="Register">
	</form>
</div>
</body>
</html>