# Customer Portal - Frontend

A modern, responsive customer management UI built with **Alpine.js** and **Tailwind CSS**.

## Features

✨ **Professional Design**
- Gradient background with modern color scheme
- Responsive layout that works on all devices
- Smooth animations and transitions
- Professional modals and forms

🎯 **User-Friendly Interface**
- Intuitive CRUD operations (Create, Read, Update, Delete)
- Real-time form validation
- Success and error notifications
- Loading states and user feedback

📱 **Responsive UI**
- Mobile-friendly design
- Adaptive layout for different screen sizes
- Touch-friendly buttons and controls

🔐 **Client-Side Validation**
- Real-time input validation
- User-friendly error messages
- Visual feedback for invalid inputs

## Technologies Used

- **Alpine.js 3.x** - Lightweight JavaScript framework for interactivity
- **Tailwind CSS** - Utility-first CSS framework for styling
- **Font Awesome 6.4** - Icon library
- **Vanilla JavaScript** - No build tools required

## Project Structure

```
CustomerPortal/
├── index.html          # Main HTML template
├── app.js              # Alpine.js application logic
└── README.md           # This file
```

## Getting Started

### Prerequisites

- Any modern web browser (Chrome, Firefox, Safari, Edge)
- No build tools or dependencies to install
- All dependencies are loaded from CDN

### Installation & Running

#### Option 1: Using Python (Recommended)

**Python 3:**
```bash
cd CustomerPortal
python -m http.server 3000
```

**Python 2:**
```bash
cd CustomerPortal
python -m SimpleHTTPServer 3000
```

#### Option 2: Using Node.js

```bash
cd CustomerPortal
npx http-server -p 3000
```

#### Option 3: Using PHP

```bash
cd CustomerPortal
php -S localhost:3000
```

#### Option 4: Using a Live Server Extension

If using VS Code:
1. Install "Live Server" extension
2. Right-click `index.html`
3. Select "Open with Live Server"

#### Option 5: Quick Start Scripts

**Windows:**
```bash
./start-frontend.bat
```

**Linux/macOS:**
```bash
chmod +x start-frontend.sh
./start-frontend.sh
```

### Accessing the Application

Once the server is running, open your browser and navigate to:
```
http://localhost:3000
```

## Application Structure

### HTML Structure (index.html)

- **Header**: Displays "Customer Portal" with current date
- **Main Content**: Customer table with action buttons
- **Modal**: Form for creating/editing customers
- **Footer**: Copyright information
- **Alerts**: Success/error notification containers

### JavaScript Architecture (app.js)

The application uses Alpine.js with the following main functions:

#### Data Properties
- `customers[]` - Array of customer objects
- `form` - Current form data being edited/created
- `errors` - Validation error messages
- `showModal` - Modal visibility state
- `isEditing` - Edit mode flag
- `loading` - Data loading state
- `successMessage` - Success notification
- `errorMessage` - Error notification

#### Core Methods
- `init()` - Initialize the app and load customers
- `fetchCustomers()` - Fetch all customers from API
- `createCustomer()` - Create new customer
- `updateCustomer()` - Update existing customer
- `deleteCustomer()` - Delete a customer
- `validateForm()` - Client-side validation
- `openCreateModal()` - Show create form
- `editCustomer()` - Show edit form
- `closeModal()` - Close modal

## API Integration

### Backend Connection

The frontend communicates with the backend API at:
```
http://localhost:1234/api/v1
```

### API Endpoints Used

| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/customers` | Fetch all customers |
| POST | `/customers` | Create new customer |
| GET | `/customers/{id}` | Get single customer |
| PUT | `/customers/{id}` | Update customer |
| DELETE | `/customers/{id}` | Delete customer |

## Form Validation

### Client-Side Validation Rules

| Field | Validation |
|-------|-----------|
| First Name | Required, 2-50 characters |
| Last Name | Required, 2-50 characters |
| Age | Required, 18-58 range |
| Gender | Required, one of: male, female, others |
| Mobile | Required, exactly 10 digits |
| Email | Required, valid email format |

### Error Handling

- Invalid input shows inline error messages
- API errors display in modal dialog
- Network errors show notification toast
- Duplicate email/mobile show conflict error

## User Interactions

### Creating a Customer

1. Click "Add Customer" button
2. Fill in the form fields
3. Form validates in real-time
4. Click "Save" to create
5. Success message appears
6. Table refreshes automatically

### Editing a Customer

1. Click edit icon (pencil) in customer row
2. Modal opens with current data
3. Modify desired fields
4. Click "Update" to save
5. Success message appears
6. Table updates

### Deleting a Customer

1. Click delete icon (trash) in customer row
2. Confirmation dialog appears
3. Confirm deletion
4. Success message appears
5. Customer removed from table

## Styling & Design

### Color Scheme

- **Primary**: Purple/Indigo gradients
- **Success**: Green notifications
- **Error**: Red notifications
- **Backgrounds**: Dark theme with transparency
- **Text**: White/light gray on dark backgrounds

### Key CSS Classes

- `.bg-gradient-to-br` - Main page gradient
- `.backdrop-blur` - Blur effect for modals
- `.fade-enter` - Animation for new elements
- `.transition` - Smooth transitions
- `:hover:scale-*` - Hover animations

## Browser Compatibility

| Browser | Support |
|---------|---------|
| Chrome | ✅ Full |
| Firefox | ✅ Full |
| Safari | ✅ Full |
| Edge | ✅ Full |
| IE 11 | ❌ Not Supported |

## Performance

- **Zero Build**: No build step required
- **CDN Dependencies**: Loaded from CDN for fast load times
- **Lightweight**: Minimal JavaScript bundle
- **Responsive**: Optimized for all screen sizes
- **Efficient**: Uses Alpine.js for minimal DOM manipulation

## Troubleshooting

### Frontend Not Loading

**Issue:** Page shows blank or 404
- **Solution**: Ensure server is running on correct port (3000)
- **Check**: Open browser console (F12) for errors

### Backend Connection Error

**Issue:** "Cannot connect to server" or CORS error
- **Solution**: Ensure backend is running on http://localhost:1234
- **Check**: Backend logs for errors
- **Verify**: Port 1234 is not blocked by firewall

### Form Validation Not Working

**Issue:** Validation errors not showing
- **Solution**: Check browser console for JavaScript errors
- **Check**: Ensure all required fields are filled

### Buttons Not Responding

**Issue:** Clicks have no effect
- **Solution**: Ensure Alpine.js loaded successfully (check Network tab)
- **Check**: Browser console for errors

## Development Tips

### Adding New Fields

1. Add field to `form` object in `customerApp()`
2. Add validation rule in `validateForm()`
3. Add input in HTML form
4. Add error display element

### Customizing Styles

- Tailwind CSS classes can be modified in HTML
- Custom CSS in `<style>` tag in HTML head
- Hover and animation effects use `@keyframes`

### Testing Workflow

1. Start backend on port 1234
2. Start frontend on port 3000
3. Open browser DevTools (F12)
4. Use Network tab to monitor API calls
5. Use Console tab for JavaScript errors

## API Testing

Use the Postman collection included in the project:
- **File**: `CustomerService/postman_collection.json`
- **Import**: Open in Postman
- **Variables**: Set `base_url` to `http://localhost:1234/api/v1`

## Security Notes

- No authentication required (as per requirements)
- Frontend validation provides user experience, not security
- All sensitive validation happens on backend
- CORS enabled for development

## Future Enhancements

Possible improvements:
- Search and filter functionality
- Pagination for large datasets
- Sorting by column headers
- Export to CSV
- Print customer list
- Advanced filtering
- Dark/light mode toggle
- Internationalization (i18n)

## License

Copyright 2026 MyTech - All Rights Reserved

---

**Need help?** Check the main [README.md](../README.md) for complete documentation.
