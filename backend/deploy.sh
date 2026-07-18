#!/bin/bash
echo "Compiling..."
javac -cp ".:lib/*" -d bin src/servlet/DBConnection.java src/servlet/LoginServlet.java src/servlet/SignupServlet.java src/servlet/HelloServlet.java src/servlet/ProductServlet.java src/servlet/CartServlet.java src/servlet/OrderServlet.java src/servlet/ProductApiServlet.java src/servlet/CartApiServlet.java src/servlet/CORSFilter.java src/dao/UserDAO.java src/dao/ProductDAO.java src/dao/CartDAO.java src/dao/OrderDAO.java src/model/Product.java

echo "Copying files..."
cp WebContent/signup.html /Users/ramcharan/apache-tomcat/webapps/backend/
cp WebContent/login.html /Users/ramcharan/apache-tomcat/webapps/backend/
cp WebContent/index.jsp /Users/ramcharan/apache-tomcat/webapps/backend/
cp WebContent/cart.jsp /Users/ramcharan/apache-tomcat/webapps/backend/
cp WebContent/orders.jsp /Users/ramcharan/apache-tomcat/webapps/backend/
cp WebContent/WEB-INF/web.xml /Users/ramcharan/apache-tomcat/webapps/backend/WEB-INF/web.xml
cp bin/servlet/*.class /Users/ramcharan/apache-tomcat/webapps/backend/WEB-INF/classes/servlet/
cp bin/dao/*.class /Users/ramcharan/apache-tomcat/webapps/backend/WEB-INF/classes/dao/

echo "Restarting Tomcat..."
pkill -f tomcat
sleep 3
/Users/ramcharan/apache-tomcat/bin/startup.sh
echo "Done! Visit http://localhost:8080/backend/products"
