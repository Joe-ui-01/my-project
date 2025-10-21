<template>
  <div class="users">
    <div class="page-header">
      <h1>用户管理</h1>
      <el-button type="primary" @click="openAddModal">新增用户</el-button>
    </div>
    
    <div class="content">
      <el-card>
        <div slot="header" class="card-header">
          <span>用户列表</span>
          <div class="header-actions">
            <el-input placeholder="搜索用户" style="width: 200px;" v-model="searchText" />
            <el-button type="primary" icon="el-icon-search">搜索</el-button>
          </div>
        </div>
        
        <el-table :data="tableData" style="width: 100%">
          <el-table-column prop="id" label="ID" width="80" />
          <el-table-column prop="username" label="用户名" />
          <el-table-column prop="email" label="邮箱" />
          <el-table-column prop="role" label="角色" />
          <el-table-column prop="status" label="状态">
            <template slot-scope="scope">
              <el-tag :type="scope.row.status === '活跃' ? 'success' : 'info'">{{ scope.row.status }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="lastLogin" label="最后登录" />
          <el-table-column label="操作" width="180">
            <template slot-scope="scope">
              <el-button size="mini" @click="editUser(scope.row)">编辑</el-button>
              <el-button size="mini" type="danger" @click="deleteUser(scope.row)">删除</el-button>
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
        <el-form-item label="用户名">
          <el-input v-model="form.username" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" />
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="form.role" placeholder="请选择">
            <el-option label="我" value="admin" />
            <el-option label="普通用户" value="user" />
            <el-option label="编辑" value="editor" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio label="活跃">活跃</el-radio>
            <el-radio label="禁用">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
    </ModalForm>
  </div>
</template>

<script>
import ModalForm from '@/components/ModalForm.vue'
import { getUserPage, createUser, updateUser, deleteUser as delUser } from '@/api/users'

export default {
  name: 'Users',
  components: { ModalForm },
  data() {
    return {
      searchText: '',
      modalVisible: false,
      modalTitle: '新增用户',
      form: {
        username: '',
        email: '',
        role: '',
        status: '活跃'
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
        const data = await getUserPage({ pageNum: this.pagination.current, pageSize: this.pagination.size })
        this.tableData = data.records || []
        this.pagination.total = data.total || 0
      } catch (e) {
        this.$message.error(e.message || '加载用户失败')
      }
    },
    openAddModal() {
      this.modalTitle = '新增用户'
      this.form = { username: '', email: '', role: '', status: '活跃' }
      this.modalVisible = true
    },
    editUser(row) {
      this.modalTitle = '编辑用户'
      this.form = { ...row }
      this.modalVisible = true
    },
    deleteUser(row) {
      this.$confirm('确定删除该用户吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        delUser(row.id)
          .then(() => { this.$message.success('删除成功'); this.load() })
          .catch(e => this.$message.error(e.message || '删除失败'))
      })
    },
    handleConfirm() {
      const isAdd = this.modalTitle === '新增用户'
      const action = isAdd ? createUser : (data) => updateUser(data.id, data)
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
.users {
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
