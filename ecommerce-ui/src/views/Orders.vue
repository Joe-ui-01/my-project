<template>
  <div class="orders">
    <div class="page-header">
      <h1>订单管理</h1>
      <el-button type="primary" @click="refreshOrders">刷新</el-button>
    </div>
    
    <div class="content">
      <el-card>
        <div slot="header" class="card-header">
          <span>订单列表</span>
          <div class="header-actions">
            <el-select v-model="statusFilter" placeholder="订单状态" style="width: 120px;">
              <el-option label="全部" value="" />
              <el-option label="待处理" value="pending" />
              <el-option label="已发货" value="shipped" />
              <el-option label="已完成" value="completed" />
            </el-select>
            <el-button type="primary" icon="el-icon-search">筛选</el-button>
          </div>
        </div>
        
        <el-table :data="tableData" style="width: 100%">
          <el-table-column prop="id" label="订单号" width="120" />
          <el-table-column prop="customer" label="客户" />
          <el-table-column prop="product" label="商品" />
          <el-table-column prop="amount" label="金额" />
          <el-table-column prop="status" label="状态">
            <template slot-scope="scope">
              <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" />
          <el-table-column label="操作" width="180">
            <template slot-scope="scope">
              <el-button size="mini" @click="viewOrder(scope.row)">查看</el-button>
              <el-button size="mini" type="success" @click="processOrder(scope.row)">处理</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>
  </div>
</template>

<script>
import { listOrders, updateOrderStatus, deleteOrder } from '@/api/orders'
export default {
  name: 'Orders',
  data() {
    return {
      statusFilter: '',
      tableData: [],
      pagination: { current: 1, size: 10, total: 0 }
    }
  },
  created() { this.load() },
  methods: {
    getStatusType(status) {
      const typeMap = {
        '待处理': 'warning',
        '已发货': 'primary',
        '已完成': 'success'
      }
      return typeMap[status] || 'info'
    },
    viewOrder(row) {
      this.$message.info('查看订单详情')
    },
    processOrder(row) {
      updateOrderStatus(row.id, 3)
        .then(() => { this.$message.success('订单处理成功'); this.load() })
        .catch(e => this.$message.error(e.message || '处理失败'))
    },
    refreshOrders() {
      this.load()
    },
    async load() {
      try {
        const data = await listOrders({ page: this.pagination.current, size: this.pagination.size })
        this.tableData = data.records || []
        this.pagination.total = data.total || 0
      } catch (e) {
        this.$message.error(e.message || '加载订单失败')
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.orders {
  .page-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 16px;
    h1 { margin: 0; color: #000 !important; font-weight: 800; }
  }
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    span { color: #000 !important; font-weight: 700; }
  }
  .header-actions {
    display: flex;
    gap: 8px;
  }
}
</style>
