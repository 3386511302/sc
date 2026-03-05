<template>
  <div id="app">
    <TheIndex></TheIndex>
  </div>
</template>

<script>

import TheIndex from "@/components/TheIndex.vue";

export default {
  name: 'App',
  components: {
    TheIndex
  }
}
</script>

<style>
html, body, #app {
  height: 100%;
  margin: 0;
}
</style>
