<script >

export default {
  data() {
    return {
      tableData: []
    }
  },
  methods:{
    loadGet(){
      this.$axios.get(this.$httpUrl+"/user/dis").then(res=>res.data).then(res=>{
        console.log(res)
      })
    },
    loadPost(){
      this.$axios.post(this.$httpUrl+"/user/listP",{}).then(res=>res.data).then(res=>{
        console.log(res)
        if(res.code==200){
          this.tableData=res.data;
        }
        else{
          alert('获取数据失败')
        }
      })
    },
    headerStyle() {
      return 'background:#f5f7fa;color:#333;font-weight:600;text-align:center'
    },

    getSexType(sex) {
      return sex === 1 ? 'primary' : 'success'
    },
    getSexText(sex) {
      return sex === 1 ? '男' : '女'
    },

    getRoleType(roleId) {
      if (roleId === 1) return 'danger'
      if (roleId === 2) return 'primary'
      return 'success'
    },
    getRoleText(roleId) {
      if (roleId === 1) return '超级管理员'
      if (roleId === 2) return '管理员'
      return '用户'
    },

    formatTime(time) {
      if (!time) return ''
      const date = new Date(time)
      return date.toLocaleString()
    }
  },
  beforeMount() {
    //this.loadGet();
    this.loadPost()
  }
};
</script>

<template>
  <div class="table-container">
    <el-table
        :data="tableData"
        border
        stripe
        highlight-current-row
        style="width: 100%"
        :header-cell-style="headerStyle">

      <el-table-column prop="id" label="ID" width="70" align="center" />

      <el-table-column prop="no" label="账号" width="120" align="center" />

      <el-table-column prop="password" label="密码" width="120" align="center"/>

      <el-table-column prop="name" label="姓名" width="120" align="center" />

      <el-table-column prop="phone" label="电话" width="140" align="center" />

      <el-table-column prop="age" label="年龄" width="80" align="center" />

      <el-table-column label="性别" width="100" align="center">
        <template slot-scope="scope">
          <el-tag :type="getSexType(scope.row.sex)">
            {{ getSexText(scope.row.sex) }}
          </el-tag>
        </template>
      </el-table-column>

      <el-table-column label="角色" width="130" align="center">
        <template slot-scope="scope">
          <el-tag :type="getRoleType(scope.row.roleId)">
            {{ getRoleText(scope.row.roleId) }}
          </el-tag>
        </template>
      </el-table-column>

      <el-table-column label="状态" width="100" align="center">
        <template slot-scope="scope">
          <el-switch
              v-model="scope.row.isValid"
              active-color="#13ce66"
              inactive-color="#ff4949"
              disabled>
          </el-switch>
        </template>
      </el-table-column>

      <el-table-column label="创建时间" width="180" align="center">
        <template slot-scope="scope">
          {{ formatTime(scope.row.createTime) }}
        </template>
      </el-table-column>

      <el-table-column label="操作" width="180" align="center">
        <el-button size="mini" type="primary">编辑</el-button>
        <el-button size="mini" type="danger">删除</el-button>
      </el-table-column>

    </el-table>
  </div>
</template>

<style>

</style>