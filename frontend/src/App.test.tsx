import { render, screen } from '@testing-library/react';
import { afterEach, describe, expect, it, vi } from 'vitest';
import App from './App';

function mockFetch(impl: () => Promise<Partial<Response>>) {
  vi.stubGlobal('fetch', vi.fn(impl));
}

afterEach(() => vi.unstubAllGlobals());

describe('App', () => {
  it('shows a loading state first', () => {
    mockFetch(() => new Promise(() => {}));
    render(<App />);
    expect(screen.getByRole('status')).toHaveTextContent('Checking the backend');
  });

  it('shows connected status when the backend and database are up', async () => {
    mockFetch(async () => ({
      ok: true,
      status: 200,
      json: async () => ({ status: 'UP', database: 'UP', timestamp: '2026-12-16T10:00:00Z' }),
    }));
    render(<App />);
    expect(await screen.findByText('Backend API')).toBeInTheDocument();
    expect(screen.getAllByText('Connected')).toHaveLength(2);
  });

  it('shows the database as unavailable on a 503 body', async () => {
    mockFetch(async () => ({
      ok: false,
      status: 503,
      json: async () => ({ status: 'DOWN', database: 'DOWN', timestamp: '2026-12-16T10:00:00Z' }),
    }));
    render(<App />);
    expect(await screen.findByText('Unavailable')).toBeInTheDocument();
  });

  it('shows an error when the backend cannot be reached', async () => {
    mockFetch(() => Promise.reject(new Error('Failed to fetch')));
    render(<App />);
    expect(await screen.findByRole('alert')).toHaveTextContent("Can't reach the backend");
  });
});
