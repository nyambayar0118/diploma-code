import { useEffect, useRef, useState } from 'react'
import { api, type PlaceSummary } from '../api'
import { MAIN_CATEGORY_COLORS } from '../places'
import { loadOpenNowChecker } from '../openingHours'

type Props = {
  category: string
  /** Зөвхөн одоо нээлттэй газрыг үлдээх (АШ08) */
  openNow: boolean
  center: () => { lat: number; lng: number }
  onSelect: (place: PlaceSummary) => void
}

function formatDistance(m?: number | null) {
  if (m == null) return ''
  return m < 1000 ? `${Math.round(m)} м` : `${(m / 1000).toFixed(1)} км`
}

// Хайлтын зайн хязгаар, газрын зургийн төвөөс (АШ08); 0 = хязгааргүй
const DISTANCES = [0, 1000, 3000, 5000]

/**
 * Газрыг нэрээр нь кирилл эсвэл латин үсгээр хайх талбар (АШ01, АШ02); бичих явцад санал болгоно.
 * Ангилал, зай, одоо нээлттэй эсэхээр шүүнэ (АШ08).
 */
export default function SearchBox({ category, openNow, center, onSelect }: Props) {
  const [query, setQuery] = useState('')
  const [maxDistance, setMaxDistance] = useState(0)
  const [results, setResults] = useState<PlaceSummary[]>([])
  const [open, setOpen] = useState(false)
  const timer = useRef<number | undefined>(undefined)

  useEffect(() => {
    window.clearTimeout(timer.current)
    const q = query.trim()
    if (q.length < 2) {
      setResults([])
      return
    }
    // Хэрэглэгч бичихээ түр зогсоотол хүлээнэ
    timer.current = window.setTimeout(() => {
      const c = center()
      const params = new URLSearchParams({ q, lat: c.lat.toFixed(5), lng: c.lng.toFixed(5) })
      if (category) params.set('category', category)
      if (maxDistance) params.set('maxDistanceM', String(maxDistance))
      // Нээлттэй эсэхийг шалгахад шүүлтүүрийн дараа ч хангалттай илэрц үлдэхээр илүү ихийг авна
      if (openNow) params.set('limit', '50')
      Promise.all([api<PlaceSummary[]>(`/api/places/search?${params}`), openNow ? loadOpenNowChecker() : null])
        .then(([r, isOpen]) => {
          setResults(isOpen ? r.filter((p) => isOpen(p.openingHours) === true).slice(0, 20) : r)
          setOpen(true)
        }).catch(() => setResults([]))
    }, 250)
    return () => window.clearTimeout(timer.current)
  }, [query, category, openNow, maxDistance, center])

  return (
    <div className="search">
      <div className="search-bar">
        <input
          type="search" placeholder="Газар хайх (кафе, музей, kino…)" value={query}
          onChange={(e) => setQuery(e.target.value)} onFocus={() => setOpen(true)}
          onKeyDown={(e) => e.key === 'Escape' && setOpen(false)}
        />
        <select className="search-dist" value={maxDistance} aria-label="Зайн хязгаар"
                onChange={(e) => setMaxDistance(Number(e.target.value))}>
          {DISTANCES.map((d) => <option key={d} value={d}>{d ? `≤ ${d / 1000} км` : 'Ямар ч зай'}</option>)}
        </select>
      </div>
      {open && query.trim().length >= 2 && (
        <ul className="search-results">
          {results.length === 0 && (
            <li className="muted">Илэрц олдсонгүй{openNow || maxDistance ? ' (шүүлтүүрийг сулруулж үзнэ үү)' : ''}</li>
          )}
          {results.map((p) => (
            <li key={p.id}>
              <button type="button" onClick={() => { setOpen(false); onSelect(p) }}>
                <span className="dot" style={{ background: MAIN_CATEGORY_COLORS[p.mainCategory] ?? '#888' }} />
                <span className="r-main">
                  <span className="r-name">{p.name}</span>
                  <span className="r-sub">{p.categoryName}</span>
                </span>
                <span className="r-dist">{formatDistance(p.distanceM)}</span>
              </button>
            </li>
          ))}
        </ul>
      )}
    </div>
  )
}
