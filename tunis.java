document.addEventListener("DOMContentLoaded", () => {

  // =========================================================
  // 1. DIAPORAMA D'IMAGES DE LA TUNISIE (HERO)
  // =========================================================
  const slides = document.querySelectorAll(".hero-slides .slide");
  let currentSlide = 0;

  if (slides.length > 0) {
    setInterval(() => {
      slides[currentSlide].classList.remove("active");
      currentSlide = (currentSlide + 1) % slides.length;
      slides[currentSlide].classList.add("active");
    }, 4500);
  }

  // =========================================================
  // 2. BASE DE DONNÉES DES LIEUX EN TUNISIE (Coordonnées GPS réelles)
  // =========================================================
  const monumentsData = [
    {
      name: "Village Bleu & Blanc de Sidi Bou Saïd",
      category: "🏛️ Monument & Village",
      lat: 36.8702,
      lng: 10.3414,
      img: "https://images.unsplash.com/photo-1580674285054-bed31e145f59?auto=format&fit=crop&w=800&q=80",
      desc: "Baladez-vous dans les ruelles pavées bleues et blanches, visitez le palais Ennejma Ezzahra et admirez la vue sur le golfe de Tunis.",
      tag1: "Gratuit (ruelles)",
      tag2: "Idéal le matin"
    },
    {
      name: "Site Archéologique de Carthage (Thermes d'Antonin)",
      category: "🏛️ Site UNESCO",
      lat: 36.8543,
      lng: 10.3353,
      img: "https://images.unsplash.com/photo-1590073242678-70ee3fc28e8e?auto=format&fit=crop&w=800&q=80",
      desc: "Vestiges romains spectaculaires en bord de mer. Le billet groupé (12 TND) donne accès à plusieurs sites de Carthage.",
      tag1: "12 TND (~3,60€)",
      tag2: "💳 / 💵"
    },
    {
      name: "Musée National du Bardo",
      category: "🖼️ Musée Majeur",
      lat: 36.8093,
      lng: 10.1345,
      img: "https://images.unsplash.com/photo-1565060169194-19fabf63012c?auto=format&fit=crop&w=800&q=80",
      desc: "Abritant l'une des plus riches collections de mosaïques romaines au monde dans un ancien palais beylical.",
      tag1: "13 TND (~4€)",
      tag2: "Fermé le lundi"
    },
    {
      name: "Médina de Tunis & Mosquée Zitouna",
      category: "🕌 Patrimoine UNESCO",
      lat: 36.7972,
      lng: 10.1711,
      img: "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=800&q=80",
      desc: "Perdez-vous dans les souks historiques (Souk El Attarine, Souk des Chéchias) et montez sur les toits panoramiques.",
      tag1: "Accès libre",
      tag2: "À pied"
    }
  ];

  const foodData = [
    {
      name: "Le vrai Lablabi de Bab El Bhar",
      category: "🍲 Street-Food Culte",
      lat: 36.7995,
      lng: 10.1755,
      img: "https://images.unsplash.com/photo-1547592166-23ac45744acd?auto=format&fit=crop&w=800&q=80",
      desc: "Soupe de pois chiches relevée au cumin, ail, huile d'olive, thon et œuf mollet. Demandez « chwaya harissa ».",
      tag1: "4 à 6 TND",
      tag2: "💵 Cash uniquement"
    },
    {
      name: "Brik à l'œuf & Poissons grillés à La Goulette",
      category: "🐟 Spécialité Mer",
      lat: 36.8181,
      lng: 10.3050,
      img: "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?auto=format&fit=crop&w=800&q=80",
      desc: "Croustillante feuille de malsouka farcie à l'œuf coulant, persil et thon, accompagnée d'une dorade grillée au feu de bois.",
      tag1: "15 à 25 TND",
      tag2: "💳 Carte acceptée"
    },
    {
      name: "Bambalouni chaud de Sidi Bou Saïd",
      category: "🍩 Douceur Locale",
      lat: 36.8698,
      lng: 10.3418,
      img: "https://images.unsplash.com/photo-1551024601-bec78aea704b?auto=format&fit=crop&w=800&q=80",
      desc: "Beignet tunisien traditionnel frit minute et roulé dans le sucre. À déguster tout chaud face à la mer.",
      tag1: "2 à 3 TND",
      tag2: "💵 Cash uniquement"
    }
  ];

  const exchangeData = [
    {
      name: "Bureau de Change Avenue Habib Bourguiba",
      category: "💱 Change Agréé • Centre",
      lat: 36.8001,
      lng: 10.1815,
      desc: "Taux officiels affichés en temps réel (EUR, USD, GBP, CAD). Aucune commission supplémentaire, reçu officiel fourni.",
      tag1: "Ouvert 8h30 - 18h30",
      tag2: "Passeport requis"
    },
    {
      name: "Agence de Change La Marsa Plage",
      category: "💱 Change Agréé • Banlieue Nord",
      lat: 36.8845,
      lng: 10.3312,
      desc: "Idéal si vous logez à La Marsa, Gammarth ou Sidi Bou Saïd. Taux très compétitifs.",
      tag1: "Ouvert 9h00 - 18h00",
      tag2: "Passeport requis"
    },
    {
      name: "Change Express Les Berges du Lac 1",
      category: "💱 Change Agréé • Lac",
      lat: 36.8340,
      lng: 10.2330,
      desc: "Accès rapide en voiture, taux transparents et service rapide.",
      tag1: "Ouvert 8h30 - 17h30",
      tag2: "Passeport requis"
    }
  ];

  // =========================================================
  // 3. CALCUL DE DISTANCE GPS (Formule de Haversine en km)
  // =========================================================
  function calculateDistance(lat1, lon1, lat2, lon2) {
    const R = 6371; // Rayon de la Terre en km
    const dLat = (lat2 - lat1) * Math.PI / 180;
    const dLon = (lon2 - lon1) * Math.PI / 180;
    const a =
      Math.sin(dLat / 2) * Math.sin(dLat / 2) +
      Math.cos(lat1 * Math.PI / 180) * Math.cos(lat2 * Math.PI / 180) *
      Math.sin(dLon / 2) * Math.sin(dLon / 2);
    const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return (R * c).toFixed(1);
  }

  // =========================================================
  // 4. AFFICHAGE DYNAMIQUE DES CARTES TRIÉES PAR PROXIMITÉ
  // =========================================================
  function renderSortedCards(dataList, containerId, userLat, userLng, hasImage = true) {
    const container = document.getElementById(containerId);
    if (!container) return;

    // Calculer la distance et trier du plus proche au plus loin
    const sorted = dataList
      .map(item => ({
        ...item,
        distance: parseFloat(calculateDistance(userLat, userLng, item.lat, item.lng))
      }))
      .sort((a, b) => a.distance - b.distance);

    container.innerHTML = sorted.map(item => `
      <article class="card">
        ${hasImage ? `<img src="${item.img}" alt="${item.name}" class="card-img">` : ""}
        <div class="card-top-bar">
          <span>${item.category}</span>
          <span class="distance-pill">📍 à ${item.distance} km de vous</span>
        </div>
        <div class="card-body">
          <h3>${item.name}</h3>
          <p class="card-verdict">${item.desc}</p>
          <div class="card-tags">
            <span class="tag tag-price">${item.tag1}</span>
            <span class="tag tag-cash">${item.tag2}</span>
          </div>
          <a href="https://www.google.com/maps/dir/?api=1&origin=${userLat},${userLng}&destination=${item.lat},${item.lng}" target="_blank" class="card-link">
            Itinéraire GPS depuis ma position →
          </a>
        </div>
      </article>
    `).join("");
  }

  // =========================================================
  // 5. MÉTÉO EN DIRECT SELON LA POSITION (API Open-Meteo gratuite)
  // =========================================================
  async function updateWeather(lat, lng) {
    try {
      const res = await fetch(`https://api.open-meteo.com/v1/forecast?latitude=${lat}&longitude=${lng}&current_weather=true`);
      const data = await res.json();
      const temp = Math.round(data.current_weather.temperature);
      const wind = Math.round(data.current_weather.windspeed);

      document.getElementById("weather-temp").textContent = `${temp}°C`;
      document.getElementById("weather-wind").textContent = `Vent : ${wind} km/h`;

      let advice = "Temps idéal pour flâner dans la Médina ou Sidi Bou Saïd !";
      if (temp > 30) advice = "Forte chaleur : privilégiez les musées climatisés (Bardo) l'après-midi et les visites le matin.";
      if (temp < 16) advice = "Temps frais : parfait pour un bon Lablabi chaud et une visite culturelle.";
      document.getElementById("weather-advice").textContent = advice;
    } catch (err) {
      document.getElementById("weather-advice").textContent = "Météo locale indisponible hors ligne.";
    }
  }

  // =========================================================
  // 6. INITIALISATION DE LA CARTE INTERACTIVE LEAFLET
  // =========================================================
  let userLat = 36.8065; // Tunis centre par défaut
  let userLng = 10.1815;

  const map = L.map("map").setView([userLat, userLng], 12);

  L.tileLayer("https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png", {
    attribution: "© OpenStreetMap"
  }).addTo(map);

  // Marqueur de l'utilisateur
  const userMarker = L.marker([userLat, userLng]).addTo(map)
    .bindPopup("📍 <strong>Vous êtes ici !</strong><br>Cliquez ailleurs sur la carte pour déplacer votre position.")
    .openPopup();

  // Ajouter les repères des lieux sur la carte
  [...monumentsData, ...foodData, ...exchangeData].forEach(place => {
    L.circleMarker([place.lat, place.lng], {
      radius: 7,
      fillColor: "#0057B8",
      color: "#fff",
      weight: 2,
      fillOpacity: 0.9
    }).addTo(map).bindPopup(`<strong>${place.name}</strong><br>${place.category}`);
  });

  // Fonction globale de mise à jour quand la position change
  function updateUserLocation(lat, lng, labelText) {
    userLat = lat;
    userLng = lng;
    userMarker.setLatLng([lat, lng]).openPopup();
    map.setView([lat, lng], 12);
    document.getElementById("selected-coords").textContent = labelText || `Position sélectionnée : ${lat.toFixed(4)}, ${lng.toFixed(4)}`;

    renderSortedCards(monumentsData, "places-grid", lat, lng, true);
    renderSortedCards(foodData, "food-grid", lat, lng, true);
    renderSortedCards(exchangeData, "exchange-grid", lat, lng, false);
    updateWeather(lat, lng);
  }

  // Clic sur la carte pour choisir sa position
  map.on("click", (e) => {
    updateUserLocation(e.latlng.lat, e.latlng.lng);
  });

  // Bouton GPS automatique
  document.getElementById("btn-geolocate").addEventListener("click", () => {
    if ("geolocation" in navigator) {
      navigator.geolocation.getCurrentPosition(
        (pos) => {
          updateUserLocation(pos.coords.latitude, pos.coords.longitude, "📍 Position GPS détectée automatiquement");
        },
        () => {
          alert("Impossible d'accéder à votre GPS. Cliquez directement sur la carte pour placer votre position !");
        }
      );
    }
  });

  // Lancer la première mise à jour au chargement
  updateUserLocation(userLat, userLng, "Position par défaut : Centre de Tunis (Cliquez sur la carte pour changer)");

  // =========================================================
  // 7. RECHERCHE PRIX JUSTE & WHATSAPP CHAUFFEUR
  // =========================================================
  const priceSearchInput = document.getElementById("price-search");
  const priceRows = document.querySelectorAll(".price-table tbody tr");

  if (priceSearchInput) {
    priceSearchInput.addEventListener("input", (e) => {
      const term = e.target.value.toLowerCase();
      priceRows.forEach(row => {
        row.style.display = row.textContent.toLowerCase().includes(term) ? "" : "none";
      });
    });
  }

  const driverForm = document.getElementById("driver-booking-form");
  if (driverForm) {
    driverForm.addEventListener("submit", (e) => {
      e.preventDefault();
      const trajet = document.getElementById("trajet").value;
      const date = document.getElementById("date-trajet").value;
      const clientName = document.getElementById("client-name").value.trim();
      const phoneNumber = "21600000000"; // Remplace par ton numéro WhatsApp

      const message = `Bonjour YallaTunis ! 🇹🇳\nJe souhaite réserver un chauffeur privé :\n• Client : ${clientName}\n• Ma position GPS : https://maps.google.com/?q=${userLat},${userLng}\n• Destination : ${trajet}\n• Date : ${date}`;
      window.open(`https://wa.me/${phoneNumber}?text=${encodeURIComponent(message)}`, "_blank");
    });
  }

});