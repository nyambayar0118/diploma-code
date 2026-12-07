// Газар сонгох шалгуурын ач холбогдлыг 1–5 оноогоор үнэлэх (ХСШ11). Санал болголтын жинг
// w_k = r_k / (r1 + r2 + r3) гэж нормчилж тооцох тул доор хувиар нь харуулна.
export type Importance = { importanceInterest: number; importanceDistance: number; importanceTime: number }

export const DEFAULT_IMPORTANCE: Importance = { importanceInterest: 5, importanceDistance: 3, importanceTime: 2 }

const CRITERIA: { key: keyof Importance; title: string; desc: string }[] = [
  { key: 'importanceInterest', title: 'Сонирхолд нийцсэн байх', desc: 'Таны дуртай төрлийн газар' },
  { key: 'importanceDistance', title: 'Ойр байх', desc: 'Байгаа газраас тань аль болох ойрхон' },
  { key: 'importanceTime', title: 'Тухайн цагт тохирох', desc: 'Жишээ нь өглөө кафе, орой ресторан' },
]

export default function ImportanceRatings({ value, onChange }: { value: Importance; onChange: (v: Importance) => void }) {
  const sum = value.importanceInterest + value.importanceDistance + value.importanceTime
  const pct = (k: keyof Importance) => Math.round((value[k] / sum) * 100)
  return (
    <div className="importance">
      {CRITERIA.map((c) => (
        <div className="s-field" key={c.key}>
          <div className="s-label">{c.title} <span className="muted">· {c.desc}</span></div>
          <div className="seg" role="radiogroup" aria-label={c.title}>
            {[1, 2, 3, 4, 5].map((n) => (
              <button type="button" key={n} role="radio" aria-checked={value[c.key] === n}
                      className={value[c.key] === n ? 'on' : ''}
                      onClick={() => onChange({ ...value, [c.key]: n })}>{n}</button>
            ))}
          </div>
        </div>
      ))}
      <p className="s-desc">
        1 — бага чухал, 5 — маш чухал. Санал болголтод: сонирхол {pct('importanceInterest')}%,
        ойр байдал {pct('importanceDistance')}%, цагийн тохирц {pct('importanceTime')}%.
      </p>
    </div>
  )
}
