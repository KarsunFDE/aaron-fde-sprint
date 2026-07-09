import { Link, Outlet } from 'react-router-dom'

export default function App() {
  return (
    <div className="app">
      <header className="topbar">
        <Link to="/" className="brand">
          Deckbuilder
        </Link>
        <nav>
          <Link to="/decks/new">New Deck</Link>
        </nav>
      </header>
      <main>
        <Outlet />
      </main>
    </div>
  )
}
