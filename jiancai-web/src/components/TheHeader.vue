<template>
  <div class="header-box">
    <!-- 折叠按钮 -->
    <div class="collapse-box" @click="$emit('toggle-collapse')">
      <i
          :class="isCollapse ? 'el-icon-s-unfold' : 'el-icon-s-fold'"
          class="fold-icon"
      ></i>

      <!-- 动态文字 -->
      <span class="collapse-text">
        {{ isCollapse ? '展开导航' : '收起导航' }}
      </span>
    </div>

    <!-- 标题 -->
    <div class="header-title">欢迎来到物资管理系统</div>

    <!-- 用户区 -->
    <div class="user-box">
      <span class="username">王小虎</span>
      <el-dropdown trigger="click" placement="bottom-end">
        <span class="dropdown-trigger">
          <i class="el-icon-setting"></i>
        </span>
        <el-dropdown-menu slot="dropdown">
          <el-dropdown-item>个人中心</el-dropdown-item>
          <el-dropdown-item divided>退出登录</el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
    </div>
  </div>
</template>

<script>
export default {
  props: ["isCollapse"]
};
</script>

<style>
.header-box {
  width: 100%;
  height: 60px;
  display: flex;
  align-items: center;
  background-color: #ffffff;
}

.collapse-box {
  display: flex;
  align-items: center;
  cursor: pointer;
  padding: 8px 14px;
  border-radius: 6px;
  transition: all 0.2s ease;
}

.collapse-box:hover {
  background-color: #ffffff;
  color: #ffffff;
}

.fold-icon {
  font-size: 26px;   /* 原来 20 → 改成 26 */
}

.collapse-text {
  margin-left: 8px;
  font-size: 15px;
  font-weight: 500;
}

/* ===== 标题 ===== */
.header-title {
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

/* ===== 用户区 ===== */
.user-box {
  margin-left: auto;
  display: flex;
  align-items: center;
}

.username {
  margin-right: 12px;
  font-size: 14px;
}

.dropdown-trigger {
  width: 36px;
  height: 36px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 50%;
  cursor: pointer;
  transition: all 0.2s;
}

.dropdown-trigger:hover {
  background-color: rgba(0, 0, 0, 0.08);
}
</style>