<template>
  <div class="products">
    <div class="page-header">
      <h1>商品管理</h1>
      <el-button type="primary" @click="openAddModal">新增商品</el-button>
    </div>
    
    <div class="content">
      <el-card>
        <div slot="header" class="card-header">
          <span>商品列表</span>
          <div class="header-actions">
            <el-input placeholder="搜索商品" style="width: 200px;" v-model="searchText" />
            <el-button type="primary" icon="el-icon-search">搜索</el-button>
          </div>
        </div>
        
        <el-table :data="tableData" style="width: 100%">
          <el-table-column prop="id" label="ID" width="80" />
          <el-table-column prop="name" label="商品名称" />
          <el-table-column prop="category" label="分类" />
          <el-table-column prop="price" label="价格" />
          <el-table-column prop="stock" label="库存" />
          <el-table-column prop="status" label="状态" />
          <el-table-column label="操作" width="180">
            <template slot-scope="scope">
              <el-button size="mini" @click="editProduct(scope.row)">编辑</el-button>
              <el-button size="mini" type="danger" @click="deleteProduct(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>

    <!-- 新增/编辑弹窗 -->
    <ModalForm
      :visible="modalVisible"
      :title="modalTitle"
      @confirm="handleConfirm"
      @cancel="handleCancel"
    >
      <el-form :model="form" label-width="80px">
        <el-form-item label="商品名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="form.category" placeholder="请选择">
            <el-option label="电子产品" value="electronics" />
            <el-option label="服装" value="clothing" />
            <el-option label="食品" value="food" />
          </el-select>
        </el-form-item>
        <el-form-item label="价格">
          <el-input-number v-model="form.price" :min="0" />
        </el-form-item>
        <el-form-item label="库存">
          <el-input-number v-model="form.stock" :min="0" />
        </el-form-item>
      </el-form>
    </ModalForm>
  </div>
</template>

<script>
import ModalForm from '@/components/ModalForm.vue'
import { listProducts, createProduct, updateProduct, deleteProduct } from '@/api/products'

export default {
  name: 'Products',
  components: { ModalForm },
  data() {
    return {
      searchText: '',
      modalVisible: false,
      modalTitle: '新增商品',
      form: {
        name: '',
        categoryId: '',
        price: 0,
        stock: 0
      },
      tableData: [],
      pagination: { current: 1, size: 10, total: 0 }
    }
  },
  created() {
    this.load()
  },
  methods: {
    async load() {
      try {
        const data = await listProducts({ pageNum: this.pagination.current, pageSize: this.pagination.size, keyword: this.searchText })
        this.tableData = data.records || []
        this.pagination.total = data.total || 0
      } catch (e) {
        this.$message.error(e.message || '加载商品失败')
      }
    },
    openAddModal() {
      this.modalTitle = '新增商品'
      this.form = { name: '', categoryId: '', price: 0, stock: 0, status: 1 }
      this.modalVisible = true
    },
    editProduct(row) {
      this.modalTitle = '编辑商品'
      this.form = { ...row }
      this.modalVisible = true
    },
    deleteProduct(row) {
      this.$confirm('确定删除该商品吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteProduct(row.id).then(() => { this.$message.success('删除成功'); this.load() }).catch(e => this.$message.error(e.message || '删除失败'))
      })
    },
    handleConfirm() {
      const isAdd = this.modalTitle === '新增商品'
      const action = isAdd ? createProduct : (data) => updateProduct(data.id, data)
      action(this.form)
        .then(() => { this.$message.success((isAdd ? '新增' : '编辑') + '成功'); this.modalVisible = false; this.load() })
        .catch(e => this.$message.error(e.message || '操作失败'))
    },
    handleCancel() {
      this.modalVisible = false
    }
  }
}
</script>

<style lang="scss" scoped>
.products {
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
