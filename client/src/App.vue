<template>
  <div id="app">
    <transition name="router-fade" mode="out-in">
      <router-view/>
    </transition>
  </div>
</template>

<script>
export default {
  name: 'app'
}
</script>

<style>
.router-fade-enter-active,
.router-fade-leave-active {
  transition: opacity 0.25s ease;
}

.router-fade-enter,
.router-fade-leave-to {
  opacity: 0;
}
</style>
