<template>
  <div class="analysis">
    <div class="page-header">
      <h1>分析面板</h1>
    </div>

    <div class="grid">
      <div class="card" ref="ordersChart" style="height:320px"></div>
      <div class="card" ref="salesChart" style="height:320px"></div>
      <div class="card" ref="categoryChart" style="height:320px"></div>
      <div class="card" ref="usersChart" style="height:320px"></div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import { fetchDashboard } from '@/api/dashboard'

export default {
  name: 'Analysis',
  data() {
    return { stats: null }
  },
  async mounted() {
    try {
      this.stats = await fetchDashboard()
      this.initCharts()
    } catch (e) {
      this.$message.error(e.message || '加载数据失败')
    }
  },
  methods: {
    initCharts() {
      // 生成演示数据（可改为后端返回时间序列）
      const days = Array.from({ length: 7 }).map((_, i) => `D${i+1}`)
      const orders = days.map((_, i) => Math.round(80 + Math.random() * 60))
      const sales = days.map((_, i) => Math.round(20000 + Math.random() * 15000))
      const users = days.map((_, i) => Math.round(30 + Math.random() * 40))

      const ordersChart = echarts.init(this.$refs.ordersChart)
      ordersChart.setOption({
        title: { text: '近7日订单趋势' },
        xAxis: { type: 'category', data: days },
        yAxis: { type: 'value' },
        series: [{ type: 'line', data: orders, smooth: true }]
      })

      const salesChart = echarts.init(this.$refs.salesChart)
      salesChart.setOption({
        title: { text: '近7日销售额（元）' },
        xAxis: { type: 'category', data: days },
        yAxis: { type: 'value' },
        series: [{ type: 'bar', data: sales }]
      })

      const categoryChart = echarts.init(this.$refs.categoryChart)
      categoryChart.setOption({
        title: { text: '品类占比' },
        tooltip: { trigger: 'item' },
        series: [{
          type: 'pie', radius: '60%',
          data: [
            { name: '电子产品', value: 48 },
            { name: '服装鞋帽', value: 28 },
            { name: '食品饮料', value: 24 }
          ]
        }]
      })

      const usersChart = echarts.init(this.$refs.usersChart)
      usersChart.setOption({
        title: { text: '近7日新用户' },
        xAxis: { type: 'category', data: days },
        yAxis: { type: 'value' },
        series: [{ type: 'line', data: users, smooth: true }]
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.analysis {
  .page-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 16px;
    h1 { margin: 0; color: #000 !important; font-weight: 800; }
  }
  .grid {
    display: grid;
    grid-template-columns: repeat(2, minmax(0, 1fr));
    gap: 16px;
  }
  .card {
    background: #fff; border: 1px solid var(--border-color); border-radius: 10px; padding: 8px;
  }
}
</style>


