import { useState, type FormEvent } from 'react'
import { useNavigate } from 'react-router-dom'
import { createDeck } from '../api'

export default function NewDeck() {
  const [title, setTitle] = useState('')
  const [description, setDescription] = useState('')
  const [error, setError] = useState<string | null>(null)
  const navigate = useNavigate()

  async function handleSubmit(e: FormEvent) {
    e.preventDefault()
    setError(null)
    try {
      const deck = await createDeck(title, description)
      navigate(`/decks/${deck.id}`)
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Something went wrong')
    }
  }

  return (
    <section>
      <h1>New Deck</h1>
      {error && <p className="error">{error}</p>}
      <form onSubmit={handleSubmit} className="deck-form">
        <label>
          Title
          <input value={title} onChange={(e) => setTitle(e.target.value)} required />
        </label>
        <label>
          Description
          <textarea value={description} onChange={(e) => setDescription(e.target.value)} rows={3} />
        </label>
        <button type="submit">Create</button>
      </form>
    </section>
  )
}
