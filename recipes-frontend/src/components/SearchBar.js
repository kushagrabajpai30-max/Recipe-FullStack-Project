import React, { useState } from 'react';

export default function SearchBar({ onSearch }) {
  const [value, setValue] = useState('');

  function handleSubmit(e) {
    e.preventDefault();
    if (value.length < 3) {
      alert('Please enter at least 3 characters to search.');
      return;
    }
    onSearch(value);
  }

  return (
    <form className="search-form" onSubmit={handleSubmit}>
      <input
        type="search"
        placeholder="Search recipes by name or cuisine..."
        value={value}
        onChange={(e) => setValue(e.target.value)}
      />
      <button type="submit" aria-label="Search">🔍</button>
    </form>
  );
}
