<script >

export default {
  data() {
    let checkAge = (rule, value, callback) => {
      if (value > 150) {
        callback(new Error('年龄输入过大'));
      } else {
        callback();
      }
    };
    let checkDuplicate = (rule, value, callback) => {
      if (this.form.id) {
        return callback();
      }
      this.$axios.get(this.$httpUrl+"/user/findByNo?no="+this.form.no).then(res=>{
        if(res.code==200){
          callback()
        }else{
          callback(new Error('账号已经存在'));
        }
      });
    };
    return {
      tableData: [],
      pageSize:10,
      pageNo:1,
      total:0,
      name:'',
      sex:'',
      sexs:[
        {
          value:1,
          label:'男'
        },
        {
          value:0,
          label:'女'
        }
      ],
      centerDialogVisible:false,
      form:{
        id:'',
        name:'',
        no:'',
        password:'',
        sex:'0',
        phone:'',
        age:'',
        roleId:'3'
      },
      rules: {
        no: [
          { required: true, message: '请输入账号', trigger: 'blur' },
          { min: 3, max: 8, message: '长度在 3 到 8 个字符', trigger: 'blur' },
          { validator: checkDuplicate, trigger: 'blur' }
        ],
        name: [
          { required: true, message: '请输入名字', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 3, max: 8, message: '长度在 3 到 8 个字符', trigger: 'blur' }
        ],
        age: [
          { required: true, message: '请输入年龄', trigger: 'blur' },
          { min: 1, max: 3, message: '长度在 1 到 3 个字符', trigger: 'blur' },
          { pattern: /^[1-9]\d*$/, message: '年龄必须为正整数字', trigger: 'blur' },
          { validator: checkAge, trigger: 'blur' }
        ],
        phone: [
          { required: true, message: '手机号不能为空', trigger: 'blur' },
          { pattern: /^1[3|4|5|6|7|8|9][0-9]\d{8}$/, message: '请输入正确的手机号码', trigger: 'blur' }
        ]
      }
    }
  },
  methods:{
    handleSizeChange(val) {
      console.log(`每页 ${val} 条`);
      this.pageNo=1;
      this.pageSize = val;
      this.loadPost();
    },
    handleCurrentChange(val) {
      console.log(`当前页: ${val}`);
      this.pageNo = val;
      this.loadPost();
    },
    loadGet(){
      this.$axios.get(this.$httpUrl+"/user/dis").then(res=>res.data).then(res=>{
        console.log(res)
      })
    },
    loadPost(){
      this.$axios.post(this.$httpUrl+"/user/listPage",{
        pageSize:this.pageSize,
        pageNo:this.pageNo,
        param:{
          name:this.name,
          sex:this.sex
        }
      }).then(res=>res.data).then(res=>{
        console.log(res)
        if(res.code==200){
          this.tableData=res.data;
          this.total=res.total;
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
    },
    resetParam(){
      this.sex=''
      this.name=''
    },
    add(){
      this.centerDialogVisible=true
      this.$nextTick(()=>{
        this.resetForm()
      })
    },
    mod(row){

      this.centerDialogVisible=true
      this.$nextTick(()=>{
        this.form.id=row.id
        this.form.no=row.no
        this.form.password=''
        this.form.name=row.name
        this.form.sex=row.sex+''
        this.form.phone=row.phone
        this.form.age=row.age+''
        this.form.roleId=row.roleId
      })
    },
    del(id) {
      this.$axios.delete(this.$httpUrl + "/user/delete/" + id)
          .then(res => res.data)
          .then(res => {
            console.log(res)
            if (res.code === 200) {
              this.$message.success("删除成功！")
              this.loadPost()
            } else {
              this.$message.error("删除失败！")
            }
          })
          .catch(error => {
            this.$message.error("请求失败，请重试！")
            console.error("接口请求错误：", error)
          })
    },
    save() {
      this.$refs.form.validate((valid) => {

        if (!valid) {
          console.log('error submit!!');
          this.$message.error('表单填写有误，请检查！');
          return;
        }

        this.$axios.post(this.$httpUrl + "/user/saveOrMod", this.form)
            .then(res => res.data)
            .then(res => {
              console.log(res);
              if (res.code === 200) {
                this.$message.success('操作成功！');
                this.centerDialogVisible = false;
                this.loadPost();
                this.resetForm();
              } else {
                this.$message.error('操作失败！');
              }
            })
            .catch(error => {
              this.$message.error('请求失败，请重试！');
              console.error('接口请求错误：', error);
            });
      });
    },
    resetForm() {
      this.$refs.form.resetFields();
    },
  },
  beforeMount() {
    this.loadPost()
  }
};
</script>

<template>
  <div class="table-container" style="margin-bottom: 5px">
    <div style="margin-bottom: 5px;">
      <el-input v-model="name" placeholder="请输入名字" style="width: 200px" @keyup.enter.native="loadPost">
      </el-input>
      <el-select v-model="sex" filterable placeholder="请选择性别" style="width: 120px ;margin-left: 5px " >
        <el-option
            v-for="item in sexs"
            :key="item.value"
            :label="item.label"
            :value="item.value">
        </el-option>
      </el-select>
      <el-button type="primary" style="margin-left: 5px" icon="el-icon-search" @click="loadPost" >查询</el-button>
      <el-button type="danger" style="margin-left: 5px" icon="el-icon-refresh" @click="resetParam">重置</el-button>
      <el-button type="success" style="margin-left: 5px" icon="el-icon-plus" @click="add">新增</el-button>
    </div>
    <el-table
        :data="tableData"
        border
        stripe
        highlight-current-row
        style="width: 100%"
        :header-cell-style="headerStyle">

      <el-table-column prop="id" label="ID" width="70" align="center" />

      <el-table-column prop="name" label="姓名" width="120" align="center" />

      <el-table-column prop="no" label="账号" width="120" align="center" />

      <el-table-column prop="password" label="密码" width="120" align="center"/>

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

      <el-table-column label="创建时间" width="180" align="center">
        <template slot-scope="scope">
          {{ formatTime(scope.row.createTime) }}
        </template>
      </el-table-column>

      <el-table-column label="操作" width="180" align="center">
        <template slot-scope="scope">
          <el-button size="small" type="success" @click="mod(scope.row)">编辑</el-button>
          <el-popconfirm title="确定删除吗？" @confirm="del(scope.row.id)">
            <el-button slot="reference" size="small" type="danger" style="margin-left: 5px">删除</el-button>
          </el-popconfirm>
        </template>
      </el-table-column>

    </el-table>
    <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="pageNo"
        :page-sizes="[2, 5, 10, 20]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total">
    </el-pagination>
    <el-dialog
        title="提示"
        :visible.sync="centerDialogVisible"
        center
        width="30%">

      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="姓名" prop="name">
          <el-col :span="20">
            <el-input v-model="form.name"></el-input>
          </el-col>
        </el-form-item>
        <el-form-item label="账号" prop="no">
          <el-col :span="20">
            <el-input v-model="form.no"></el-input>
          </el-col>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-col :span="20">
            <el-input v-model="form.password"></el-input>
          </el-col>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-col :span="20">
            <el-input v-model="form.age"></el-input>
          </el-col>
        </el-form-item>
        <el-form-item label="性别" prop="sex">
          <el-radio-group v-model="form.sex">
            <el-radio label="1">男</el-radio>
            <el-radio label="0">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-col :span="20">
            <el-input v-model="form.phone"></el-input>
          </el-col>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="centerDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<style>

</style>