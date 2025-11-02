export function sortRecipes(list, order) {
  return list.slice().sort((a,b) => {
    const aa = a.cookTimeMinutes || 0;
    const bb = b.cookTimeMinutes || 0;
    return order === 'asc' ? aa - bb : bb - aa;
  });
}

export function uniqueTags(list) {
  const set = new Set();
  (list || []).forEach(r => (r.tags || []).forEach(t => set.add(t)));
  return [...set].sort();
}
