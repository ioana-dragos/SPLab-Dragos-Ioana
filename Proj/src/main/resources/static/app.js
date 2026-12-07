function getVal(id) {
    return document.getElementById(id).value;
}

async function post(url, body) {
    const res = await fetch(url, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(body)
    });
    if (!res.ok) {
        alert('Eroare! Verifică ID-ul introdus.');
    } else {
        document.querySelectorAll('input:not(#b-artworkId)').forEach(input => input.value = '');
        loadMuseums();
    }
}

function addMuseum() {
    post('/api/museums', { name: getVal('m-name'), city: getVal('m-city') });
}

function addExhibition() {
    post(`/api/museums/${getVal('e-museumId')}/exhibitions`, { title: getVal('e-title') });
}

function addRoom() {
    post(`/api/exhibitions/${getVal('r-exhibitionId')}/rooms`, { name: getVal('r-name') });
}

function addArtwork() {
    post(`/api/rooms/${getVal('a-roomId')}/artworks`, { title: getVal('a-title'), artist: getVal('a-artist') });
}

function addBlock(type, payload) {
    post(`/api/artworks/${getVal('b-artworkId')}/${type}`, payload);
}

async function showSummary(exhibitionId) {
    const res = await fetch(`/api/exhibitions/${exhibitionId}/summary`);
    const data = await res.json();
    const roomsHtml = Object.entries(data.artworksPerRoom)
        .map(([room, count]) => `<li>${room}: <b>${count}</b> opere</li>`)
        .join('');

    document.getElementById('summary-container').innerHTML = `
        <div class="summary-box">
            <h3>Summary Expoziție: ${data.exhibitionTitle}</h3>
            <p><b>Total opere:</b> ${data.totalArtworks} | <b>Valoare totală asigurată:</b> ${data.totalInsuredValue} EUR</p>
            <ul>${roomsHtml}</ul>
        </div>`;
}

async function loadMuseums() {
    const res = await fetch('/api/museums');
    const museums = await res.json();
    const container = document.getElementById('tree');

    if (museums.length === 0) {
        container.innerHTML = '<p>Nu există muzee adăugate încă.</p>';
        return;
    }

    container.innerHTML = museums.map(m => `
        <div class="tree-node">
            <b>[Muzeu #${m.id}] ${m.name}</b> (${m.city || ''})
            ${(m.exhibitions || []).map(e => `
                <div class="tree-node">
                    <b>[Expoziție #${e.id}] ${e.title}</b>
                    <button class="btn-summary" onclick="showSummary(${e.id})">Summary</button>
                    ${(e.rooms || []).map(r => `
                        <div class="tree-node">
                            <b>[Sală #${r.id}] ${r.name}</b>
                            ${(r.artworks || []).map(a => `
                                <div class="tree-node">
                                    <b>[Operă #${a.id}] ${a.title}</b> - ${a.artist || ''}
                                    <ul>
                                        ${(a.contentBlocks || []).map(b => {
        if (b.content || b.text) return `<li>Descriere: ${b.content || b.text}</li>`;
        if (b.imageUrl) return `<li>Foto: <img class="art-img" src="${b.imageUrl}"></li>`;
        if (b.estimatedValue !== undefined) return `<li>Valoare asigurată: ${b.estimatedValue} EUR</li>`;
        if (b.year !== undefined) return `<li>An creație: ${b.year}</li>`;
        return '';
    }).join('')}
                                    </ul>
                                </div>
                            `).join('')}
                        </div>
                    `).join('')}
                </div>
            `).join('')}
        </div>
    `).join('');
}

loadMuseums();