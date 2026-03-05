<template>
  <el-menu
      :collapse="isCollapse"
      :collapse-transition="false"
      background-color="#e9eef3"
      text-color="#606266"
      active-text-color="#409EFF"
      default-active="1-1"
      class="menu-vertical"
  >

    <!-- 主页 -->
    <el-submenu index="1">
      <template slot="title">
        <i class="el-icon-house"></i>
        <span>主页</span>
      </template>
      <el-menu-item index="1-1">主页概览</el-menu-item>
    </el-submenu>

    <!-- 导航 1 -->
    <el-submenu index="2">
      <template slot="title">
        <i class="el-icon-menu"></i>
        <span>导航 1</span>
      </template>
      <el-menu-item index="2-1">导航 1-页面</el-menu-item>
    </el-submenu>

    <!-- 导航 2 -->
    <el-submenu index="3">
      <template slot="title">
        <i class="el-icon-document"></i>
        <span>导航 2</span>
      </template>
      <el-menu-item index="3-1">导航 2-页面</el-menu-item>
    </el-submenu>

  </el-menu>
</template>

<script>
export default {
  props: ['isCollapse']
}
</script>

<style>

/* 菜单整体 */
.menu-vertical {
  height: 100%;
  border-right: none;
}

/* 去掉可能的多余间距 */
.menu-vertical .el-menu-item,
.menu-vertical .el-submenu__title {
  white-space: nowrap;
}

</style>