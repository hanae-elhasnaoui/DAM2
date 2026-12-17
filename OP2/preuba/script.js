const followBtn = document.getElementById("follow-btn");
const messageBtn = document.getElementById("message-btn");
const dmBox = document.getElementById("dm-box");
const dmInput = document.getElementById("dm-input");
const followersCountEl = document.getElementById("followers-count");
const statusMessageEl = document.getElementById("status-message");

if (followBtn && followersCountEl && statusMessageEl) {
  let isFollowing = false;
  let followersCount = Number.parseInt(followersCountEl.textContent, 10) || 0;
  let messageTimer = null;

  const showMessage = (text) => {
    statusMessageEl.textContent = text;
    statusMessageEl.classList.add("is-visible");

    window.clearTimeout(messageTimer);
    messageTimer = window.setTimeout(() => {
      statusMessageEl.classList.remove("is-visible");
    }, 2500);
  };

  followBtn.addEventListener("click", () => {
    isFollowing = !isFollowing;
    followersCount += isFollowing ? 1 : -1;

    followBtn.setAttribute("aria-pressed", String(isFollowing));
    followBtn.classList.toggle("is-following", isFollowing);
    followBtn.textContent = isFollowing ? "Siguiendo" : "Seguir";

    followersCountEl.textContent = String(followersCount);
    showMessage(
      isFollowing
        ? "Ahora sigues a @elena.vargas"
        : "Has dejado de seguir a @elena.vargas"
    );
  });

  if (messageBtn && dmBox && dmInput) {
    messageBtn.addEventListener("click", () => {
      const isHidden = dmBox.hasAttribute("hidden");
      if (isHidden) {
        dmBox.removeAttribute("hidden");
        messageBtn.setAttribute("aria-expanded", "true");
        dmInput.focus();
      } else {
        dmBox.setAttribute("hidden", "");
        messageBtn.setAttribute("aria-expanded", "false");
      }
    });

    dmBox.addEventListener("submit", (event) => {
      event.preventDefault();
      const message = dmInput.value.trim();
      if (!message) {
        dmInput.focus();
        return;
      }

      dmInput.value = "";
      dmBox.setAttribute("hidden", "");
      messageBtn.setAttribute("aria-expanded", "false");
      showMessage("Mensaje enviado a @elena.vargas");
    });
  }
}
