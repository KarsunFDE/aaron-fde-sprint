import { useEffect, useState, type FormEvent } from 'react'
import { useParams } from 'react-router-dom'
import {
  addCardToDeck,
  getDeck,
  searchCards,
  type Card,
  type DeckDetail as DeckData,
} from '../api'

export default function DeckDetail() {
  const { id } = useParams()
  const [deck, setDeck] = useState<DeckData | null>(null)
  const [error, setError] = useState<string | null>(null)
  const [query, setQuery] = useState('')
  const [results, setResults] = useState<Card[]>([])
  const [addError, setAddError] = useState<string | null>(null)

  useEffect(() => {
    if (!id) return
    getDeck(id)
      .then(setDeck)
      .catch((e) => setError(e instanceof Error ? e.message : 'Failed to load deck'))
  }, [id])

  async function handleSearch(e: FormEvent) {
    e.preventDefault()
    const result = await searchCards(query, 1)
    setResults(result.cards)
  }

  async function handleAdd(card: Card) {
    if (!deck) return
    setAddError(null)
    try {
      const entry = await addCardToDeck(deck.id, card.id)
      const existing = deck.cards.find((c) => c.card.id === card.id)
      if (existing) {
        existing.quantity = entry.quantity
      } else {
        deck.cards.push(entry)
      }
      setDeck(deck)
    } catch (err) {
      setAddError(err instanceof Error ? err.message : 'Add failed')
    }
  }

  if (error) return <p className="error">{error}</p>
  if (!deck) return <p>Loading…</p>

  const totalCards = deck.cards.reduce((n, c) => n + c.quantity, 0)

  return (
    <section>
      <h1>{deck.title}</h1>
      {deck.description && <p className="muted">{deck.description}</p>}

      <h2>Cards ({totalCards})</h2>
      <table className="card-table">
        <thead>
          <tr>
            <th>Qty</th>
            <th>Name</th>
            <th>Type</th>
            <th>Cost</th>
            <th>Legality</th>
          </tr>
        </thead>
        <tbody>
          {deck.cards.map((entry) => (
            <tr key={entry.card.id}>
              <td>{entry.quantity}</td>
              <td>
                {entry.commander && <span className="commander-tag">★ </span>}
                {entry.card.name}
              </td>
              <td className="muted">{entry.card.typeLine}</td>
              <td>{entry.card.manaCost}</td>
              <td>
                <span className={`badge badge-${entry.card.legalityCommander}`}>
                  {entry.card.legalityCommander}
                </span>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      <h2>Add cards</h2>
      <form onSubmit={handleSearch} className="search-form">
        <input
          value={query}
          onChange={(e) => setQuery(e.target.value)}
          placeholder="Search card names…"
        />
        <button type="submit">Search</button>
      </form>
      {addError && <p className="error">{addError}</p>}
      <ul className="results">
        {results.map((card) => (
          <li key={card.id}>
            <span>
              {card.name} <em className="muted">{card.typeLine}</em>
            </span>
            <button onClick={() => handleAdd(card)}>Add</button>
          </li>
        ))}
      </ul>
    </section>
  )
}
