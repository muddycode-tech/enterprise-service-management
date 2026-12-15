import { useEffect, useState } from 'react';
import { fetchHealth } from './services/api';
import type { HealthResponse } from './types/health';
import { StatusRow } from './components/common/StatusRow';

type State =
  | { kind: 'loading' }
  | { kind: 'error'; message: string }
  | { kind: 'ready'; health: HealthResponse };

export default function App() {
  const [state, setState] = useState<State>({ kind: 'loading' });

  useEffect(() => {
    let cancelled = false;
    fetchHealth()
      .then((health) => !cancelled && setState({ kind: 'ready', health }))
      .catch((e: Error) => !cancelled && setState({ kind: 'error', message: e.message }));
    return () => {
      cancelled = true;
    };
  }, []);

  return (
    <main>
      <h1>Service Desk</h1>
      <p className="sub">System check for the ticketing platform.</p>

      {state.kind === 'loading' && <p role="status">Checking the backend…</p>}

      {state.kind === 'error' && (
        <p role="alert" className="down">
          Can't reach the backend. Start it and reload. ({state.message})
        </p>
      )}

      {state.kind === 'ready' && (
        <section aria-label="System status">
          <StatusRow label="Backend API" state="UP" />
          <StatusRow label="Database" state={state.health.database} />
          <p className="sub">Last checked {new Date(state.health.timestamp).toLocaleString()}</p>
        </section>
      )}
    </main>
  );
}
