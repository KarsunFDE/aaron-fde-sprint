const API_URL = import.meta.env.VITE_API_URL ?? 'http://localhost:8080'

export interface Card {
  id: string
  name: string
  manaCost: string | null
  cmc: number | null
  typeLine: string | null
  oracleText: string | null
  colorIdentity: string | null
  legalityCommander: string
  imageUri: string | null
}

export interface DeckCardEntry {
  card: Card
  quantity: number
  commander: boolean
}

export interface DeckSummary {
  id: number
  title: string
  description: string | null
  cardCount: number
}

export interface DeckDetail {
  id: number
  title: string
  description: string | null
  owner: { id: number; username: string }
  cards: DeckCardEntry[]
}

export interface CardSearchResult {
  cards: Card[]
  page: number
  totalMatches: number
}

export async function getDecks(): Promise<DeckSummary[]> {
  const res = await fetch(`${API_URL}/api/decks`)
  if (!res.ok) throw new Error(`Failed to load decks (${res.status})`)
  return res.json()
}

export async function getDeck(id: string): Promise<DeckDetail> {
  const res = await fetch(`${API_URL}/api/decks/${id}`)
  if (!res.ok) throw new Error(`Failed to load deck (${res.status})`)
  return res.json()
}

export async function createDeck(title: string, description: string): Promise<DeckDetail> {
  const res = await fetch(`${API_URL}/api/decks`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ title, description }),
  })
  if (!res.ok) throw new Error(`Failed to create deck (${res.status})`)
  return res.json()
}

export async function searchCards(query: string, page: number): Promise<CardSearchResult> {
  const res = await fetch(`${API_URL}/api/cards?query=${encodeURIComponent(query)}&page=${page}`)
  if (!res.ok) throw new Error(`Failed to search cards (${res.status})`)
  return res.json()
}

export async function addCardToDeck(deckId: number, cardId: string): Promise<DeckCardEntry> {
  const res = await fetch(`${API_URL}/api/decks/${deckId}/cards`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ cardId }),
  })
  if (!res.ok) {
    const body = await res.json().catch(() => null)
    throw new Error(body?.message ?? `Failed to add card (${res.status})`)
  }
  return res.json()
}

export async function removeCardFromDeck(deckId: number, cardId: string): Promise<DeckCardEntry | null> {
  const res = await fetch(`${API_URL}/api/decks/${deckId}/cards/${cardId}`, { method: 'DELETE' })
  if (!res.ok) {
    const body = await res.json().catch(() => null)
    throw new Error(body?.message ?? `Failed to remove card (${res.status})`)
  }
  if (res.status === 204) return null
  return res.json()
}

export async function deleteDeck(deckId: number): Promise<void> {
  const res = await fetch(`${API_URL}/api/decks/${deckId}`, { method: 'DELETE' })
  if (!res.ok) {
    const body = await res.json().catch(() => null)
    throw new Error(body?.message ?? `Failed to delete deck (${res.status})`)
  }
}

export async function setCommander(deckId: number, cardId: string): Promise<DeckCardEntry> {
  const res = await fetch(`${API_URL}/api/decks/${deckId}/cards/${cardId}/commander`, { method: 'PUT' })
  if (!res.ok) {
    const body = await res.json().catch(() => null)
    throw new Error(body?.message ?? `Failed to set commander (${res.status})`)
  }
  return res.json()
}

export async function clearCommander(deckId: number, cardId: string): Promise<DeckCardEntry> {
  const res = await fetch(`${API_URL}/api/decks/${deckId}/cards/${cardId}/commander`, { method: 'DELETE' })
  if (!res.ok) {
    const body = await res.json().catch(() => null)
    throw new Error(body?.message ?? `Failed to unset commander (${res.status})`)
  }
  return res.json()
}
