<template>
  <el-card class="user-info-card">
    <div slot="header" class="card-header">
      <span>个人信息</span>
      <el-button type="primary" size="mini" @click="centerDialogVisible = true">编辑资料</el-button>
    </div>

    <el-descriptions :column="2" border>
      <el-descriptions-item label="账号"><i class="el-icon-user"></i> {{ form.no }}</el-descriptions-item>
      <el-descriptions-item label="姓名"><i class="el-icon-edit"></i> {{ form.name }}</el-descriptions-item>
      <el-descriptions-item label="年龄"><i class="el-icon-s-custom"></i> {{ form.age }}</el-descriptions-item>
      <el-descriptions-item label="性别"><i class="el-icon-s-promotion"></i> {{ getSexText(form.sex) }}</el-descriptions-item>
      <el-descriptions-item label="电话"><i class="el-icon-phone"></i> {{ form.phone }}</el-descriptions-item>
      <el-descriptions-item label="身份"><i class="el-icon-s-check"></i> {{ getRoleText(form.roleId) }}</el-descriptions-item>
      <el-descriptions-item label="密码"><i class="el-icon-lock"></i> {{ form.password }}</el-descriptions-item>
    </el-descriptions>

    <!-- 编辑资料 -->
    <el-dialog title="编辑资料" :visible.sync="centerDialogVisible" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="form.password"></el-input>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input v-model="form.age"></el-input>
        </el-form-item>
        <el-form-item label="性别" prop="sex">
          <el-radio-group v-model="form.sex">
            <el-radio label="1">男</el-radio>
            <el-radio label="0">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="form.phone"></el-input>
        </el-form-item>
      </el-form>

      <span slot="footer" class="dialog-footer">
        <el-button @click="centerDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </span>
    </el-dialog>
  </el-card>
</template>

<script>
export default {
  name: "TheHome",
  data() {
    let checkAge = (rule, value, callback) => {
      if (value > 150) callback(new Error('年龄输入过大'))
      else callback()
    }

    return {
      centerDialogVisible: false,
      form: JSON.parse(sessionStorage.getItem("user")) || {},
      rules: {
        name: [{required: true, message: '请输入名字', trigger: 'blur'}],
        password: [
          {required: true, message: '请输入密码', trigger: 'blur'},
          {min: 3, max: 8, message: '长度在3到8个字符', trigger: 'blur'}
        ],
        age: [
          {required: true, message: '请输入年龄', trigger: 'blur'},
          {pattern: /^[1-9]\d*$/, message: '年龄必须为正整数', trigger: 'blur'},
          {validator: checkAge, trigger: 'blur'}
        ],
        phone: [
          {required: true, message: '手机号不能为空', trigger: 'blur'},
          {pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur'}
        ]
      }
    }
  },
  methods: {
    getSexText(sex) {
      return sex === 1 ? '男' : '女'
    },
    getRoleText(roleId) {
      if (roleId === 1) return '超级管理员'
      if (roleId === 2) return '管理员'
      return '普通用户'
    },
    save() {
      this.$refs.formRef.validate(valid => {
        if (!valid) {
          this.$message.error('请检查表单填写！');
          return;
        }

        this.$axios.post(this.$httpUrl + "/user/saveOrMod", this.form)
            .then(res => res.data)
            .then(res => {
              if (res.code === 200) {
                this.$message.success('保存成功');
                sessionStorage.setItem("user", JSON.stringify(this.form));
                this.centerDialogVisible = false;
              } else {
                this.$message.error(res.msg || '保存失败');
              }
            })
            .catch(() => this.$message.error('请求失败'));
      })
    }
  }
}
</script>

<style scoped>
.user-info-card {
  max-width: 800px;
  margin: 20px auto;
}

.card-header {
  display: flex;
  justify-content: space-between;
  font-weight: bold;
  font-size: 16px;
}

.dialog-footer {
  text-align: right;
}
</style>