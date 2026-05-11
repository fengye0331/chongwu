<script setup>
import { ref } from 'vue'
import { WarningFilled } from '@element-plus/icons-vue'

import { roleList } from '@/utils/role'
import { useMenusVersion } from '@/store'
import { updateAPI } from '@/api/list'
import projectConfig from '@/utils/project'

const menusVersionStore = useMenusVersion()

// 角色
const seletedTableName = ref(roleList[0].tableName)
// 切换角色 --> 切换菜单
function menuChange() {
  let menus = JSON.parse(localStorage.getItem('menus'))
  let backMenu = menus.find(item => item.tableName == seletedTableName.value).backMenu
  roleMenu.value = backMenu
}

// 树形数据 == backMenu
const roleMenu = ref([])
menuChange()

// 重置事件
const reset = () => {
  menuChange()

  ElMessage.success('重置成功')
}

// 保存事件
const save = async () => {
  let menus = JSON.parse(localStorage.getItem('menus'))
  let index = menus.findIndex(item => item.tableName == seletedTableName.value)
  menus[index].backMenu = roleMenu.value
  let menujson = JSON.stringify(menus)

  // 更新localStorage 和 远程menus
  await updateAPI('menu', {
    id: 1,
    menujson,
  })
  localStorage.setItem('menus', menujson)

  // 刷新左侧菜单
  let sessionTable = localStorage.getItem('sessionTable')
  if (sessionTable == seletedTableName.value) {
    localStorage.setItem('roleMenu', JSON.stringify(roleMenu.value))
    menusVersionStore.update()
  }

  ElMessage.success('保存成功')
}

// 点击事件 --> 修改名称和权限
const dialogVisible = ref(false)
const dialogTitle = ref('权限和名称修改')
const form = ref({
  menu: '',
  buttons: [],
  allButtons: [],
})
const nodeClickEvent = (event, menuItem) => {
  dialogVisible.value = true
  form.value = menuItem
  dialogTitle.value = menuItem.tableName
    ? menuItem.menu + '-权限和名称-修改'
    : menuItem.menu + '-名称-修改'
}

// 导出
function exportMenu() {
  let menus = localStorage.getItem('menus')
  if (!menus) {
    ElMessage.warning('没有可导出的菜单数据')
    return
  }
  
  try {
    // 生成日期字符串 YYYYMMDD
    const now = new Date()
    const year = now.getFullYear()
    const month = String(now.getMonth() + 1).padStart(2, '0')
    const day = String(now.getDate()).padStart(2, '0')
    const dateStr = year + month + day
    
    // 生成文件名：项目名+日期
    const fileName = projectConfig.projectName + '-' + dateStr + '-菜单.json'
    
    const blob = new Blob([menus], { type: 'application/json;charset=utf-8' })
    const link = document.createElement('a')
    link.href = URL.createObjectURL(blob)
    link.download = fileName
    link.click()
    URL.revokeObjectURL(link.href)
    
    ElMessage.success('导出成功')
  } catch (error) {
    ElMessage.error('导出失败：数据格式错误')
    console.error('导出错误:', error)
  }
}

// 导入
function importMenu() {
  // 创建隐藏的文件输入框
  const input = document.createElement('input')
  input.type = 'file'
  input.accept = '.json'
  input.style.display = 'none'
  
  input.onchange = async (event) => {
    const file = event.target.files[0]
    if (!file) {
      return
    }
    
    // 验证文件类型
    if (!file.name.endsWith('.json')) {
      ElMessage.error('请选择 JSON 格式的文件')
      return
    }
    
    try {
      // 读取文件内容
      const text = await file.text()
      
      // 更新 localStorage
      localStorage.setItem('menus', text)
      
      // 刷新当前菜单显示
      menuChange()
      
      ElMessage.success('导入成功！请点击"保存"按钮将数据同步到服务器')
    } catch (error) {
      ElMessage.error('导入失败：' + (error.message || '未知错误'))
      console.error('导入错误:', error)
    } finally {
      // 清理
      document.body.removeChild(input)
    }
  }
  
  // 添加到页面并触发点击
  document.body.appendChild(input)
  input.click()
}
</script>

<template>
  <div class="custom-menu-page">
    <!-- 表头操作 -->
    <div class="header">
      <el-select v-model="seletedTableName" @change="menuChange">
        <el-option
          v-for="item in roleList"
          :key="item.tableName"
          :label="item.roleName"
          :value="item.tableName"
        />
      </el-select>
      <div class="btn-wrapper">
        <el-button icon="Refresh" @click="reset">重置</el-button>
        <el-button icon="CircleCheck" @click="save">保存</el-button>
        <el-button icon="Download" @click="exportMenu">导出</el-button>
        <el-button icon="Upload" @click="importMenu">导入</el-button>
      </div>
    </div>

    <!-- 内容区域：左右布局 -->
    <div class="content-layout">
      <!-- 左侧：菜单树 -->
      <div class="left-section">
        <el-tree
          :data="roleMenu"
          :props="{
            label: 'menu',
            children: 'child',
          }"
          draggable
          @node-contextmenu="nodeClickEvent"
        />
      </div>

      <!-- 右侧：操作提示 -->
      <div class="right-section">
        <div class="custom-alert custom-alert-warning">
          <div class="custom-alert-icon">
            <el-icon><WarningFilled /></el-icon>
          </div>
          <div class="custom-alert-content">
            <div class="custom-alert-title">操作提示</div>
            <div class="custom-alert-description">
              <div class="alert-item">1. 通过拖拽菜单【调整顺序】</div>
              <div class="alert-item">2. 右键修改【名称】和【权限】</div>
              <div class="alert-item">3. 如果父级菜单只有一个子菜单,只显示子菜单</div>
              <div class="alert-item">4. 如果父级菜单没有子菜单,不显示</div>
              <div class="alert-item">5. 第三层菜单、不显示，由此可隐藏【菜单列表】</div>
              <div class="alert-item">6. 编辑（或者 导入）后，需要点击保存后才会生效</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 权限和名称的修改弹框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" class="yy-dialog">
      <el-form :model="form" label-width="120px" @submit.prevent>
        <el-form-item label="名称">
          <el-input v-model="form.menu" />
        </el-form-item>
        <el-form-item label="权限" v-if="form.buttons">
          <el-checkbox-group v-model="form.buttons">
            <el-checkbox v-for="item in form.allButtons" :label="item" :value="item" />
          </el-checkbox-group>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>

<style lang="scss">
.custom-menu-page {
  position: relative;

  .header {
    display: flex;
    justify-content: space-between;
    margin-bottom: 10px;
    .el-select {
      width: 160px;
    }
  }
  .btn-wrapper {
    display: flex;
  }

  .content-layout {
    display: flex;
    gap: 20px;
    align-items: flex-start;
  }

  .left-section {
    flex: 1;
    min-width: 0;
  }

  .right-section {
    flex: 1;
    min-width: 0;
    
    .custom-alert {
      position: sticky;
      top: 20px;
    }
  }

  .custom-alert {
    display: flex;
    align-items: flex-start;
    padding: 16px 20px;
    border-radius: 4px;
    border: 1px solid;
    background-color: #fdf6ec;
    border-color: #faecd8;
  }

  .custom-alert-warning {
    background-color: #fdf6ec;
    border-color: #faecd8;
    color: #e6a23c;
  }

  .custom-alert-icon {
    font-size: 20px;
    margin-right: 14px;
    margin-top: 2px;
    flex-shrink: 0;
  }

  .custom-alert-content {
    flex: 1;
    min-width: 0;
  }

  .custom-alert-title {
    font-size: 16px;
    font-weight: 600;
    margin-bottom: 12px;
    color: #e6a23c;
  }

  .custom-alert-description {
    font-size: 14px;
    color: #e6a23c;
    line-height: 1.8;
  }

  .alert-item {
    margin-bottom: 8px;
    
    &:last-child {
      margin-bottom: 0;
    }
  }
}

/* 响应式处理 */
@media (max-width: 768px) {
  .custom-menu-page {
    .content-layout {
      flex-direction: column;
    }

    .right-section {
      flex: 1;
      width: 100%;
      
      .custom-alert {
        position: static;
      }
    }
  }
}
</style>
