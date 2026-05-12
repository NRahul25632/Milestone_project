// ═══════════════════════════════════════════════════════════════
// Smart Campus Event Management System — Main JavaScript
// ═══════════════════════════════════════════════════════════════

document.addEventListener('DOMContentLoaded', () => {

  // ── Navbar scroll effect ──────────────────────────────────────
  const navbar = document.querySelector('.navbar');
  if (navbar) {
    window.addEventListener('scroll', () => {
      navbar.classList.toggle('scrolled', window.scrollY > 20);
    });
  }

  // ── Mobile navbar toggle ──────────────────────────────────────
  const navToggle = document.getElementById('navToggle');
  const navMenu   = document.getElementById('navMenu');
  if (navToggle && navMenu) {
    navToggle.addEventListener('click', () => {
      navMenu.classList.toggle('open');
      navToggle.setAttribute('aria-expanded',
        navMenu.classList.contains('open'));
    });
    document.addEventListener('click', (e) => {
      if (!navbar.contains(e.target)) navMenu.classList.remove('open');
    });
  }

  // ── Admin sidebar toggle (mobile) ─────────────────────────────
  const sidebarToggle = document.getElementById('sidebarToggle');
  const adminSidebar  = document.getElementById('adminSidebar');
  if (sidebarToggle && adminSidebar) {
    sidebarToggle.addEventListener('click', () => {
      adminSidebar.classList.toggle('open');
    });
  }

  // ── Auto-dismiss alerts ───────────────────────────────────────
  document.querySelectorAll('.alert[data-auto-dismiss]').forEach(alert => {
    const delay = parseInt(alert.dataset.autoDismiss) || 5000;
    setTimeout(() => {
      alert.style.transition = 'opacity 0.4s ease, transform 0.4s ease';
      alert.style.opacity = '0';
      alert.style.transform = 'translateY(-10px)';
      setTimeout(() => alert.remove(), 400);
    }, delay);
  });

  // ── Alert close buttons ───────────────────────────────────────
  document.querySelectorAll('.alert-close').forEach(btn => {
    btn.addEventListener('click', () => {
      const alert = btn.closest('.alert');
      if (alert) {
        alert.style.opacity = '0';
        setTimeout(() => alert.remove(), 300);
      }
    });
  });

  // ── Animate capacity bars ─────────────────────────────────────
  const observer = new IntersectionObserver((entries) => {
    entries.forEach(entry => {
      if (entry.isIntersecting) {
        const bar  = entry.target;
        const pct  = bar.dataset.pct || '0';
        bar.style.width = pct + '%';
        bar.style.background = getCapacityColor(parseFloat(pct));
        observer.unobserve(bar);
      }
    });
  }, { threshold: 0.2 });

  document.querySelectorAll('.capacity-fill, .progress-bar-fill').forEach(bar => {
    observer.observe(bar);
  });

  function getCapacityColor(pct) {
    if (pct >= 90) return 'linear-gradient(90deg, #ef4444, #dc2626)';
    if (pct >= 60) return 'linear-gradient(90deg, #f59e0b, #f97316)';
    return 'linear-gradient(90deg, #6366f1, #8b5cf6)';
  }

  // ── Animate stat counters ─────────────────────────────────────
  document.querySelectorAll('[data-count]').forEach(el => {
    const target = parseInt(el.dataset.count);
    const duration = 1500;
    const start = performance.now();
    const update = (now) => {
      const elapsed = now - start;
      const progress = Math.min(elapsed / duration, 1);
      const eased = 1 - Math.pow(1 - progress, 3);
      el.textContent = Math.round(eased * target).toLocaleString();
      if (progress < 1) requestAnimationFrame(update);
    };
    const counterObserver = new IntersectionObserver((entries) => {
      if (entries[0].isIntersecting) {
        requestAnimationFrame(update);
        counterObserver.disconnect();
      }
    });
    counterObserver.observe(el);
  });

  // ── Confirm delete dialogs ────────────────────────────────────
  document.querySelectorAll('[data-confirm]').forEach(btn => {
    btn.addEventListener('click', (e) => {
      if (!confirm(btn.dataset.confirm || 'Are you sure?')) {
        e.preventDefault();
      }
    });
  });

  // ── Event search — live filter (client-side) ──────────────────
  const searchInput = document.getElementById('liveSearch');
  if (searchInput) {
    searchInput.addEventListener('input', () => {
      const query = searchInput.value.toLowerCase();
      document.querySelectorAll('.event-card').forEach(card => {
        const text = card.textContent.toLowerCase();
        card.closest('[data-event-wrap]').style.display =
          text.includes(query) ? '' : 'none';
      });
    });
  }

  // ── Form character counter ────────────────────────────────────
  document.querySelectorAll('[data-maxlength]').forEach(field => {
    const max = parseInt(field.dataset.maxlength);
    const counter = document.getElementById(field.id + '_counter');
    if (!counter) return;
    const update = () => {
      const remaining = max - field.value.length;
      counter.textContent = remaining;
      counter.style.color = remaining < 20
        ? 'var(--accent-red)' : 'var(--text-muted)';
    };
    field.addEventListener('input', update);
    update();
  });

  // ── Tooltip init (simple) ─────────────────────────────────────
  document.querySelectorAll('[data-tooltip]').forEach(el => {
    el.addEventListener('mouseenter', () => {
      const tip = document.createElement('div');
      tip.className = 'tooltip-popup';
      tip.textContent = el.dataset.tooltip;
      tip.style.cssText = `
        position: fixed; z-index: 9999; pointer-events: none;
        background: rgba(15,20,35,0.95); color: #f1f5f9;
        padding: 0.4rem 0.75rem; border-radius: 6px; font-size: 0.78rem;
        border: 1px solid rgba(255,255,255,0.1);
        box-shadow: 0 4px 16px rgba(0,0,0,0.4);
      `;
      document.body.appendChild(tip);
      const rect = el.getBoundingClientRect();
      tip.style.top  = (rect.top - tip.offsetHeight - 8) + 'px';
      tip.style.left = (rect.left + rect.width / 2 - tip.offsetWidth / 2) + 'px';
      el._tooltip = tip;
    });
    el.addEventListener('mouseleave', () => {
      if (el._tooltip) { el._tooltip.remove(); el._tooltip = null; }
    });
  });

  // ── Smooth page load ──────────────────────────────────────────
  document.body.style.opacity = '0';
  document.body.style.transition = 'opacity 0.3s ease';
  requestAnimationFrame(() => {
    document.body.style.opacity = '1';
  });

});
