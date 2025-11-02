import React from 'react';

export default function RecipeCard({ recipe }) {
  return (
    <div className="card">
      <div className="card-image">
        {recipe.image ? <img src={recipe.image} alt={recipe.title} loading="lazy" /> : <div className="placeholder">No Image</div>}
      </div>
      <div className="card-body">
        <h3>{recipe.title}</h3>
        <p><strong>Cuisine:</strong> {recipe.cuisine || '—'}</p>
        <p><strong>Cook time:</strong> {recipe.cookTimeMinutes ?? '—'} min</p>
        <div className="tags">
          {(recipe.tags || []).slice(0,5).map(t => <span key={t} className="tag">{t}</span>)}
        </div>
      </div>
    </div>
  );
}
