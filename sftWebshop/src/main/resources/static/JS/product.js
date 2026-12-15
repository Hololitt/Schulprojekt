const PRODUCT_URL = "api/product/{title}";

async function loadProducts() {
    try {
        const response = await fetch(PRODUCT_URL, {
            method: "GET",
            credentials: "include"
        });

        if (!response.ok) {
            throw new Error(`Fehler beim Laden der Artikel (HTTP ${response.status}).`);
        }

        const products = await response.json();
        renderProducts(products);
    } catch (error) {
        if (gridEl) {
            gridEl.innerHTML = `<p class="no-results">Artikel konnten nicht geladen werden.</p>`;
        }
        showStatus(error.message || "Beim Laden deiner Artikel ist ein Fehler aufgetreten.", "error");
        console.error(error);
    }
}