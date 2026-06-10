import React from 'react';

const FilterBar = ({ selected, onChange, mode, onToggleMode }) => {
  const categories = ['All', 'Workshop', 'Seminar', 'Hackathon'];

  return (
    <div className="filter-bar">
      <div className="category-group">
        {categories.map((category) => (
          <button
            key={category}
            className={`filter-btn ${selected === category ? 'active' : ''}`}
            onClick={() => onChange(category)}
          >
            {category}
          </button>
        ))}
      </div>
      
      <div className="mode-toggle-container">
        <span className="mode-indicator-label">Filtering Mode:</span>
        <button 
          className={`mode-toggle-btn ${mode === 'server' ? 'server-mode' : 'client-mode'}`}
          onClick={onToggleMode}
          title={`Switch to ${mode === 'client' ? 'Server' : 'Client'} Filtering`}
        >
          <span className="toggle-slider"></span>
          <span className="toggle-text">
            {mode === 'client' ? 'Client Filter' : 'Server Filter'}
          </span>
        </button>
      </div>
    </div>
  );
};

export default FilterBar;
