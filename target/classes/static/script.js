const form = document.getElementById("aprovadoForm");
const messageEl = document.getElementById("message");
const submitBtn = document.getElementById("submitBtn");

function showMessage(text, type) {
  messageEl.textContent = text;
  messageEl.className = `message ${type}`;
}

form.addEventListener("submit", async (e) => {
  e.preventDefault();
  showMessage("", "");
  submitBtn.disabled = true;

  try {
    const formData = new FormData(form);
    const res = await fetch("/api/aprovados", {
      method: "POST",
      body: formData,
    });

    if (res.status === 201) {
      await res.json().catch(() => null);
      showMessage("Cadastro realizado com sucesso.", "success");
      form.reset();
    } else {
      const errText = await res.text().catch(() => "");
      showMessage(errText || "Falha ao enviar dados.", "error");
    }
  } catch (err) {
    showMessage("Erro de rede ao enviar dados.", "error");
  } finally {
    submitBtn.disabled = false;
  }
});
