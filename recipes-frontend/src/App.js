import React, { useState } from 'react';
import SearchBar from './components/SearchBar';
import RecipeGrid from './components/RecipeGrid';
import './styles/App.css';

function App() {
  const [recipes, setRecipes] = useState([]);
  const [query, setQuery] = useState('');

  return (
    <div className="app">
      <header className="app-header">
        <h1>Recipe Finder</h1>
      </header>

      <main>
        <SearchBar
          onSearch={async (q) => {
            setQuery(q);
            try {
              const res = await fetch(`/api/recipes/search?q=${encodeURIComponent(q)}&size=200`);
              if (!res.ok) throw new Error('Search failed');
              const json = await res.json();
              setRecipes(json.content || []);
            } catch (e) {
              console.error(e);
              alert('Search failed. Ensure backend is running and /api/recipes/load has been executed.');
            }
          }}
        />
        <RecipeGrid recipes={recipes} />
      </main>

      <footer className="app-footer">
        <small>Built with ❤️ — client-side sort & filter demo</small>
      </footer>
    </div>
  );
}

export default App;
