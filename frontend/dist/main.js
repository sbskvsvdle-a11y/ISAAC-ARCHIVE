const FALLBACK_ICON = './assets/placeholder.png';
const MOCK_ITEMS = [
    {
        itemId: 1,
        gameItemCode: 105,
        nameKo: '더 팩트 (The Pact)',
        nameEn: 'The Pact',
        itemType: 'PASSIVE',
        quality: 3,
        pickupQuote: '악마의 힘이 깃듭니다',
        description: '공격력과 연사 속도(눈물 딜레이 감소)가 증가하고 소울 하트를 부여합니다.',
        iconUrl: './assets/items/105.png',
        tags: ['Devil', 'Conjoined'],
        pools: [{ poolName: 'Devil Room', weight: 1.0 }],
        synergies: []
    },
    {
        itemId: 2,
        gameItemCode: 118,
        nameKo: '브림스톤 (Brimstone)',
        nameEn: 'Brimstone',
        itemType: 'PASSIVE',
        quality: 4,
        pickupQuote: '피의 레이저를 발사합니다',
        description: '눈물 대신 충전 후 화면을 가로지르는 강력한 혈액 빔을 발사합니다.',
        iconUrl: './assets/items/118.png',
        tags: ['Devil', 'Leviathan'],
        pools: [
            { poolName: 'Devil Room', weight: 1.0 },
            { poolName: 'Greed Devil Room', weight: 1.0 }
        ],
        synergies: []
    }
];
const listEl = document.querySelector('#item-list');
const detailEl = document.querySelector('#item-detail');
const searchInput = document.querySelector('#search-input');
const qualityFilter = document.querySelector('#quality-filter');
function resolveIconSrc(item) {
    return item.iconUrl && item.iconUrl.trim().length > 0 ? item.iconUrl : FALLBACK_ICON;
}
function renderDetail(item) {
    if (!detailEl)
        return;
    const poolsText = item.pools.map((p) => `${p.poolName} (${p.weight})`).join(', ') || '정보 없음';
    const tagsText = item.tags.join(', ') || '없음';
    detailEl.innerHTML = `
    <h2>${item.nameKo}</h2>
    <p><strong>영문명:</strong> ${item.nameEn} (#${item.gameItemCode})</p>
    <p><strong>분류 / 등급:</strong> ${item.itemType} · Quality ${item.quality}</p>
    <p><strong>획득 문구:</strong> ${item.pickupQuote ?? '-'}</p>
    <p><strong>설명:</strong> ${item.description}</p>
    <p><strong>등장 풀:</strong> ${poolsText}</p>
    <p><strong>태그:</strong> ${tagsText}</p>
  `;
}
function renderList(items) {
    if (!listEl)
        return;
    listEl.innerHTML = '';
    if (items.length === 0) {
        listEl.innerHTML = '<p class="empty-guide">조건에 맞는 아이템이 없습니다.</p>';
        return;
    }
    for (const item of items) {
        const card = document.createElement('article');
        card.className = 'item-card';
        const img = document.createElement('img');
        img.className = 'item-icon';
        img.src = resolveIconSrc(item);
        img.alt = item.nameKo;
        img.addEventListener('error', () => {
            if (img.src !== new URL(FALLBACK_ICON, window.location.href).href) {
                img.src = FALLBACK_ICON;
            }
        });
        const title = document.createElement('span');
        title.className = 'item-name';
        title.textContent = item.nameKo;
        const quality = document.createElement('span');
        quality.className = 'quality-badge';
        quality.textContent = `Q${item.quality}`;
        card.append(img, title, quality);
        card.addEventListener('click', () => renderDetail(item));
        listEl.appendChild(card);
    }
}
function applyFilters() {
    const keyword = (searchInput?.value ?? '').trim().toLowerCase();
    const selectedQuality = qualityFilter?.value ?? 'ALL';
    const filtered = MOCK_ITEMS.filter((item) => {
        const matchesQuality = selectedQuality === 'ALL' || item.quality === Number(selectedQuality);
        const matchesKeyword = keyword.length === 0 ||
            item.nameKo.toLowerCase().includes(keyword) ||
            item.nameEn.toLowerCase().includes(keyword) ||
            item.tags.some((t) => t.toLowerCase().includes(keyword));
        return matchesQuality && matchesKeyword;
    });
    renderList(filtered);
}
searchInput?.addEventListener('input', applyFilters);
qualityFilter?.addEventListener('change', applyFilters);
renderList(MOCK_ITEMS);
export {};
