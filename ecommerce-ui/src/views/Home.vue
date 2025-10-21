<template>
  <div class="home">

    <div class="grid">
      <div class="grid-item card">
        <h3>订单总览</h3>
        <p class="muted">今日订单量</p>
        <div class="kpi">1,284</div>
      </div>
      <div class="grid-item card">
        <h3>销售额</h3>
        <p class="muted">今日销售额（元）</p>
        <div class="kpi">238,900</div>
      </div>
      <div class="grid-item card">
        <h3>新用户</h3>
        <p class="muted">今日新增</p>
        <div class="kpi">83</div>
      </div>
    </div>

  </div>
</template>

<script>
import { fetchDashboard } from '@/api/dashboard'
export default {
  name: 'Home',
  data() {
    return {
      loading: false,
      stats: null
    }
  },
  created() {
    this.load()
  },
  methods: {
    async load() {
      this.loading = true
      try {
        const data = await fetchDashboard()
        this.stats = data
      } catch (e) {
        this.$message.error(e.message || '加载失败')
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.home {
  display: flex;
  flex-direction: column;
  gap: 16px;
}


.grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 16px;
}
.grid-item { padding: 18px; }
.grid-item h3 { margin: 0 0 8px; color: #000 !important; font-weight: 800; font-size: 16px; }
.muted { color: #333 !important; margin: 0 0 8px; font-size: 14px; font-weight: 600; }
.kpi { font-size: 32px; font-weight: 900; color: #000 !important; }

</style>
