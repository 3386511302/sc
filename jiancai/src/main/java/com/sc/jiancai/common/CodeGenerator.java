package com.sc.jiancai.common;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.util.Collections;

public class CodeGenerator {

    public static void main(String[] args) {

        // 1️⃣ 数据库配置
        String url = "jdbc:mysql://localhost:3306/jiancai"
                + "?useUnicode=true"
                + "&characterEncoding=utf8"
                + "&serverTimezone=Asia/Shanghai"
                + "&useSSL=false";

        String username = "root";
        String password = "123456";

        FastAutoGenerator.create(url, username, password)

                // ================= 全局配置 =================
                .globalConfig(builder -> {
                    builder
                            .author("sc")
                            .disableOpenDir()
                            .fileOverride()   // ⚠️ 允许覆盖旧文件
                            .outputDir(System.getProperty("user.dir")
                                    + "/src/main/java");
                })

                // ================= 包配置 =================
                .packageConfig(builder -> {
                    builder
                            .parent("com.sc.jiancai")
                            .entity("entity")
                            .mapper("mapper")
                            .service("service")
                            .serviceImpl("service.impl")
                            .controller("controller")
                            .pathInfo(Collections.singletonMap(
                                    OutputFile.xml,
                                    System.getProperty("user.dir")
                                            + "/src/main/resources/mapper"
                            ));
                })

                // ================= 策略配置 =================
                .strategyConfig(builder -> {

                    builder.addInclude(
                            "user",
                            "role",
                            "warehouse",
                            "material_category",
                            "material",
                            "material_in",
                            "material_out",
                            "operation_log",
                            "stock_check"
                    );

                    // ---------- Entity ----------
                    builder.entityBuilder()
                            .enableLombok()
                            .enableTableFieldAnnotation()
                            .enableChainModel()
                            .enableRemoveIsPrefix()
                            .formatFileName("%s")
                            .enableFileOverride();

                    // ---------- Mapper ----------
                    builder.mapperBuilder()
                            .enableMapperAnnotation()
                            .enableBaseResultMap()
                            .enableBaseColumnList()
                            .enableFileOverride();

                    // ---------- Service ----------
                    builder.serviceBuilder()
                            .formatServiceFileName("%sService")
                            .formatServiceImplFileName("%sServiceImpl")
                            .enableFileOverride();

                    // ---------- Controller ----------
                    builder.controllerBuilder()
                            .enableRestStyle()
                            .enableHyphenStyle()
                            .enableFileOverride();
                })

                // 模板引擎
                .templateEngine(new FreemarkerTemplateEngine())

                // 执行
                .execute();
    }
}