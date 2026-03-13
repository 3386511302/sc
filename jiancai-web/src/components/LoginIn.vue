<template>
  <div class="login-container">
    <el-card class="login-box">
      <h2 class="title">系统登录</h2>

      <el-form :model="form" label-width="80px">

        <el-form-item label="账号">
          <el-input
              v-model="form.no"
              placeholder="请输入账号">
          </el-input>
        </el-form-item>

        <el-form-item label="密码">
          <el-input
              v-model="form.password"
              type="password"
              placeholder="请输入密码">
          </el-input>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" style="width:100%" @click="login">
            登录
          </el-button>
        </el-form-item>

      </el-form>
    </el-card>
  </div>
</template>

<script>
export default {
  name: "LoginIn",
  data() {
    return {
      form: {
        no: "",
        password: ""
      }
    }
  },
  methods: {
    login() {
      if (!this.form.no || !this.form.password) {
        this.$message.error("请输入账号和密码")
        return
      }

      this.$axios.post(this.$httpUrl + "/user/login", this.form, {
        headers: {'Content-Type': 'application/json'}
      })
          .then(res => res.data)
          .then(res => {
            if (res.code === 200) {
              this.$message.success("登录成功")
              sessionStorage.setItem("user", JSON.stringify(res.data))
              const user = sessionStorage.getItem("user"); // 获取到 JSON 字符串
              console.log(user);
              this.$router.push("/index")
            } else {
              this.$message.error(res.msg)
            }
          })
          .catch(error => {
            console.error(error)
            this.$message.error("请求失败")
          })
    }
  }
}
</script>

<style scoped>
.login-container {
  width: 100%;
  height: 100vh;
  background: #2d3a4b;
  display: flex;
  justify-content: center;
  align-items: center;
}

.login-box {
  width: 400px;
  padding: 30px;
}

.title {
  text-align: center;
  margin-bottom: 30px;
}
</style>