export interface HealthResponse {
  status: 'UP' | 'DOWN';
  database: 'UP' | 'DOWN';
  timestamp: string; // ISO-8601, UTC
}
