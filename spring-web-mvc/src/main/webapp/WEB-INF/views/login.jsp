<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Creative Login Page</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            height: 100vh;
            background: linear-gradient(135deg, #667eea, #764ba2);
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .login-container {
            width: 380px;
            padding: 35px;
            background: rgba(255, 255, 255, 0.15);
            backdrop-filter: blur(12px);
            border-radius: 15px;
            box-shadow: 0 20px 40px rgba(0,0,0,0.2);
            color: #fff;
        }

        .login-container h2 {
            text-align: center;
            margin-bottom: 25px;
            font-size: 28px;
            font-weight: 600;
        }

        .input-group {
            position: relative;
            margin-bottom: 25px;
        }

        .input-group input {
            width: 100%;
            padding: 12px 10px;
            background: transparent;
            border: none;
            border-bottom: 2px solid rgba(255,255,255,0.5);
            color: #fff;
            font-size: 16px;
            outline: none;
        }

        .input-group label {
            position: absolute;
            top: 50%;
            left: 10px;
            color: rgba(255,255,255,0.7);
            font-size: 14px;
            transform: translateY(-50%);
            pointer-events: none;
            transition: 0.3s;
        }

        .input-group input:focus + label,
        .input-group input:valid + label {
            top: -6px;
            font-size: 12px;
            color: #ffd86b;
        }

        .input-group input:focus {
            border-bottom-color: #ffd86b;
        }

        .btn {
            width: 100%;
            padding: 12px;
            background: linear-gradient(135deg, #ffd86b, #ffb347);
            border: none;
            border-radius: 25px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: 0.3s;
            margin-top: 10px;
        }

        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 10px 20px rgba(0,0,0,0.3);
        }

        .footer-text {
            text-align: center;
            margin-top: 18px;
            font-size: 14px;
            color: rgba(255,255,255,0.8);
        }

        .footer-text a {
            color: #ffd86b;
            text-decoration: none;
            font-weight: 500;
        }

        .footer-text a:hover {
            text-decoration: underline;
        }

        @media (max-width: 420px) {
            .login-container {
                width: 90%;
            }
        }
    </style>
</head>

<body>

<div class="login-container">
    <h2>Welcome Back</h2>

    <form action="login" method="post">
        <div class="input-group">
            <input type="text" name="name" required>
            <label>Full Name</label>
        </div>

        <div class="input-group">
            <input type="email" name="email" required>
            <label>Email Address</label>
        </div>

        <div class="input-group">
            <input type="tel" name="phone" required>
            <label>Phone Number</label>
        </div>

        <button type="submit" class="btn">Login</button>
    </form>

    <div class="footer-text">
        New here? <a href="#">Create Account</a>
    </div>
</div>

</body>
</html>
