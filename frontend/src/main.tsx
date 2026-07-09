import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { BrowserRouter, Route, Routes } from 'react-router-dom'
import './index.css'
import App from './App.tsx'
import DeckList from './pages/DeckList.tsx'
import DeckDetail from './pages/DeckDetail.tsx'
import NewDeck from './pages/NewDeck.tsx'

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <BrowserRouter>
      <Routes>
        <Route element={<App />}>
          <Route index element={<DeckList />} />
          <Route path="decks/new" element={<NewDeck />} />
          <Route path="decks/:id" element={<DeckDetail />} />
        </Route>
      </Routes>
    </BrowserRouter>
  </StrictMode>,
)
