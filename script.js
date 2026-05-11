// Wait until DOM is fully loaded
document.addEventListener("DOMContentLoaded", function () {

  console.log("Dashboard Loaded Successfully");

  // Highlight active sidebar link
  const links = document.querySelectorAll(".sidebar a");

  links.forEach(link => {
    link.addEventListener("click", function () {
      links.forEach(l => l.classList.remove("active"));
      this.classList.add("active");
    });
  });

  // Optional: Simple alert for demo (can remove later)
  // Example interaction
  const cards = document.querySelectorAll(".stat-card");

  cards.forEach(card => {
    card.addEventListener("click", () => {
      alert("You clicked a stats card!");
    });
  });

});