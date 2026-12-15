interface Props {
  label: string;
  state: 'UP' | 'DOWN';
}

export function StatusRow({ label, state }: Props) {
  return (
    <div className="row">
      <span>{label}</span>
      <strong className={state === 'UP' ? 'up' : 'down'}>{state === 'UP' ? 'Connected' : 'Unavailable'}</strong>
    </div>
  );
}
