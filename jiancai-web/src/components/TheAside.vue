<template>
  <el-menu
      :collapse="isCollapse"
      :collapse-transition="false"
      background-color="#e9eef3"
      text-color="#606266"
      active-text-color="#409EFF"
      default-active="/home"
      class="menu-vertical"
      router
  >


    <el-menu-item index="/home">
      <i class="el-icon-house"></i>
      <span slot="title">主页</span>
    </el-menu-item>

    <el-submenu index="2">
      <template slot="title">
        <i class="el-icon-menu"></i>
        <span>导航1</span>
      </template>
      <el-menu-item index="/page1">导航1页面</el-menu-item>
    </el-submenu>


    <el-submenu index="3">
      <template slot="title">
        <i class="el-icon-document"></i>
        <span>导航2</span>
      </template>
      <el-menu-item index="/page2">导航2页面</el-menu-item>
    </el-submenu>

  </el-menu>
</template>

<script>
export default {
  props: ['isCollapse']
}
</script>

<style>


.menu-vertical {
  height: 100vh;
  border-right: none;
}


.menu-vertical .el-menu-item,
.menu-vertical .el-submenu__title {
  white-space: nowrap;
}

</style>