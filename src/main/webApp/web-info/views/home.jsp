<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Spring MVC JSP Demo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css"></head>
<body>

<h1>Spring MVC JSP Demo</h1>
<p>${message}</p>
<form action="/greet" method="post">
    <input type="text" name="name" placeholder="Enter your name" required>
    <button type="submit">Submit</button>

</form>

</body>
</html>
