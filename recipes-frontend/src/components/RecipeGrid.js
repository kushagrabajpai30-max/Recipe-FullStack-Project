import React, { useMemo, useState } from 'react';
import RecipeCard from './RecipeCard';
import { sortRecipes, uniqueTags } from '../utils/sortFilter';

export default function RecipeGrid({ recipes }) {
  const [sortOrder, setSortOrder] = useState('none');
  const [filterTag, setFilterTag] = useState('');

  const tags = useMemo(() => uniqueTags(recipes), [recipes]);

  const processed = useMemo(() => {
    let list = Array.isArray(recipes) ? recipes.slice() : [];
    if (filterTag) {
      list = list.filter(r => (r.tags || []).includes(filterTag));
    }
    if (sortOrder === 'asc') list = sortRecipes(list, 'asc');
    if (sortOrder === 'desc') list = sortRecipes(list, 'desc');
    return list;
  }, [recipes, sortOrder, filterTag]);

  return (
    <div className="grid-wrapper">
      <div className="controls">
        <div>
          <label>Sort by cook time:</label>
          <select value={sortOrder} onChange={(e) => setSortOrder(e.target.value)}>
            <option value="none">None</option>
            <option value="asc">Ascending</option>
            <option value="desc">Descending</option>
          </select>
        </div>

        <div>
          <label>Filter by tag:</label>
          <select value={filterTag} onChange={(e) => setFilterTag(e.target.value)}>
            <option value="">All</option>
            {tags.map(tag => <option key={tag} value={tag}>{tag}</option>)}
          </select>
        </div>
      </div>

      <div className="grid">
        {processed.length === 0 ? (
          <div className="empty">No recipes found. Try a different search.</div>
        ) : (
          processed.map(r => <RecipeCard key={r.id} recipe={r} />)
        )}
      </div>
    </div>
  );
}
