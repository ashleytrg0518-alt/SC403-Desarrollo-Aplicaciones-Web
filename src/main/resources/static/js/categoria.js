document.addEventListener('DOMContentLoaded', () => {
  const modal = document.getElementById('categoriaModal');
  if (!modal) return;
  modal.addEventListener('show.bs.modal', event => {
    const btn = event.relatedTarget;
    if (!btn) return;
    const id = document.getElementById('categoriaId');
    const descripcion = document.getElementById('categoriaDescripcion');
    const titulo = document.getElementById('categoriaModalTitulo');
    const header = document.getElementById('categoriaModalHeader');
    const editar = btn.dataset.modo === 'editar';
    id.value = editar ? (btn.dataset.id || '') : '';
    descripcion.value = editar ? (btn.dataset.descripcion || '') : '';
    titulo.textContent = editar ? 'Editar categoría' : 'Nueva categoría';
    header.classList.toggle('bg-warning', editar);
    header.classList.toggle('bg-info', !editar);
  });
});
