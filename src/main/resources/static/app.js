/* JavaSber stand — frontend logic */

const $  = (sel, ctx = document) => ctx.querySelector(sel);
const $$ = (sel, ctx = document) => Array.from(ctx.querySelectorAll(sel));

const state = {
  labs: [],
  byId: new Map(),
  currentId: null,
};

const ui = {
  statusDot:  $('#status-dot'),
  statusText: $('#status-text'),
  taskCount:  $('#task-count'),
  labsRoot:   $('#labs'),
  counter:    $('[data-counter]'),
  drawer:     $('#drawer'),
  scrim:      $('#scrim'),
  dLab:       $('#d-lab'),
  dCat:       $('#d-cat'),
  dTitle:     $('#d-title'),
  dDesc:      $('#d-desc'),
  dId:        $('#d-id'),
  dStdin:     $('#d-stdin'),
  dHint:      $('#d-hint'),
  dHintText:  $('#d-hint .hint__text'),
  dOut:       $('#d-out'),
  dMeta:      $('#d-meta'),
  dRun:       $('#d-run'),
  dClear:     $('#d-clear'),
  dClose:     $('#d-close'),
  report:     $('#report'),
  rLab:       $('#r-lab'),
  rBody:      $('#r-body'),
  rClose:     $('#r-close'),
};

const CAT_LABEL = {
  examples: 'примеры',
  tasks:    'задания',
  timus:    'timus',
};

function setStatus(state, text) {
  ui.statusDot.dataset.state = state;
  if (text) ui.statusText.textContent = text;
}

function renderLabs(labs) {
  ui.labsRoot.innerHTML = '';
  labs.forEach((lab, idx) => {
    const total = lab.items.length;
    const groups = { examples: [], tasks: [], timus: [] };
    lab.items.forEach(it => (groups[it.category] || []).push(it));

    const card = document.createElement('article');
    card.className = 'lab';
    card.dataset.lab = lab.lab;
    card.innerHTML = `
      <header class="lab__head">
        <span class="lab__num">${String(idx + 1).padStart(2, '0')} //</span>
        <h2 class="lab__title">
          ${lab.title}
          <span class="lab__sub">${lab.subtitle}</span>
        </h2>
        <button class="lab__report" data-lab="${lab.lab}" title="открыть отчёт по этой лабораторной">отчёт ↗</button>
        <span class="lab__count">${total} заданий</span>
        <span class="lab__caret">›</span>
      </header>
      <div class="lab__body">
        <div class="lab__inner">
          ${renderCol('examples', groups.examples)}
          ${renderCol('tasks',    groups.tasks)}
          ${renderCol('timus',    groups.timus)}
        </div>
      </div>
    `;
    ui.labsRoot.appendChild(card);

    const reportBtn = card.querySelector('.lab__report');
    reportBtn.addEventListener('click', (e) => {
      e.stopPropagation();
      openReport(lab.lab, lab.title);
    });

    card.querySelector('.lab__head').addEventListener('click', (e) => {
      if (e.target.closest('.lab__report')) return;
      card.classList.toggle('open');
    });

    $$('.task', card).forEach(el => {
      el.addEventListener('click', () => openDrawer(el.dataset.id));
    });
  });
}

function renderCol(category, items) {
  if (!items || items.length === 0) {
    return `
      <div class="col">
        <div class="col__head">${CAT_LABEL[category]}</div>
        <div class="col__empty">— нет —</div>
      </div>`;
  }
  return `
    <div class="col">
      <div class="col__head">${CAT_LABEL[category]} · ${items.length}</div>
      <div class="col__list">
        ${items.map((it, i) => `
          <div class="task" data-id="${it.id}">
            <span class="task__num">${String(i + 1).padStart(2, '0')}</span>
            <span class="task__name">${escapeHtml(it.label)}</span>
            <span class="task__arr">→</span>
          </div>
        `).join('')}
      </div>
    </div>`;
}

function escapeHtml(s) {
  return s.replace(/[&<>"']/g, c => ({
    '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;',
  }[c]));
}

/* ─────────── counters / hero */
function animateCounter(target, value) {
  let from = 0;
  const dur = 900;
  const start = performance.now();
  const tick = (now) => {
    const t = Math.min(1, (now - start) / dur);
    const e = 1 - Math.pow(1 - t, 3); // easeOutCubic
    const v = Math.round(from + (value - from) * e);
    target.textContent = String(v).padStart(2, '0');
    if (t < 1) requestAnimationFrame(tick);
  };
  requestAnimationFrame(tick);
}

/* ─────────── drawer */
function openDrawer(id) {
  const item = state.byId.get(id);
  if (!item) return;
  state.currentId = id;

  ui.dLab.textContent   = item.lab;
  ui.dCat.textContent   = CAT_LABEL[item.category] || item.category;
  ui.dTitle.textContent = item.label;
  ui.dDesc.textContent  = item.description || '';
  ui.dId.textContent    = id;
  ui.dStdin.value       = '';
  ui.dOut.innerHTML     = '<span class="placeholder">нет вывода</span>';
  ui.dMeta.textContent  = '—';
  ui.dMeta.removeAttribute('data-state');

  if (item.inputHint && item.inputHint.trim()) {
    ui.dHintText.textContent = item.inputHint;
    ui.dHint.classList.remove('hint--none');
    ui.dStdin.placeholder = 'данные построчно (см. подсказку выше)';
  } else {
    ui.dHintText.textContent = 'ввод не требуется — это задание не читает stdin';
    ui.dHint.classList.add('hint--none');
    ui.dStdin.placeholder = 'для этого задания stdin можно оставить пустым';
  }

  ui.drawer.classList.add('open');
  ui.scrim.classList.add('show');
  ui.drawer.setAttribute('aria-hidden', 'false');
  setTimeout(() => ui.dStdin.focus(), 250);
}

/* ─────────── report reader */
async function openReport(lab, labTitle) {
  ui.rLab.textContent = labTitle || lab;
  ui.rBody.innerHTML = '<div class="report__loading">загрузка отчёта…</div>';
  ui.report.classList.add('open');
  ui.scrim.classList.add('show');
  ui.report.setAttribute('aria-hidden', 'false');
  setStatus('loading', 'отчёт');
  try {
    const r = await fetch('/api/report/' + encodeURIComponent(lab));
    const data = await r.json();
    if (!data.ok) {
      ui.rBody.innerHTML = '<p style="color:#ff6b6b">' + (data.error || 'Не удалось загрузить отчёт') + '</p>';
      setStatus('err', 'отчёт');
      return;
    }
    ui.rBody.innerHTML = data.html;
    ui.rBody.scrollTop = 0;
    setStatus('ok', 'отчёт');
  } catch (e) {
    ui.rBody.innerHTML = '<p style="color:#ff6b6b">Ошибка сети: ' + e.message + '</p>';
    setStatus('err', 'сеть');
  }
}

function closeReport() {
  ui.report.classList.remove('open');
  if (!ui.drawer.classList.contains('open')) ui.scrim.classList.remove('show');
  ui.report.setAttribute('aria-hidden', 'true');
}

function closeDrawer() {
  ui.drawer.classList.remove('open');
  if (!ui.report.classList.contains('open')) ui.scrim.classList.remove('show');
  ui.drawer.setAttribute('aria-hidden', 'true');
  state.currentId = null;
}

async function runCurrent() {
  if (!state.currentId) return;
  ui.dRun.disabled = true;
  ui.dRun.querySelector('.btn__label').textContent = 'запуск…';
  ui.dOut.innerHTML = '<span class="placeholder">выполнение…</span>';
  ui.dMeta.textContent = '…';
  ui.dMeta.removeAttribute('data-state');
  setStatus('loading', 'выполнение');

  const started = performance.now();
  try {
    const r = await fetch('/api/run', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ id: state.currentId, stdin: ui.dStdin.value }),
    });
    const data = await r.json();
    typeOutput(data.output || '(пусто)');
    const taken = Math.max(1, Math.round(performance.now() - started));
    ui.dMeta.textContent = (data.ok ? 'ok' : (data.timedOut ? 'timeout' : 'err')) +
                           ' · ' + (data.durationMs ?? taken) + ' мс';
    ui.dMeta.dataset.state = data.ok ? 'ok' : 'err';
    setStatus(data.ok ? 'ok' : 'err', data.ok ? 'ok' : (data.timedOut ? 'таймаут' : 'ошибка'));
  } catch (e) {
    ui.dOut.textContent = 'Ошибка сети: ' + e.message;
    ui.dMeta.textContent = 'net err';
    ui.dMeta.dataset.state = 'err';
    setStatus('err', 'сеть');
  } finally {
    ui.dRun.disabled = false;
    ui.dRun.querySelector('.btn__label').textContent = 'запустить';
  }
}

let typeToken = 0;
function typeOutput(text) {
  const myToken = ++typeToken;
  ui.dOut.textContent = '';
  if (!text) { ui.dOut.innerHTML = '<span class="placeholder">пустой вывод</span>'; return; }
  if (text.length > 4000) { ui.dOut.textContent = text; return; }
  let i = 0;
  const step = Math.max(1, Math.floor(text.length / 220));
  const draw = () => {
    if (myToken !== typeToken) return;
    i = Math.min(text.length, i + step);
    ui.dOut.textContent = text.slice(0, i);
    if (i < text.length) requestAnimationFrame(draw);
  };
  requestAnimationFrame(draw);
}

/* ─────────── bootstrap */
async function load() {
  setStatus('loading', 'загрузка');
  try {
    const r = await fetch('/api/tasks');
    const data = await r.json();
    state.labs = data.labs || [];
    state.byId.clear();
    let total = 0;
    state.labs.forEach(l => l.items.forEach(it => {
      state.byId.set(it.id, { ...it, lab: l.lab });
      total++;
    }));
    renderLabs(state.labs);
    ui.taskCount.textContent = total + ' задач';
    animateCounter(ui.counter, state.labs.length);
    setStatus('idle', 'готов');
  } catch (e) {
    setStatus('err', 'не удалось загрузить');
    ui.labsRoot.innerHTML = '<p style="color:#ff6b6b;font-family:var(--mono)">Ошибка: ' + e.message + '</p>';
  }
}

ui.dRun.addEventListener('click', runCurrent);
ui.dClear.addEventListener('click', () => {
  ui.dStdin.value = '';
  ui.dOut.innerHTML = '<span class="placeholder">нет вывода</span>';
  ui.dMeta.textContent = '—';
  ui.dMeta.removeAttribute('data-state');
  setStatus('idle', 'готов');
  ui.dStdin.focus();
});
ui.dClose.addEventListener('click', closeDrawer);
ui.rClose.addEventListener('click', closeReport);
ui.scrim.addEventListener('click', () => {
  closeReport();
  closeDrawer();
});
document.addEventListener('keydown', e => {
  if (e.key === 'Escape') { closeReport(); closeDrawer(); }
  if ((e.ctrlKey || e.metaKey) && e.key === 'Enter' && state.currentId) runCurrent();
});

load();
