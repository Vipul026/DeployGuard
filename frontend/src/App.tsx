type MetricProps = { label: string; value: string; detail: string }

function Metric({ label, value, detail }: MetricProps) {
  return (
    <article className="metric">
      <span className="muted">{label}</span>
      <strong>{value}</strong>
      <small>{detail}</small>
    </article>
  )
}

export default function App() {
  return (
    <main className="shell">
      <aside className="sidebar">
        <div className="brand"><span className="brand-mark">D</span> DeployGuard</div>
        <div className="nav-label">WORKSPACE</div>
        <a className="active">Overview</a>
        <a>Projects</a>
        <a>Deployments</a>
        <a>Pipelines</a>
        <a>Environments</a>
        <div className="nav-label lower">SYSTEM</div>
        <a>Integrations</a>
        <a>Settings</a>
        <div className="sidebar-footer">PHASE 1 FOUNDATION<br /><span>Integrations not connected</span></div>
      </aside>

      <section className="content">
        <header className="topbar">
          <div><span className="muted">Workspace /</span> Overview</div>
          <div className="status"><i /> Foundation mode</div>
        </header>

        <section className="intro">
          <div>
            <p className="eyebrow">RELEASE INTELLIGENCE</p>
            <h1>Deployment overview</h1>
            <p className="muted">A clearer view of every release, from commit to production.</p>
          </div>
          <button disabled title="Available in a future phase">Connect integration <span>↗</span></button>
        </section>

        <section className="metrics">
          <Metric label="Projects" value="—" detail="No projects registered" />
          <Metric label="Deployments" value="—" detail="Awaiting deployment records" />
          <Metric label="Pipeline runs" value="—" detail="GitHub integration planned" />
          <Metric label="Release health" value="UNKNOWN" detail="No telemetry connected" />
        </section>

        <section className="panel">
          <div className="panel-heading">
            <div><h2>Deployment activity</h2><p className="muted">Recent releases across your projects</p></div>
            <span className="pill">NO DATA YET</span>
          </div>
          <div className="empty">
            <div className="empty-icon">⌁</div>
            <h3>Your release timeline starts here</h3>
            <p>Register a project and connect a CI/CD provider to begin tracking deployments.</p>
          </div>
        </section>

        <p className="disclaimer">DeployGuard is in foundation mode. No repositories, pipelines, deployments, or production systems are connected.</p>
      </section>
    </main>
  )
}
