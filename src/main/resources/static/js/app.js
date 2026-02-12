const API = '/api';

// ─── Auth helpers ───────────────────────────────────────────────
function getUser() {
    const raw = localStorage.getItem('user');
    return raw ? JSON.parse(raw) : null;
}

function saveUser(user) {
    localStorage.setItem('user', JSON.stringify(user));
}

function logout() {
    localStorage.removeItem('user');
    window.location.href = '/index.html';
}

// ─── API calls ──────────────────────────────────────────────────
async function apiPost(path, body) {
    const res = await fetch(API + path, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(body)
    });
    if (!res.ok) {
        const text = await res.text();
        throw new Error(text || 'Error del servidor');
    }
    return res.json();
}

async function apiGet(path) {
    const res = await fetch(API + path);
    if (!res.ok) {
        const text = await res.text();
        throw new Error(text || 'Error del servidor');
    }
    return res.json();
}

// ─── Auth API ───────────────────────────────────────────────────
async function registerUser(username, email, password, puestoActual) {
    return apiPost('/users/register', { username, email, password, puestoActual });
}

async function loginUser(email, password) {
    return apiPost('/users/login', { email, password });
}

// ─── Companies API ──────────────────────────────────────────────
async function getCompanies() {
    return apiGet('/companies');
}

async function getCompany(id) {
    return apiGet('/companies/' + id);
}

async function searchCompanies(name) {
    return apiGet('/companies/search?name=' + encodeURIComponent(name));
}

async function createCompany(name, website, industry) {
    return apiPost('/companies', { name, website, industry });
}

// ─── Reviews API ────────────────────────────────────────────────
async function getReviewsByCompany(companyId) {
    return apiGet('/reviews/company/' + companyId);
}

async function getReviewsByUser(userId) {
    return apiGet('/reviews/user/' + userId);
}

async function createReview(data) {
    return apiPost('/reviews', data);
}

// ─── Votes API ──────────────────────────────────────────────────
async function voteReview(reviewId, userId, isHelpful) {
    return apiPost('/votes/review/' + reviewId, { userId, isHelpful });
}

async function countHelpful(reviewId) {
    return apiGet('/votes/review/' + reviewId + '/count');
}

// ─── UI Helpers ─────────────────────────────────────────────────
function renderStars(rating) {
    let html = '';
    const full = Math.floor(rating);
    const half = rating % 1 >= 0.5 ? 1 : 0;
    const empty = 5 - full - half;
    for (let i = 0; i < full; i++) html += '<i class="bi bi-star-fill"></i>';
    if (half) html += '<i class="bi bi-star-half"></i>';
    for (let i = 0; i < empty; i++) html += '<i class="bi bi-star"></i>';
    return '<span class="stars">' + html + '</span>';
}

function showAlert(containerId, message, type) {
    const container = document.getElementById(containerId);
    if (!container) return;
    container.innerHTML =
        '<div class="alert alert-' + type + ' alert-dismissible fade show" role="alert">' +
        message +
        '<button type="button" class="btn-close" data-bs-dismiss="alert"></button>' +
        '</div>';
}

function updateNavbar() {
    const user = getUser();
    const navAuth = document.getElementById('navAuth');
    if (!navAuth) return;

    if (user) {
        navAuth.innerHTML =
            '<li class="nav-item"><a class="nav-link" href="/profile.html"><i class="bi bi-person-circle"></i> ' +
            escapeHtml(user.username) + '</a></li>' +
            '<li class="nav-item"><a class="nav-link" href="#" onclick="logout(); return false;">Cerrar sesi\u00f3n</a></li>';
    } else {
        navAuth.innerHTML =
            '<li class="nav-item"><a class="nav-link" href="/login.html">Iniciar sesi\u00f3n</a></li>' +
            '<li class="nav-item"><a class="btn btn-primary btn-sm ms-2" href="/register.html">Registrarse</a></li>';
    }
}

function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

// Inicializar navbar en cada pagina
document.addEventListener('DOMContentLoaded', function () {
    updateNavbar();
});
