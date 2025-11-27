<script setup>
import { ref } from 'vue'

const message = ref('欢迎使用 Vue3 + Vite4 + Element Plus!')
const date = ref('')
</script>

<template>
  <div class="app-container">
    <el-container>
      <el-header>
        <h1>Vue3 + Vite4 + Element Plus 项目</h1>
      </el-header>
      <el-main>
        <el-card class="box-card">
          <template #header>
            <div class="card-header">
              <span>Element Plus 示例</span>
            </div>
          </template>
          
          <el-alert
            :title="message"
            type="success"
            :closable="false"
            show-icon
            style="margin-bottom: 20px"
          />
          
          <el-space wrap>
            <el-button type="primary">主要按钮</el-button>
            <el-button type="success">成功按钮</el-button>
            <el-button type="info">信息按钮</el-button>
            <el-button type="warning">警告按钮</el-button>
            <el-button type="danger">危险按钮</el-button>
          </el-space>
          
          <el-divider />
          
          <el-input
            v-model="message"
            placeholder="请输入内容"
            style="width: 300px; margin-bottom: 20px"
          />
          
          <el-date-picker
            v-model="date"
            type="date"
            placeholder="选择日期"
            style="width: 300px"
          />
        </el-card>
      </el-main>
    </el-container>
  </div>
</template>

<style scoped>
.app-container {
  height: 100vh;
}

.el-header {
  background-color: #409eff;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
}

.el-header h1 {
  margin: 0;
  font-size: 24px;
}

.el-main {
  padding: 20px;
  background-color: #f5f7fa;
}

.box-card {
  max-width: 800px;
  margin: 0 auto;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
  font-size: 18px;
}
</style>
