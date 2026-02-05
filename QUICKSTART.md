# Quick Start Guide

## Starting the Application

### Option 1: Using Command Line

**Terminal 1 - Start Backend:**
```powershell
cd backend
mvn spring-boot:run
```

**Terminal 2 - Start Frontend:**
```powershell
streamlit run streamlit_app.py
```

### Option 2: Using PowerShell Script

Create a file `start.ps1`:
```powershell
# Start backend in new window
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd backend; mvn spring-boot:run"

# Wait for backend to start
Start-Sleep -Seconds 10

# Start frontend
streamlit run streamlit_app.py
```

Run: `.\start.ps1`

## First Time Setup

1. **Install Java 17+**: Download from https://adoptium.net/
2. **Install Maven**: Download from https://maven.apache.org/download.cgi
3. **Install Python 3.8+**: Download from https://www.python.org/
4. **Install dependencies**:
   ```powershell
   pip install -r requirements.txt
   cd backend
   mvn clean install
   ```

## Testing the Application

1. Access Streamlit UI: http://localhost:8501
2. Access Backend API: http://localhost:8080/api/health
3. Access H2 Database Console: http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:file:./data/exceldb`
   - Username: `sa`
   - Password: (leave empty)

## Sample Excel File

Create a sample Excel file with this structure:

| Name    | Age | City       | Email              |
|---------|-----|------------|--------------------|
| John    | 30  | New York   | john@example.com   |
| Jane    | 25  | London     | jane@example.com   |
| Bob     | 35  | Paris      | bob@example.com    |

Upload this file to test the application!
