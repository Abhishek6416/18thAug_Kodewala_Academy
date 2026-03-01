<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Welcome</title>

<style>
/* Reset */
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

/* Background */
body {
    height: 100vh;
    background: linear-gradient(135deg, #667eea, #764ba2);
    display: flex;
    justify-content: center;
    align-items: center;
}

/* Glass Card */
.card {
    background: rgba(255, 255, 255, 0.15);
    backdrop-filter: blur(12px);
    padding: 40px 50px;
    border-radius: 16px;
    text-align: center;
    box-shadow: 0 20px 40px rgba(0, 0, 0, 0.3);
    animation: fadeIn 1.2s ease-in-out;
}

/* Heading */
.card h2 {
    color: #ffffff;
    font-size: 36px;
    margin-bottom: 25px;
    letter-spacing: 1px;
}

/* Button */
.card a {
    display: inline-block;
    text-decoration: none;
    padding: 14px 30px;
    background: linear-gradient(135deg, #ff512f, #f09819);
    color: white;
    font-size: 16px;
    font-weight: bold;
    border-radius: 30px;
    transition: all 0.4s ease;
    box-shadow: 0 10px 20px rgba(0, 0, 0, 0.3);
}

/* Hover Effect */
.card a:hover {
    transform: translateY(-4px) scale(1.05);
    box-shadow: 0 15px 30px rgba(0, 0, 0, 0.4);
    background: linear-gradient(135deg, #f09819, #ff512f);
}

/* Animation */
@keyframes fadeIn {
    from {
        opacity: 0;
        transform: translateY(30px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}
</style>
</head>

<body>

<div class="card">
    <h2>Hello World! 👋</h2>
    <a href="showStatus/101">🚀 View Status</a>
</div>

</body>
</html>
