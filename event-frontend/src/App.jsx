import React, { useState, useEffect } from 'react';
import FilterBar from './components/FilterBar';
import EventList from './components/EventList';
import { fetchAllEvents, fetchFilteredEvents } from './api/eventApi';
import './App.css';

function App() {
  const [allEvents, setAllEvents] = useState([]);
  const [displayedEvents, setDisplayedEvents] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState('All');
  const [filterMode, setFilterMode] = useState('client'); // 'client' or 'server'
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  // Initial load
  useEffect(() => {
    const initFetch = async () => {
      try {
        setLoading(true);
        const data = await fetchAllEvents();
        setAllEvents(data);
        setDisplayedEvents(data);
        setError(null);
      } catch (err) {
        console.error('Error fetching events on load:', err);
        setError('Failed to fetch events from backend. Ensure the server is running.');
      } finally {
        setLoading(false);
      }
    };
    initFetch();
  }, []);

  // Filter effect when category or mode changes
  useEffect(() => {
    if (allEvents.length === 0 && loading) return;

    const filterEvents = async () => {
      if (filterMode === 'client') {
        if (selectedCategory === 'All') {
          setDisplayedEvents(allEvents);
        } else {
          const filtered = allEvents.filter(
            (event) => event.category === selectedCategory
          );
          setDisplayedEvents(filtered);
        }
      } else {
        try {
          setLoading(true);
          let data;
          if (selectedCategory === 'All') {
            data = await fetchAllEvents();
          } else {
            data = await fetchFilteredEvents(selectedCategory);
          }
          setDisplayedEvents(data);
          setError(null);
        } catch (err) {
          console.error('Error filtering events on server:', err);
          setError('Failed to filter events from backend.');
        } finally {
          setLoading(false);
        }
      }
    };

    filterEvents();
  }, [selectedCategory, filterMode, allEvents]);

  const handleToggleMode = () => {
    setFilterMode((prev) => (prev === 'client' ? 'server' : 'client'));
  };

  return (
    <div className="app">
      <header className="app-header">
        <h1>Event Management Dashboard</h1>
        <div className="mode-banner-container">
          <p className={`mode-label ${filterMode}-mode-label`}>
            {filterMode === 'client' ? (
              <>
                <span className="dot dot-client">🔵</span> Client-side filtering active (instant in-memory logic)
              </>
            ) : (
              <>
                <span className="dot dot-server">🟢</span> Server-side filtering active (fetches from Spring Boot endpoint)
              </>
            )}
          </p>
        </div>
      </header>

      {error && (
        <div className="error-banner">
          <svg className="error-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" />
          </svg>
          <span>{error}</span>
          <button className="retry-btn" onClick={() => window.location.reload()}>Retry</button>
        </div>
      )}

      <main className="app-main">
        <FilterBar
          selected={selectedCategory}
          onChange={setSelectedCategory}
          mode={filterMode}
          onToggleMode={handleToggleMode}
        />
        <EventList events={displayedEvents} loading={loading} />
      </main>
      
      <footer className="app-footer">
        <p>Event Management Dashboard © 2026. Made with Spring Boot, React, and MongoDB.</p>
      </footer>
    </div>
  );
}

export default App;
