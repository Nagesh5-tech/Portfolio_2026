const API_BASE = import.meta.env.VITE_API_BASE_URL || '/api';

export function assetUrl(path) {
  if (!path) return path;
  if (/^https?:\/\//i.test(path)) return path;
  const clean = path.replace(/^\/+/, '');
  return `${import.meta.env.BASE_URL}${clean}`;
}

export function isStaticPagesMode() {
  return (
    !import.meta.env.VITE_API_BASE_URL &&
    typeof window !== 'undefined' &&
    window.location.hostname.endsWith('github.io')
  );
}

async function parseJsonResponse(response) {
  const data = await response.json().catch(() => null);
  if (!response.ok) {
    const error = new Error(data?.message || `Request failed with status ${response.status}`);
    error.fieldErrors = data?.fieldErrors || {};
    error.status = response.status;
    throw error;
  }
  return data;
}

export async function fetchPortfolioOverview() {
  if (isStaticPagesMode()) {
    return null;
  }
  const response = await fetch(`${API_BASE}/portfolio`);
  return parseJsonResponse(response);
}

export async function fetchProjects(category = 'ALL') {
  if (isStaticPagesMode()) {
    return null;
  }
  const query = category && category !== 'ALL' ? `?category=${encodeURIComponent(category)}` : '';
  const response = await fetch(`${API_BASE}/projects${query}`);
  return parseJsonResponse(response);
}

export async function submitContactMessage(payload) {
  const response = await fetch(`${API_BASE}/contact`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload)
  });
  return parseJsonResponse(response);
}
