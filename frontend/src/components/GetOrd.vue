<script setup lang="ts">
import {ref, onMounted} from 'vue';
import {api} from '../api';
import { consul, type Professional } from '../types';
import { searchProfessionals} from '../services/practitionersService';
import { Place } from '../geo';

interface Ord {
    id: number;
    patient: string;
    reason?: string;
    doc: string;
    consuls: consul[]
  }

const state = {
    q: '',
    city: '',
    specialty: '',
    page: 0,
    size: 6,
    place: null as Place | null,
    radiusKm: 5,
  };

const code = ref('');
let consuls = ref<consul[]>([]);
const message = ref('');
const reason = ref('');
const doc = ref('')
let docs = ref<Professional[]>([]);
let searchPro = searchProfessionals(state);

function addRow() {
  consuls.value.push({
    medicine: '',
    dosage: '',
    duration: 0
  });
}

async function charger() {
  docs.value = (await searchPro).items;
}

function deleteRow(index: number) {
  consuls.value.splice(index, 1);
}

async function enregistrer() {
  try {
    const corps: {
      patient: string;
      reason?: string;
      doctor: string;
      medications: consul[]
    } = {patient: code.value, reason: reason.value, doctor: doc.value, medications: consuls.value};
    await api<Ord>('/prescriptions', {
      method: 'POST',
      body: JSON.stringify(corps),
    });
    message.value = 'Nouvel Ordonnance enregistrée';
  } catch (e) {
    message.value = e instanceof Error ? e.message : String(e);
  }
}

onMounted(async () => {
  charger();
});
</script>
<template>
  <div>
    <h2>Voir une Ordonnance</h2>
    <form class="auth-form" @submit.prevent="enregistrer">
      <label>Code<input v-model="code" maxlength="120" required /></label>
      <button class="primary" type="submit">Enregistrer</button>
      <div v-if="reason">
        <label>Motifs de consultation<input v-model="reason" required /></label>
        <label>Médecin Prescripteur 
          <select v-model="doc" required>
            <option v-for="d in docs" :value="d.name" >{{ d.name }}</option>
          </select>
        </label>
  
        <table>
          <thead>
            <tr>
              <th>Médicament</th>
              <th>Posologie</th>
              <th>Durée</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="(medicament, index) in consuls" :key="index">
              <td>
                <input v-model="medicament.medicine" placeholder="Médicament">
              </td>
              <td>
                <input v-model="medicament.dosage" placeholder="Posologie">
              </td>
              <td>
                <input v-model="medicament.duration" placeholder="Durée"> jours
              </td>
              <td>
                <button @click="deleteRow(index)">Supprimer🚮</button>
              </td>
            </tr>
          </tbody>
        </table>
        <button @click="addRow">+ Ajouter un médicament</button>
      </div>
    </form>
    <!-- <p class="subtle">{{ message }}</p> -->
  </div>
</template>
