import { useEffect, useState, type FormEvent } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import {
  addCardToDeck,
  clearCommander,
  deleteDeck,
  getDeck,
  removeCardFromDeck,
  searchCards,
  setCommander,
  type Card,
  type DeckDetail as DeckData,
} from '../api'

function isBasicLand(card: Card): boolean {
  return card.typeLine?.includes('Basic Land') ?? false
}

function isLegendaryCreature(card: Card): boolean {
  return card.typeLine?.includes('Legendary Creature') ?? false
}

export default function DeckDetail() {
  const { id } = useParams()
  const navigate = useNavigate()
  const [deck, setDeck] = useState<DeckData | null>(null)
  const [error, setError] = useState<string | null>(null)
  const [query, setQuery] = useState('')
  const [results, setResults] = useState<Card[]>([])
  const [addError, setAddError] = useState<string | null>(null)
  const [selectedCard, setSelectedCard] = useState<Card | null>(null)

  useEffect(() => {
    if (!id) return
    getDeck(id)
      .then(setDeck)
      .catch((e) => setError(e instanceof Error ? e.message : 'Failed to load deck'))
  }, [id])

  async function handleSearch(e: FormEvent) {
    e.preventDefault()
    setAddError(null)
    try {
      const result = await searchCards(query, 1)
      setResults(result.cards)
    } catch (err) {
      setAddError(err instanceof Error ? err.message : 'Search failed')
    }
  }

  async function handleAdd(card: Card) {
    if (!deck) return
    setAddError(null)
    try {
      const entry = await addCardToDeck(deck.id, card.id)
      setDeck((prev) => {
        if (!prev) return prev
        const existing = prev.cards.find((c) => c.card.id === card.id)
        const cards = existing
          ? prev.cards.map((c) => (c.card.id === card.id ? entry : c))
          : [...prev.cards, entry]
        return { ...prev, cards }
      })
    } catch (err) {
      setAddError(err instanceof Error ? err.message : 'Add failed')
    }
  }

  async function handleRemove(cardId: string) {
    if (!deck) return
    setAddError(null)
    try {
      const updated = await removeCardFromDeck(deck.id, cardId)
      setDeck((prev) => {
        if (!prev) return prev
        const cards = updated
          ? prev.cards.map((c) => (c.card.id === cardId ? updated : c))
          : prev.cards.filter((c) => c.card.id !== cardId)
        return { ...prev, cards }
      })
      setSelectedCard((prev) => (prev && prev.id === cardId && !updated ? null : prev))
    } catch (err) {
      setAddError(err instanceof Error ? err.message : 'Remove failed')
    }
  }

  async function handleSetCommander(cardId: string) {
    if (!deck) return
    setAddError(null)
    try {
      await setCommander(deck.id, cardId)
      setDeck((prev) => {
        if (!prev) return prev
        const cards = prev.cards.map((c) => ({ ...c, commander: c.card.id === cardId }))
        return { ...prev, cards }
      })
    } catch (err) {
      setAddError(err instanceof Error ? err.message : 'Failed to set commander')
    }
  }

  async function handleClearCommander(cardId: string) {
    if (!deck) return
    setAddError(null)
    try {
      await clearCommander(deck.id, cardId)
      setDeck((prev) => {
        if (!prev) return prev
        const cards = prev.cards.map((c) => (c.card.id === cardId ? { ...c, commander: false } : c))
        return { ...prev, cards }
      })
    } catch (err) {
      setAddError(err instanceof Error ? err.message : 'Failed to unset commander')
    }
  }

  async function handleDeleteDeck() {
    if (!deck) return
    try {
      await deleteDeck(deck.id)
      navigate('/')
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to delete deck')
    }
  }

  if (error) return <p className="error">{error}</p>
  if (!deck) return <p>Loading…</p>

  const totalCards = deck.cards.reduce((n, c) => n + c.quantity, 0)

  return (
    <div className="deck-layout">
      <section className="deck-main">
        <div className="deck-header">
          <h1>{deck.title}</h1>
          <button onClick={handleDeleteDeck}>Delete Deck</button>
        </div>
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
              <th></th>
            </tr>
          </thead>
          <tbody>
            {deck.cards.map((entry) => (
              <tr
                key={entry.card.id}
                className="card-row"
                onClick={() => setSelectedCard(entry.card)}
              >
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
                <td>
                  <button
                    onClick={(e) => {
                      e.stopPropagation()
                      handleRemove(entry.card.id)
                    }}
                  >
                    −
                  </button>
                  {isLegendaryCreature(entry.card) &&
                    (entry.commander ? (
                      <button
                        onClick={(e) => {
                          e.stopPropagation()
                          handleClearCommander(entry.card.id)
                        }}
                      >
                        Unset ★
                      </button>
                    ) : (
                      <button
                        onClick={(e) => {
                          e.stopPropagation()
                          handleSetCommander(entry.card.id)
                        }}
                      >
                        Set ★
                      </button>
                    ))}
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
          {results.map((card) => {
            const inDeck = deck.cards.find((c) => c.card.id === card.id)
            const blocked = !!inDeck && !isBasicLand(card)
            return (
              <li key={card.id} className="card-row" onClick={() => setSelectedCard(card)}>
                <span>
                  {card.name} <em className="muted">{card.typeLine}</em>
                  {inDeck && <span className="muted"> — in deck ×{inDeck.quantity}</span>}
                </span>
                <button
                  disabled={blocked}
                  title={blocked ? 'Already in deck — Commander is singleton' : undefined}
                  onClick={(e) => {
                    e.stopPropagation()
                    handleAdd(card)
                  }}
                >
                  Add
                </button>
              </li>
            )
          })}
        </ul>
      </section>

      <aside className="card-sidebar">
        {selectedCard ? (
          <>
            <h2>{selectedCard.name}</h2>
            <p className="muted">{selectedCard.typeLine}</p>
            <p>{selectedCard.manaCost}</p>
            <p>{selectedCard.oracleText}</p>
          </>
        ) : (
          <p className="muted">Click a card to see details.</p>
        )}
      </aside>
    </div>
  )
}
