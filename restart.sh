#!/bin/bash
echo "=== Redémarrage complet de l'application company ==="

echo "1. Arrêt de Tomcat..."
/opt/tomcat9/bin/shutdown.sh 2>/dev/null
sleep 3

echo "2. Nettoyage (sudo requis)..."
sudo rm -rf /opt/tomcat9/webapps/company*
sudo rm -rf /opt/tomcat9/work/Catalina/localhost/company

echo "3. Build..."
cd /Projets/TP-java/company
mvn clean package -DskipTests -q

echo "4. Copie du WAR..."
cp target/company.war /opt/tomcat9/webapps/company.war

echo "5. Démarrage de Tomcat..."
/opt/tomcat9/bin/startup.sh

echo "6. Test..."
sleep 5
curl -s -o /dev/null -w "Code: %{http_code}\n" http://localhost:8080/company/