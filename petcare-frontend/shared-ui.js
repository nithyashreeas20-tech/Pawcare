// Shared UI controls for sidebar toggle and profile/logout dropdowns.
function isMobileSidebar() {
  return window.matchMedia('(max-width: 768px)').matches;
}

function closeDropdownShared(id) {
  const dropdowns = id ? [document.getElementById(id)] : document.querySelectorAll('.dropdown-menu, .user-dropdown');
  dropdowns.forEach(dropdown => {
    if (!dropdown) return;
    dropdown.classList.remove('active', 'show');
    dropdown.setAttribute('aria-hidden', 'true');
  });
}

function toggleSidebarShared() {
  const sidebar = document.getElementById('sidebar');
  const mainContent = document.querySelector('.main-content');
  if (!sidebar) return;

  if (isMobileSidebar()) {
    sidebar.classList.toggle('open');
    sidebar.classList.remove('closed');
  } else {
    sidebar.classList.toggle('closed');
    if (mainContent) {
      mainContent.classList.toggle('expanded', sidebar.classList.contains('closed'));
    }
  }

  closeDropdownShared();
}

function toggleDropdownShared(id, event) {
  if (event) event.stopPropagation();

  const dropdown = document.getElementById(id);
  if (!dropdown) return;

  const shouldOpen = !dropdown.classList.contains('active') && !dropdown.classList.contains('show');
  closeDropdownShared();
  dropdown.classList.toggle('active', shouldOpen);
  dropdown.classList.toggle('show', shouldOpen);
  dropdown.setAttribute('aria-hidden', String(!shouldOpen));
}

function logoutShared() {
  closeDropdownShared();
  localStorage.clear();
  window.location.href = 'login.html';
}

function ensureTopbarRegions(topbar) {
  let left = topbar.querySelector('.topbar-left');
  let right = topbar.querySelector('.topbar-right');

  if (!left) {
    left = document.createElement('div');
    left.className = 'topbar-left';

    const title = topbar.querySelector('h5, h1, h2, h3');
    if (title) left.appendChild(title);
    topbar.insertBefore(left, topbar.firstChild);
  }

  if (!right) {
    right = document.createElement('div');
    right.className = 'topbar-right';
    topbar.appendChild(right);
  }

  return { left, right };
}

function ensureHamburger(left) {
  let button = left.querySelector('.hamburger-btn');

  if (!button) {
    button = document.createElement('button');
    button.className = 'hamburger-btn';
    button.type = 'button';
    button.textContent = '☰';
    button.setAttribute('aria-label', 'Toggle sidebar');
    left.insertBefore(button, left.firstChild);
  }

  button.onclick = toggleSidebarShared;
}

function createDefaultUserChip() {
  const name = localStorage.getItem('userName') || 'User';
  const chip = document.createElement('button');
  chip.className = 'user-chip';
  chip.type = 'button';

  const avatar = document.createElement('div');
  avatar.className = 'avatar';
  avatar.id = 'avatarInitial';
  avatar.textContent = name.charAt(0).toUpperCase();

  const label = document.createElement('span');
  label.id = 'topbarName';
  label.textContent = name;

  chip.appendChild(avatar);
  chip.appendChild(label);
  return chip;
}

function ensureUserDropdown(topbar, right) {
  let menu = topbar.querySelector('.user-menu');
  let chip = topbar.querySelector('.user-chip, .admin-dropdown-btn');

  if (!menu) {
    menu = document.createElement('div');
    menu.className = 'user-menu';

    if (chip) {
      chip.parentNode.insertBefore(menu, chip);
      menu.appendChild(chip);
    } else {
      chip = createDefaultUserChip();
      menu.appendChild(chip);
    }
  }

  if (!right.contains(menu)) right.appendChild(menu);

  chip = menu.querySelector('.user-chip, .admin-dropdown-btn');
  if (!chip) {
    chip = createDefaultUserChip();
    menu.insertBefore(chip, menu.firstChild);
  }

  let dropdown = menu.querySelector('.user-dropdown, .dropdown-menu');
  if (!dropdown) {
    dropdown = document.createElement('div');
    dropdown.className = 'user-dropdown';
    dropdown.id = 'userMenu';
    dropdown.setAttribute('role', 'menu');
    dropdown.setAttribute('aria-hidden', 'true');

    const logoutButton = document.createElement('button');
    logoutButton.className = 'btn-logout-small';
    logoutButton.type = 'button';
    logoutButton.textContent = '🚪 Logout';
    logoutButton.onclick = logoutShared;
    dropdown.appendChild(logoutButton);
    menu.appendChild(dropdown);
  }

  if (!dropdown.id) dropdown.id = 'userMenu';
  chip.type = 'button';
  chip.dataset.dropdown = dropdown.id;
  chip.onclick = event => toggleDropdownShared(dropdown.id, event);

  dropdown.querySelectorAll('.btn-logout-small, .btn-logout, [data-logout]').forEach(button => {
    button.onclick = logoutShared;
  });
}

function hideSidebarLogout() {
  document.querySelectorAll('.sidebar-logout').forEach(logout => {
    logout.style.display = 'none';
  });
}

function syncUserLabels() {
  const name = localStorage.getItem('userName') || 'User';
  const initial = name.charAt(0).toUpperCase();
  const sidebarName = document.getElementById('sidebarName');
  const topbarName = document.getElementById('topbarName');
  const avatar = document.getElementById('avatarInitial');

  if (sidebarName && ['Loading...', 'User', ''].includes(sidebarName.textContent.trim())) sidebarName.textContent = name;
  if (topbarName && ['Loading...', 'User', ''].includes(topbarName.textContent.trim())) topbarName.textContent = name;
  if (avatar && ['?', 'U', ''].includes(avatar.textContent.trim())) avatar.textContent = initial;
}

function initSharedUi() {
  try {
    const topbar = document.querySelector('.topbar');
    const sidebar = document.getElementById('sidebar');
    if (!topbar || !sidebar) return;

    const regions = ensureTopbarRegions(topbar);
    ensureHamburger(regions.left);
    ensureUserDropdown(topbar, regions.right);
    hideSidebarLogout();
    syncUserLabels();
  } catch (error) {
    console.error('shared-ui init error', error);
  }
}

document.addEventListener('click', function(event) {
  document.querySelectorAll('.dropdown-menu, .user-dropdown').forEach(dropdown => {
    const button = document.querySelector('[data-dropdown="' + dropdown.id + '"]');
    if (!button) return;

    if (!dropdown.contains(event.target) && !button.contains(event.target)) {
      closeDropdownShared(dropdown.id);
    }
  });
});

window.addEventListener('resize', function() {
  const sidebar = document.getElementById('sidebar');
  if (!sidebar) return;

  if (isMobileSidebar()) {
    sidebar.classList.remove('closed');
    const mainContent = document.querySelector('.main-content');
    if (mainContent) mainContent.classList.remove('expanded');
  } else {
    sidebar.classList.remove('open');
  }
});

document.addEventListener('DOMContentLoaded', initSharedUi);
