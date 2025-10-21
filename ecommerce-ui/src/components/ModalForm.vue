<template>
  <el-dialog :title="title" :visible.sync="visible" :width="width" append-to-body @close="$emit('cancel')">
    <div class="body">
      <slot />
    </div>
    <span slot="footer" class="dialog-footer">
      <el-button @click="$emit('cancel')">取 消</el-button>
      <el-button type="primary" :loading="confirmLoading" @click="$emit('confirm')">确 定</el-button>
    </span>
  </el-dialog>
</template>

<script>
export default {
  name: 'ModalForm',
  props: {
    title: { type: String, default: '编辑' },
    visible: { type: Boolean, default: false },
    width: { type: String, default: '520px' },
    confirmLoading: { type: Boolean, default: false }
  }
}
</script>

<style scoped>
.body { padding: 4px 0; }
</style>


