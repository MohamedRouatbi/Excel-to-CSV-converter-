# Excel to CSV Converter

A simple web application built with Flask that converts Excel files (.xlsx, .xls) to CSV format.

## Features

- 📤 Drag & drop or click to upload Excel files
- 🔄 Instant conversion from Excel to CSV
- 💾 Automatic download of converted CSV file
- 🎨 Modern, responsive UI
- ⚡ Fast processing with pandas
- 🛡️ File type and size validation (max 16MB)

## Installation

1. Install dependencies:

```bash
pip install -r requirements.txt
```

## Usage

1. Run the application:

```bash
python app.py
```

2. Open your browser and navigate to:

```
http://localhost:5000
```

3. Upload an Excel file (.xlsx or .xls) and click "Convert to CSV"

4. The CSV file will be automatically downloaded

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
