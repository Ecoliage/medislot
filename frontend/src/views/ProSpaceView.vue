<script setup lang="ts">
import {ref} from 'vue';
import NewOrd from '../components/NewOrd.vue';
import GetOrd from '../components/GetOrd.vue';
import {useSession} from '../stores/session.ts';

const props = defineProps<{onglet?: string}>();
const session = useSession();
const courant = ref<string>(props.onglet || (session.user ? 'ord' : 'compte'));
</script>
<template>
  <section class="main">
    <div class="section-title">
      <div>
        <h1>ESPACE PRO</h1>
      </div>
    </div>
    <nav class="pagination" aria-label="Espace patient">
      <button :disabled="courant === 'ord'" @click="courant = 'ord'">Nouvel Ordonnance</button>
      <button :disabled="courant === 'get'" @click="courant = 'get'">Voir une Ordonnance</button>
    </nav>
    <NewOrd v-if="courant === 'ord'" />
    <GetOrd v-else-if="courant === 'get'" />
  </section>
</template>
