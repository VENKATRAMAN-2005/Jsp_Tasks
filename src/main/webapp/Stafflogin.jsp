<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-yEPZ7jP9S0QKiUQ0m3jjsO4ProIW7wvR9gXkI7JOGa2XVsw53Yke2bsdkBbjmmiX" crossorigin="anonymous">
</head>
<body>
    <form method="post" action="stafflogin" class=" container border border-primary p-3 mt-5 rounded-2"  style="width:300px">

        <input class="form-control mt-3"
            type="text" placeholder="Enter your ID"
            name="id" required>

        <input class="form-control mt-3"
            type="password" placeholder="Enter your password"
            name="password" required>

        <button class="btn btn-primary text-white w-100 mt-2 btn-outline-success" type="submit">
            Login
        </button>
        </form>
</body>
</html>