function customerApp() {
    return {
        // Data
        customers: [],
        loading: false,
        showModal: false,
        isEditing: false,
        successMessage: '',
        errorMessage: '',
        formSubmitting: false,
        formError: '',

        form: {
            id: null,
            firstName: '',
            lastName: '',
            age: '',
            gender: '',
            mobileNumber: '',
            email: ''
        },

        errors: {
            firstName: '',
            lastName: '',
            age: '',
            gender: '',
            mobileNumber: '',
            email: ''
        },

        // API Configuration
        API_BASE_URL: 'http://localhost:1234/api/v1',

        // Initialization
        init() {
            this.fetchCustomers();
            // Auto-clear messages after 5 seconds
            setInterval(() => {
                if (this.successMessage) {
                    setTimeout(() => this.successMessage = '', 5000);
                }
                if (this.errorMessage) {
                    setTimeout(() => this.errorMessage = '', 5000);
                }
            }, 100);
        },

        // Fetch all customers
        async fetchCustomers() {
            this.loading = true;
            try {
                const response = await fetch(`${this.API_BASE_URL}/customers`);
                if (response.ok) {
                    this.customers = await response.json();
                } else {
                    this.errorMessage = 'Failed to fetch customers';
                }
            } catch (error) {
                this.errorMessage = 'Error: ' + error.message;
                console.error('Fetch error:', error);
            } finally {
                this.loading = false;
            }
        },

        // Open create modal
        openCreateModal() {
            this.isEditing = false;
            this.resetForm();
            this.showModal = true;
        },

        // Edit customer
        editCustomer(customer) {
            this.isEditing = true;
            this.form = { ...customer };
            this.resetErrors();
            this.showModal = true;
        },

        // Close modal
        closeModal() {
            this.showModal = false;
            this.resetForm();
            this.resetErrors();
        },

        // Reset form
        resetForm() {
            this.form = {
                id: null,
                firstName: '',
                lastName: '',
                age: '',
                gender: '',
                mobileNumber: '',
                email: ''
            };
            this.formError = '';
        },

        // Reset errors
        resetErrors() {
            this.errors = {
                firstName: '',
                lastName: '',
                age: '',
                gender: '',
                mobileNumber: '',
                email: ''
            };
        },

        // Validate form
        validateForm() {
            this.resetErrors();
            let isValid = true;

            if (!this.form.firstName || this.form.firstName.length < 2) {
                this.errors.firstName = 'First name must be at least 2 characters';
                isValid = false;
            }

            if (!this.form.lastName || this.form.lastName.length < 2) {
                this.errors.lastName = 'Last name must be at least 2 characters';
                isValid = false;
            }

            if (!this.form.age || this.form.age < 18 || this.form.age > 58) {
                this.errors.age = 'Age must be between 18 and 58';
                isValid = false;
            }

            if (!this.form.gender) {
                this.errors.gender = 'Please select a gender';
                isValid = false;
            }

            if (!this.form.mobileNumber || !/^[0-9]{10}$/.test(this.form.mobileNumber)) {
                this.errors.mobileNumber = 'Mobile number must be exactly 10 digits';
                isValid = false;
            }

            if (!this.form.email || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(this.form.email)) {
                this.errors.email = 'Please enter a valid email';
                isValid = false;
            }

            return isValid;
        },

        // Submit form
        async submitForm() {
            if (!this.validateForm()) {
                return;
            }

            this.formSubmitting = true;
            this.formError = '';

            try {
                const url = this.isEditing
                    ? `${this.API_BASE_URL}/customers/${this.form.id}`
                    : `${this.API_BASE_URL}/customers`;

                const method = this.isEditing ? 'PUT' : 'POST';

                const response = await fetch(url, {
                    method: method,
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        firstName: this.form.firstName,
                        lastName: this.form.lastName,
                        age: parseInt(this.form.age),
                        gender: this.form.gender,
                        mobileNumber: this.form.mobileNumber,
                        email: this.form.email
                    })
                });

                const data = await response.json();

                if (response.ok) {
                    this.successMessage = this.isEditing
                        ? 'Customer updated successfully!'
                        : 'Customer created successfully!';
                    this.closeModal();
                    this.fetchCustomers();
                } else {
                    // Handle API error responses
                    if (data.errors) {
                        const errorMessages = Object.entries(data.errors)
                            .map(([field, message]) => `${field}: ${message}`)
                            .join('\n');
                        this.formError = errorMessages;
                    } else {
                        this.formError = data.message || 'Operation failed';
                    }
                }
            } catch (error) {
                this.formError = 'Error: ' + error.message;
                console.error('Submit error:', error);
            } finally {
                this.formSubmitting = false;
            }
        },

        // Delete customer
        async deleteCustomer(id) {
            if (!confirm('Are you sure you want to delete this customer?')) {
                return;
            }

            try {
                const response = await fetch(`${this.API_BASE_URL}/customers/${id}`, {
                    method: 'DELETE'
                });

                if (response.ok) {
                    this.successMessage = 'Customer deleted successfully!';
                    this.fetchCustomers();
                } else {
                    const data = await response.json();
                    this.errorMessage = data.message || 'Failed to delete customer';
                }
            } catch (error) {
                this.errorMessage = 'Error: ' + error.message;
                console.error('Delete error:', error);
            }
        }
    };
}
