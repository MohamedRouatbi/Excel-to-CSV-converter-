# Excel to CSV Converter with Database Storage

A full-stack application that converts Excel files to CSV format and stores the data in a SQL database.

## Architecture

- **Frontend**: Streamlit (Python)
- **Backend**: Spring Boot (Java)
- **Database**: H2 (Development) / MySQL or PostgreSQL (Production)

## Project Structure

```
excel_to_csv/
├── streamlit_app.py          # Streamlit frontend
├── requirements.txt           # Python dependencies
├── backend/                   # Spring Boot backend
│   ├── pom.xml               # Maven configuration
│   └── src/
│       └── main/
│           ├── java/com/excel/converter/
│           │   ├── ExcelToCsvApplication.java
│           │   ├── controller/
│           │   │   └── ExcelController.java
│           │   ├── service/
│           │   │   └── ExcelProcessingService.java
│           │   ├── model/
│           │   │   ├── CsvData.java
│           │   │   └── UploadHistory.java
│           │   └── repository/
│           │       ├── CsvDataRepository.java
│           │       └── UploadHistoryRepository.java
│           └── resources/
│               ├── application.properties
│               └── schema.sql
└── uploads/                   # Temporary file storage
```

## Prerequisites

### For Frontend (Streamlit)
- Python 3.8 or higher
- pip (Python package manager)

### For Backend (Spring Boot)
- Java 17 or higher
- Maven 3.6 or higher
- (Optional) MySQL or PostgreSQL for production

## Installation & Setup

### 1. Install Python Dependencies

```bash
pip install -r requirements.txt
```

### 2. Setup Spring Boot Backend

#### Navigate to backend directory
```bash
cd backend
```

#### Build the project
```bash
mvn clean install
```

### 3. Database Configuration

By default, the application uses **H2 Database** (file-based) for development.

#### For MySQL (Production):
1. Create database:
   ```sql
   CREATE DATABASE excel_csv_db;
   ```

2. Edit `backend/src/main/resources/application.properties`:
   - Comment out H2 configuration
   - Uncomment MySQL configuration
   - Update username and password

#### For PostgreSQL (Production):
1. Create database:
   ```sql
   CREATE DATABASE excel_csv_db;
   ```

2. Edit `backend/src/main/resources/application.properties`:
   - Comment out H2 configuration
   - Uncomment PostgreSQL configuration
   - Update username and password

## Running the Application

### 1. Start Spring Boot Backend

```bash
cd backend
mvn spring-boot:run
```

The backend will start on **http://localhost:8080**

You can verify it's running by visiting:
- API Health Check: http://localhost:8080/api/health
- H2 Console (if using H2): http://localhost:8080/h2-console

### 2. Start Streamlit Frontend

Open a new terminal and run:

```bash
streamlit run streamlit_app.py
```

The frontend will open automatically in your browser at **http://localhost:8501**

## Usage

1. **Open the Streamlit app** in your browser
2. **Upload an Excel file** (.xlsx or .xls)
3. **Preview the data** (optional)
4. **Click "Convert & Save to DB"** to:
   - Convert Excel to CSV format
   - Save all data to SQL database
   - View upload summary
5. **Click "Download CSV"** to download the CSV file directly
6. **Check Database Records** using the sidebar refresh button

## API Endpoints

### POST /api/upload
Upload and process Excel file
- **Request**: multipart/form-data with file
- **Response**: JSON with records saved and summary

### GET /api/records
Get all CSV data records from database
- **Response**: JSON array of all records

### GET /api/history
Get upload history (last 10 uploads)
- **Response**: JSON array of upload history

### GET /api/health
Health check endpoint
- **Response**: JSON with status

## Database Schema

### csv_data table
- `id`: Primary key
- `file_name`: Original Excel filename
- `row_number`: Row number in Excel
- `column_name`: Column header name
- `cell_value`: Cell value as text
- `upload_timestamp`: When uploaded

### upload_history table
- `id`: Primary key
- `file_name`: Original filename
- `total_rows`: Number of rows processed
- `total_columns`: Number of columns
- `records_saved`: Total records saved
- `upload_timestamp`: When uploaded
- `status`: Upload status (SUCCESS/FAILED)

## Features

✅ Excel file upload (.xlsx, .xls)  
✅ Real-time data preview  
✅ Conversion to CSV format  
✅ Database storage with full history  
✅ RESTful API backend  
✅ Cross-Origin Resource Sharing (CORS) enabled  
✅ File size validation (16MB limit)  
✅ Error handling and validation  
✅ Upload history tracking  
✅ Modern Streamlit UI  

## Troubleshooting

### Backend not connecting
- Ensure Spring Boot is running on port 8080
- Check `mvn spring-boot:run` output for errors
- Verify database connection in application.properties

### File upload fails
- Check file size (must be < 16MB)
- Ensure file is .xlsx or .xls format
- Check backend logs for detailed error

### Database errors
- Verify database credentials in application.properties
- Ensure database server is running (for MySQL/PostgreSQL)
- Check H2 console at http://localhost:8080/h2-console

## Development

### Adding New Features
1. Backend changes: Add endpoints in `ExcelController.java`
2. Service logic: Update `ExcelProcessingService.java`
3. Frontend: Modify `streamlit_app.py`

### Switching Databases
Edit `application.properties` and update:
- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`
- `spring.jpa.properties.hibernate.dialect`
If you get a "failed to fetch" error or 500 internal server error:

1. **Make sure all dependencies are installed**, especially `openpyxl`:
   ```bash
   pip install openpyxl pandas Flask xlrd Werkzeug
   ```

2. **Check the terminal** where Flask is running for error messages

3. **Restart the Flask server** after installing packages

### "Missing optional dependency 'openpyxl'"
This means openpyxl is not installed. Run:
```bash
pip install openpyxl
```

### Server not starting
- Make sure port 5000 is not already in use
- Check that Python 3.7+ is installed: `python --version`

## Technologies

- **Backend**: Flask (Python)
- **Excel Processing**: pandas, openpyxl, xlrd
- **Frontend**: HTML, CSS, JavaScript
- **File Handling**: Werkzeug

## File Structure

```
excel_to_csv/
├── app.py              # Flask application
├── templates/
│   └── index.html      # Web interface
├── uploads/            # Temporary upload folder (auto-created)
├── requirements.txt    # Python dependencies
└── README.md          # This file
```

## Configuration

- **Max File Size**: 16MB (configurable in app.py)
- **Port**: 5000 (configurable in app.py)
- **Allowed Extensions**: .xlsx, .xls

## Notes

- The application runs in debug mode by default for development
- For production, disable debug mode and use a proper WSGI server like Gunicorn
