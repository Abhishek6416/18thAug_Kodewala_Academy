<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome | My Kingdom</title>

<style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }

    body {
        height: 100vh;
        background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
        display: flex;
        justify-content: center;
        align-items: center;
        color: #fff;
        overflow: hidden;
    }

    .container {
        text-align: center;
        padding: 50px 60px;
        border-radius: 20px;
        background: rgba(255, 255, 255, 0.1);
        backdrop-filter: blur(15px);
        box-shadow: 0 25px 50px rgba(0,0,0,0.5);
        animation: fadeIn 1.5s ease-in-out;
    }

    .container h1 {
        font-size: 42px;
        letter-spacing: 3px;
        margin-bottom: 15px;
        background: linear-gradient(90deg, #ffdd00, #ff8c00);
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;
    }

    .container h2 {
        font-size: 22px;
        font-weight: 300;
        margin-bottom: 30px;
        color: #e0e0e0;
    }

    .btn {
        display: inline-block;
        padding: 14px 40px;
        font-size: 16px;
        font-weight: 600;
        color: #000;
        background: linear-gradient(135deg, #ffdd00, #ff8c00);
        border-radius: 30px;
        text-decoration: none;
        transition: all 0.4s ease;
        box-shadow: 0 10px 25px rgba(255, 200, 0, 0.4);
    }

    .btn:hover {
        transform: translateY(-4px);
        box-shadow: 0 20px 40px rgba(255, 200, 0, 0.7);
    }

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

    /* subtle background animation */
    .circle {
        position: absolute;
        width: 300px;
        height: 300px;
        background: rgba(255,255,255,0.05);
        border-radius: 50%;
        animation: float 10000s infinite ease-in-out;
    }

    .circle.one {
        top: 10%;
        left: 15%;
    }

    .circle.two {
        bottom: 10%;
        right: 20%;
        animation-delay: 10000s;
    }

    @keyframes float {
        0%, 100% { transform: translateY(0); }
        50% { transform: translateY(-40px); }
    }
</style>
</head>

<body>

<div class="circle one"></div>
<div class="circle two"></div>

<div class="container">
    <h1>Power yahan se shuru hota hai yahan pr khtm WLCM TO THE HOUSE OF POWERSTAR</h1>
    <h2>Hello World... Welcome to a New Experience 👑</h2>

    <a href="login" class="btn">Enter the Kingdom</a>
</div>

</body>
</html>
