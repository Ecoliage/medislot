<script setup lang="ts">
import { ref } from 'vue';
import { api } from '../api';

interface Medication {
  medicine: string;
  dosage: string;
  duration: number;
}

interface Prescription {
  id: string;
  patient: string;
  reason: string;
  doctor: string;
  createdAt: string;
  accessUrl: string;
  medications: Medication[];
}

const token = ref('');
const prescription = ref<Prescription | null>(null);
const loading = ref(false);
const error = ref('');

async function chargerPrescription() {
  if (!token.value.trim()) {
    error.value = 'Veuillez saisir un token.';
    return;
  }

  loading.value = true;
  error.value = '';
  prescription.value = null;

  try {
    prescription.value = await api<Prescription>(
      `/prescriptions/consultation/${encodeURIComponent(token.value.trim())}`
    );
  } catch (e) {
    error.value = e instanceof Error
      ? e.message
      : 'Impossible de récupérer la prescription.';
  } finally {
    loading.value = false;
  }
}

function formaterDate(date: string) {
  return new Date(date).toLocaleString('fr-FR', {
    dateStyle: 'long',
    timeStyle: 'short'
  });
}
</script>

<template>
  <main class="prescription-page">

    <section class="search-section">
      <h1>Consulter une ordonnance</h1>
      <p>Saisissez le token de votre prescription.</p>

      <form @submit.prevent="chargerPrescription">
        <label for="token">Token de prescription</label>

        <input
          id="token"
          v-model="token"
          type="text"
          placeholder="Ex : 52171c64-5ff3-447b-aa32-bfc171f52162"
          required
        />

        <button type="submit" :disabled="loading">
          {{ loading ? 'Chargement...' : 'Consulter' }}
        </button>
      </form>

      <p v-if="error" class="error">{{ error }}</p>
    </section>

    <article v-if="prescription" class="prescription-card">

      <header class="prescription-header">
        <div>
          <h2>Ordonnance médicale</h2>
          <p>Document de consultation</p>
        </div>

        <span class="status-badge">Prescription enregistrée</span>
      </header>

      <section>
        <h3>Informations générales</h3>

        <div class="info-grid">
          <div>
            <span>Patient</span>
            <strong>{{ prescription.patient }}</strong>
          </div>

          <div>
            <span>Médecin prescripteur</span>
            <strong>{{ prescription.doctor }}</strong>
          </div>

          <div>
            <span>Date de création</span>
            <strong>{{ formaterDate(prescription.createdAt) }}</strong>
          </div>

          <div>
            <span>Motif de consultation</span>
            <strong>{{ prescription.reason }}</strong>
          </div>
        </div>
      </section>

      <section>
        <h3>Médicaments prescrits</h3>

        <p v-if="prescription.medications.length === 0">
          Aucun médicament enregistré.
        </p>

        <div
          v-for="(medicament, index) in prescription.medications"
          :key="index"
          class="medication-item"
        >
          <div>
            <h4>{{ index + 1 }}. {{ medicament.medicine }}</h4>
            <p>Posologie : {{ medicament.dosage }}</p>
            <p>Durée : {{ medicament.duration }} jour(s)</p>
          </div>
        </div>
      </section>

      <footer>
        Prescription générée avec MediSlot
      </footer>

    </article>
  </main>
</template>

<style scoped>
.prescription-page {
  max-width: 850px;
  margin: 40px auto;
  padding: 20px;
}

.search-section,
.prescription-card {
  background: var(--surface, #fff);
  color: var(--text, #222);
  border: 1px solid var(--border, #ddd);
  border-radius: 14px;
  padding: 25px;
  margin-bottom: 25px;
}

.search-section form {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

input {
  padding: 12px;
  border: 1px solid var(--border, #ddd);
  border-radius: 8px;
  width: 100%;
  box-sizing: border-box;
}

button {
  padding: 12px;
  border: none;
  border-radius: 8px;
  background: var(--primary, #3569cc);
  color: white;
  cursor: pointer;
}

button:disabled {
  opacity: 0.6;
  cursor: wait;
}

.error {
  color: #c0392b;
  margin-top: 15px;
}

.prescription-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 15px;
  border-bottom: 1px solid var(--border, #ddd);
  padding-bottom: 20px;
}

.status-badge {
  background: #e2f5e9;
  color: #176b38;
  padding: 7px 12px;
  border-radius: 20px;
  font-size: 12px;
}

section {
  margin-top: 25px;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.info-grid div {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.info-grid span {
  color: var(--muted, #777);
  font-size: 13px;
}

.medication-item {
  padding: 15px;
  border: 1px solid var(--border, #ddd);
  border-radius: 8px;
  margin-bottom: 12px;
}

.medication-item h4 {
  margin-top: 0;
}

footer {
  border-top: 1px solid var(--border, #ddd);
  padding-top: 15px;
  margin-top: 25px;
  text-align: center;
  color: var(--muted, #777);
  font-size: 13px;
}

@media (max-width: 600px) {
  .info-grid {
    grid-template-columns: 1fr;
  }

  .prescription-header {
    align-items: flex-start;
    flex-direction: column;
  }
}
</style>
