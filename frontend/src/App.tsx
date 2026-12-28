import { useEffect, useState } from 'react'

type TicketEvent = {
    id: number
    name: string
    totalTickets: number
    ticketsLeft: number
}

export default function App() {
    const [event, setEvent] = useState<TicketEvent | null>(null)
    const [error, setError] = useState<string | null>(null)

    useEffect(() => {
        fetch('/api/events/1')
            .then((res) => {
                if (!res.ok) throw new Error(`HTTP ${res.status}`)
                return res.json()
            })
            .then(setEvent)
            .catch((e) => setError(e.message))
    }, [])

    if (error) return <p className="p-8 text-red-600">Could not load event: {error}</p>
    if (!event) return <p className="p-8">Loading…</p>

    return (
        <main className="mx-auto max-w-xl p-8">
            <h1 className="text-2xl font-medium">{event.name}</h1>
            <p className="mt-2 text-gray-600">
                {event.ticketsLeft} of {event.totalTickets} tickets left
            </p>
        </main>
    )
}