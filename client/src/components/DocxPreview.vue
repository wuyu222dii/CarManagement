<template>
  <component :is="docxComponent" v-if="docxComponent && src" :src="src" />
  <p v-else-if="loadError" class="docx-error">合同预览加载失败</p>
</template>

<script>
import '@vue-office/docx/lib/v2/index.css'

export default {
  name: 'DocxPreview',
  props: {
    src: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      docxComponent: null,
      loadError: false
    }
  },
  mounted() {
    import('@vue-office/docx/lib/v2/index.js')
      .then((mod) => {
        this.docxComponent = mod.default || mod
      })
      .catch(() => {
        this.loadError = true
      })
  }
}
</script>

<style scoped>
.docx-error {
  color: #909399;
  font-size: 14px;
  padding: 12px 0;
}
</style>
