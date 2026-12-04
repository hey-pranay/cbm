

    const recordsPerPage = 10;

    let currentPage = 1;

    const allRows = Array.from(
    document.querySelectorAll(".employee-row")
    );

    let filteredRows = [...allRows];

    // Display records for the selected page
    function displayPage(page) {

    const totalPages = Math.ceil(
    filteredRows.length / recordsPerPage
    );

    currentPage = Math.max(
    1,
    Math.min(page, Math.max(1, totalPages))
    );

    const start = (currentPage - 1) * recordsPerPage;

    const end = start + recordsPerPage;

    // Hide all employee records
    allRows.forEach(row => {
    row.style.display = "none";
});

    // Display only 10 records
    filteredRows.slice(start, end).forEach(row => {
    row.style.display = "";
});

    // Handle empty search results
    document.getElementById("emptyRow").style.display =
    filteredRows.length === 0 ? "" : "none";

    // Update record count
    document.getElementById("recordCount").textContent =
    filteredRows.length === 0
    ? "Showing 0 employees"
    : "Showing " + (start + 1) +
    "–" + Math.min(end, filteredRows.length) +
    " of " + filteredRows.length + " employees";

    renderPagination(totalPages);
}


    // Generate pagination buttons
    function renderPagination(totalPages) {

    const pagination = document.getElementById("pagination");

    pagination.innerHTML = "";

    if (totalPages <= 1) {
    return;
}

    // Previous button
    createPageButton(
    "‹ Previous",
    currentPage - 1,
    currentPage === 1
    );

    // Page numbers
    for (let i = 1; i <= totalPages; i++) {

    createPageButton(
    i,
    i,
    false,
    i === currentPage
    );
}

    // Next button
    createPageButton(
    "Next ›",
    currentPage + 1,
    currentPage === totalPages
    );
}


    // Create individual pagination button
    function createPageButton(
    label, page, disabled, active = false
    ) {

    const button = document.createElement("button");

    button.type = "button";

    button.textContent = label;

    button.className =
    "page-btn" + (active ? " active" : "");

    button.disabled = disabled;

    if (active) {
    button.setAttribute("aria-current", "page");
}

    button.addEventListener("click", () => {
    displayPage(page);
});

    document.getElementById("pagination")
    .appendChild(button);
}


    // Search across all employee records
    function searchEmployees() {

    const keyword = document
    .getElementById("searchInput")
    .value.toLowerCase().trim();

    filteredRows = allRows.filter(row => {

    return row.textContent
    .toLowerCase()
    .includes(keyword);
});

    // Reset to first page after searching
    currentPage = 1;

    displayPage(currentPage);
}


    // Show first page when application loads
    displayPage(1);

