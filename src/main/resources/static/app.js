const contactForm = document.getElementById("contactForm");

contactForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    const status = document.getElementById("status");
    const contact = {
        name: document.getElementById("name").value.trim(),
        email: document.getElementById("email").value.trim(),
        message: document.getElementById("message").value.trim()
    };

    status.textContent = "Submitting...";
    try {
        const response = await fetch("/submit", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(contact)
        });
        if (!response.ok) throw new Error("Submission failed");
        status.textContent = "Your message was submitted successfully.";
        contactForm.reset();
    } catch (error) {
        status.textContent = "Could not submit. Check the server and database.";
        console.error(error);
    }
});
