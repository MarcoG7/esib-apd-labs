# APD - Java Servlet Lab

## Author
- **Marc Gerges**

## Software and Versions Used
- **Java**: OpenJDK 8
- **Apache Tomcat**: 9.0.115
- **Jakarta EE**: 8
- **IDE**: IntelliJ IDEA Ultimate
- **Build Tool**: Maven

## Implementation Steps

### 1. Environment Setup
- Downloaded and installed Apache Tomcat 9.0.115
- Configured Tomcat in IntelliJ IDEA as local application server

### 2. Project Creation
- Created new Jakarta EE 8 Web Application project in IntelliJ
- Selected Servlet dependency
- Configured Java 8 as project SDK

### 3. Servlet Implementation
- Created `HelloServlet.java` extending `HttpServlet`
- Used `@WebServlet` annotation with URL pattern `/hello`
- Implemented `doGet()` method to generate HTML response
- Servlet displays "Hello Marc Gerges"

### 4. HTML Page Creation
- Created `index.html` in `webapp/` directory
- Added hyperlink to servlet using relative path

### 5. Deployment and Testing
- Configured Tomcat run configuration in IntelliJ
- Deployed application as exploded WAR artifact
- Tested from browser: `http://localhost:8080/[context-path]/`
- Verified servlet accessible via link and direct URL

## Project Structure
```
lab2_servlet/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/servletdemo/
│       │       └── HelloServlet.java
│       └── webapp/
│           ├── WEB-INF/
│           └── index.html
├── pom.xml
└── README.md
```

## Running the Application

1. Open project in IntelliJ IDEA Ultimate
2. Configure Tomcat server (if not already configured)
3. Run the Tomcat configuration
4. Access application at: `http://localhost:8080/[your-context-path]/`
5. Click the link to navigate to the servlet

## Screenshots

### Tomcat Server Running
![Tomcat Console](screenshots/tomcat_console.png)

### Index Page
![Index HTML](screenshots/index_page.png)

### Servlet Response
![Servlet Output](screenshots/servlet_response.png)

## Key Concepts Learned

- **Servlet Lifecycle**: Container-managed servlet initialization and request handling
- **HTTP Request/Response**: Understanding doGet() method and response generation
- **Annotations vs XML**: Using @WebServlet instead of web.xml configuration
- **Web Application Structure**: WAR file structure and WEB-INF directory
- **Deployment**: Exploded WAR deployment to Tomcat server