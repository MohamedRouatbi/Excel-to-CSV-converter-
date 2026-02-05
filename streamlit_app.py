import streamlit as st
import requests
import pandas as pd
from io import BytesIO

# Configure page
st.set_page_config(
    page_title="Excel to CSV Converter",
    page_icon="📊",
    layout="centered"
)

# Backend API URL
BACKEND_URL = "http://localhost:8080/api"

# Custom CSS
st.markdown("""
    <style>
    .main {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    }
    .stApp {
        background: transparent;
    }
    div[data-testid="stFileUploader"] {
        background: white;
        padding: 20px;
        border-radius: 15px;
        box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
    }
    </style>
""", unsafe_allow_html=True)

# Title
st.title("📊 Excel to CSV Converter")
st.markdown("Upload your Excel file to convert and save to database")

# File uploader
uploaded_file = st.file_uploader(
    "Choose an Excel file",
    type=['xlsx', 'xls'],
    help="Upload .xlsx or .xls files only"
)

if uploaded_file is not None:
    # Display file details
    col1, col2 = st.columns(2)
    with col1:
        st.info(f"📄 **File:** {uploaded_file.name}")
    with col2:
        st.info(f"📦 **Size:** {uploaded_file.size / 1024:.2f} KB")
    
    # Preview button
    if st.button("👁️ Preview Data"):
        try:
            df = pd.read_excel(uploaded_file)
            st.success(f"✅ File loaded successfully! Found {len(df)} rows and {len(df.columns)} columns")
            st.dataframe(df.head(10), use_container_width=True)
            uploaded_file.seek(0)  # Reset file pointer
        except Exception as e:
            st.error(f"❌ Error reading file: {str(e)}")
    
    # Convert and Save button
    col1, col2 = st.columns(2)
    
    with col1:
        if st.button("💾 Convert & Save to DB", type="primary", use_container_width=True):
            try:
                with st.spinner("Processing..."):
                    # Send file to backend
                    files = {'file': (uploaded_file.name, uploaded_file.getvalue(), uploaded_file.type)}
                    response = requests.post(f"{BACKEND_URL}/upload", files=files)
                    
                    if response.status_code == 200:
                        result = response.json()
                        st.success(f"✅ Success! Saved {result.get('recordsSaved', 0)} records to database")
                        
                        # Display summary
                        if 'summary' in result:
                            st.json(result['summary'])
                    else:
                        st.error(f"❌ Error: {response.json().get('error', 'Unknown error')}")
            except requests.exceptions.ConnectionError:
                st.error("❌ Cannot connect to backend server. Please ensure Spring Boot backend is running on port 8080")
            except Exception as e:
                st.error(f"❌ Error: {str(e)}")
    
    with col2:
        if st.button("📥 Download CSV", use_container_width=True):
            try:
                with st.spinner("Converting..."):
                    # Convert to CSV
                    df = pd.read_excel(uploaded_file)
                    csv = df.to_csv(index=False)
                    
                    # Provide download
                    csv_filename = uploaded_file.name.rsplit('.', 1)[0] + '.csv'
                    st.download_button(
                        label="⬇️ Download CSV",
                        data=csv,
                        file_name=csv_filename,
                        mime='text/csv',
                        use_container_width=True
                    )
            except Exception as e:
                st.error(f"❌ Error: {str(e)}")

# Sidebar - Database Records
st.sidebar.header("📊 Database Records")
if st.sidebar.button("🔄 Refresh Records"):
    try:
        response = requests.get(f"{BACKEND_URL}/records")
        if response.status_code == 200:
            records = response.json()
            st.sidebar.success(f"Total Records: {len(records)}")
            
            if records:
                # Display recent uploads
                st.sidebar.subheader("Recent Uploads")
                for record in records[:5]:
                    with st.sidebar.expander(f"ID: {record.get('id', 'N/A')}"):
                        st.write(record)
        else:
            st.sidebar.error("Failed to fetch records")
    except requests.exceptions.ConnectionError:
        st.sidebar.error("Backend not connected")
    except Exception as e:
        st.sidebar.error(f"Error: {str(e)}")

# Footer
st.markdown("---")
st.markdown("""
    <div style='text-align: center; color: white;'>
        <p>🚀 Powered by Streamlit + Spring Boot</p>
    </div>
""", unsafe_allow_html=True)
