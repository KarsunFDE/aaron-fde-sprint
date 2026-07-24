import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { deleteDeck, getDecks, type DeckSummary } from '../api'

export default function DeckList() {
  const [decks, setDecks] = useState<DeckSummary[]>([])
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    getDecks()
      .then(setDecks)
      .catch((e) => setError(e instanceof Error ? e.message : 'Failed to load decks'))
  }, [])

  async function handleDelete(e: React.MouseEvent, id: number) {
    e.preventDefault()
    e.stopPropagation()
    setError(null)
    try {
      await deleteDeck(id)
      setDecks((prev) => prev.filter((d) => d.id !== id))
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to delete deck')
    }
  }

  return (
    <section>
      <h1>My Decks</h1>
      {error && <p className="error">{error}</p>}
      <ul className="deck-list">
        {decks.map((deck) => (
          <li key={deck.id}>
            <div className="deck-list-row">
              <Link to={`/decks/${deck.id}`}>
                <strong>{deck.title}</strong>
                <span className="muted">{deck.cardCount} cards</span>
              </Link>
              <button onClick={(e) => handleDelete(e, deck.id)}>Delete</button>
            </div>
            {deck.description && <p className="muted">{deck.description}</p>}
          </li>
        ))}
      </ul>
      {decks.length === 0 && !error && <p>No decks yet — create one.</p>}
    </section>
  )
}
