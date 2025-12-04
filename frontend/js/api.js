// API Configuration
const API_BASE = {
    USER: 'http://localhost:8086/api',
    COURS: 'http://localhost:8087/api',
    INSCRIPTION: 'http://localhost:8088/api'
};

// API Functions
const api = {
    // Authentication
    async login(type, email, password) {
        try {
            const endpoint = type === 'student' ? '/students/login' : '/professors/login';
            console.log('Login attempt:', { type, email, endpoint: `${API_BASE.USER}${endpoint}` });

            const response = await fetch(`${API_BASE.USER}${endpoint}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'Accept': 'application/json'
                },
                body: JSON.stringify({ email, password })
            });

            console.log('Login response status:', response.status);

            if (!response.ok) {
                const errorText = await response.text();
                console.error('Login error:', errorText);
                throw new Error(`Connexion échouée: ${response.status}`);
            }

            const data = await response.json();
            console.log('Login successful:', data);
            return data;
        } catch (error) {
            console.error('Login fetch error:', error);
            if (error.message.includes('Failed to fetch')) {
                throw new Error('Impossible de se connecter au serveur. Vérifiez que le service User-service est démarré sur le port 8086.');
            }
            throw error;
        }
    },

    async signup(type, data) {
        try {
            const endpoint = type === 'student' ? '/students' : '/professors';
            console.log('Signup attempt:', { type, endpoint: `${API_BASE.USER}${endpoint}`, data });

            const response = await fetch(`${API_BASE.USER}${endpoint}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'Accept': 'application/json'
                },
                body: JSON.stringify(data)
            });

            console.log('Signup response status:', response.status);

            if (!response.ok) {
                const errorText = await response.text();
                console.error('Signup error:', errorText);
                throw new Error(`Inscription échouée: ${response.status}`);
            }

            const result = await response.json();
            console.log('Signup successful:', result);
            return result;
        } catch (error) {
            console.error('Signup fetch error:', error);
            if (error.message.includes('Failed to fetch')) {
                throw new Error('Impossible de se connecter au serveur. Vérifiez que le service User-service est démarré sur le port 8086.');
            }
            throw error;
        }
    },

    // Courses
    async getAllCourses() {
        try {
            const response = await fetch(`${API_BASE.COURS}/cours`);
            if (!response.ok) throw new Error('Failed to fetch courses');
            return response.json();
        } catch (error) {
            console.error('Get courses error:', error);
            if (error.message.includes('Failed to fetch')) {
                throw new Error('Impossible de charger les cours. Vérifiez que le service Cours-service est démarré sur le port 8087.');
            }
            throw error;
        }
    },

    async getCourseById(id) {
        try {
            const response = await fetch(`${API_BASE.COURS}/cours/${id}`);
            if (!response.ok) throw new Error('Failed to fetch course');
            return response.json();
        } catch (error) {
            console.error('Get course error:', error);
            throw error;
        }
    },

    async getTeacherCourses(professorId) {
        try {
            const response = await fetch(`${API_BASE.COURS}/cours/professeur/${professorId}`);
            if (!response.ok) throw new Error('Failed to fetch teacher courses');
            return response.json();
        } catch (error) {
            console.error('Get teacher courses error:', error);
            return []; // Return empty array if fails
        }
    },

    async createCourse(courseData) {
        try {
            const response = await fetch(`${API_BASE.COURS}/cours`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(courseData)
            });
            if (!response.ok) throw new Error('Failed to create course');
            return response.json();
        } catch (error) {
            console.error('Create course error:', error);
            throw error;
        }
    },

    async updateCourse(id, courseData) {
        try {
            const response = await fetch(`${API_BASE.COURS}/cours/${id}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(courseData)
            });
            if (!response.ok) throw new Error('Failed to update course');
            return response.json();
        } catch (error) {
            console.error('Update course error:', error);
            throw error;
        }
    },

    async deleteCourse(id) {
        try {
            const response = await fetch(`${API_BASE.COURS}/cours/${id}`, {
                method: 'DELETE'
            });
            if (!response.ok) throw new Error('Failed to delete course');
        } catch (error) {
            console.error('Delete course error:', error);
            throw error;
        }
    },

    // Inscriptions
    async getStudentInscriptions(studentId) {
        try {
            const response = await fetch(`${API_BASE.INSCRIPTION}/inscriptions/student/${studentId}`);
            if (!response.ok) throw new Error('Failed to fetch inscriptions');
            return response.json();
        } catch (error) {
            console.error('Get inscriptions error:', error);
            return []; // Return empty array if fails
        }
    },

    async enroll(studentId, courseId) {
        try {
            const response = await fetch(`${API_BASE.INSCRIPTION}/inscriptions`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ etudiantId: studentId, coursId: courseId })
            });
            if (!response.ok) throw new Error('Enrollment failed');
            return response.json();
        } catch (error) {
            console.error('Enroll error:', error);
            throw error;
        }
    },

    async getStudentStats(studentId) {
        try {
            const response = await fetch(`${API_BASE.USER}/students/${studentId}/stats`);
            if (!response.ok) return { total: 0, completed: 0, incomplete: 0 };
            return response.json();
        } catch (error) {
            console.error('Get stats error:', error);
            return { total: 0, completed: 0, incomplete: 0 };
        }
    }
};

// Auth Helper
const auth = {
    setUser(user, type) {
        console.log('Setting user:', { user, type });
        localStorage.setItem('user', JSON.stringify(user));
        localStorage.setItem('userType', type);
    },

    getUser() {
        const user = localStorage.getItem('user');
        return user ? JSON.parse(user) : null;
    },

    getUserType() {
        return localStorage.getItem('userType');
    },

    logout() {
        localStorage.removeItem('user');
        localStorage.removeItem('userType');
        // Check if we're in a subdirectory
        if (window.location.pathname.includes('/student/') || window.location.pathname.includes('/teacher/')) {
            window.location.href = '../login.html';
        } else {
            window.location.href = 'login.html';
        }
    },

    checkAuth() {
        if (!this.getUser()) {
            // Check if we're in a subdirectory
            if (window.location.pathname.includes('/student/') || window.location.pathname.includes('/teacher/')) {
                window.location.href = '../login.html';
            } else {
                window.location.href = 'login.html';
            }
        }
    }
};
