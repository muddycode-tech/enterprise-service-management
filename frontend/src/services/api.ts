import type { HealthResponse } from '../types/health';

export async function fetchHealth(): Promise<HealthResponse> {
  const res = await fetch('/api/health', { headers: { Accept: 'application/json' } });
  // The backend answers 503 with a valid body when the database is down.
  if (!res.ok && res.status !== 503) {
    throw new Error(`Backend responded with HTTP ${res.status}`);
  }
  return (await res.json()) as HealthResponse;
}
