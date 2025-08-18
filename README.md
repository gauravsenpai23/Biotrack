Steps to Run the Project:

1.  **Prerequisites:**
    *   Java Development Kit (JDK) 11 installed and configured.
    *   Apache Maven installed and configured.
    *   Apache Tomcat 10 installed and configured to run on port 8080.

2.  **Build the Project:**
    *   Open a terminal or command prompt.
    *   Navigate to the root directory of the project (D:\Desktop\BioTrack).
    *   Run the Maven command to clean and build the project:
        ```bash
        mvn clean install
        ```
    *   This will generate a `BioTrack.war` file in the `target` directory.

3.  **Deploy to Tomcat:**
    *   Copy the `BioTrack.war` file from the `target` directory to Tomcat's `webapps` directory (e.g., `C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\`).
    *   Ensure Tomcat is running on port 8080. If not, configure it in `conf/server.xml` (look for the Connector with `port="8080"`).
    *   Restart your Tomcat server.

4.  **Access the Application:**
    *   Open your web browser.
    *   Navigate to the login page:
        ```
        http://localhost:8080/BioTrack
        ```

