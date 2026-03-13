<template>
  <el-container style="height: 100%">

    <el-aside :width="isCollapse ? '64px' : '200px'" class="aside" style="height: 100%">
      <TheAside :is-collapse="isCollapse" />
    </el-aside>

    <el-container style="height: 100%">

      <!-- header -->
      <el-header style="text-align: right; font-size: 12px; height: 60px; margin-bottom: 5px">
        <TheHeader
            :is-collapse="isCollapse"
            @toggle-collapse="isCollapse = !isCollapse"
        />
      </el-header>

      <!-- main -->
      <el-main style="height: calc(100% - 80px)">
        <router-view v-slot="{ Component }">
          <component :is="Component || TheMain" />
        </router-view>
      </el-main>

    </el-container>

  </el-container>
</template>

<script>
import TheAside from "@/components/TheAside.vue";
import TheHeader from "@/components/TheHeader.vue";
import TheMain from "@/components/TheMain.vue";

export default {
  components: { TheMain, TheHeader, TheAside },
  data() {
    return {
      isCollapse: false
    };
  }
};
</script>

<style>
.el-container .el-header {
  background-color: #ffffff;
  color: #333;
  line-height: 80px;
  padding: 0;
}

.el-container .el-main {
  background-color: #ffffff;
  padding: 0;
}

.el-aside {
  background-color: #ffffff;
  display: flex;
  flex-direction: column;
}
</style>