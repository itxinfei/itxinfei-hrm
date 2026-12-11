# SAAS IRHM 系统

## 运行

### 1. 安装 nodejs

https://nodejs.org/en/

### 2. 安装包依赖

```sh
yarn
```

### 3. 配置 API 地址

编辑文件 config/index.js

修改 `api` `upfile` 转发配置

```js
module.exports = {
  dev: {
    // Paths
    assetsSubDirectory: 'static',
    assetsPublicPath: '',
    proxyTable: {
      '/api': {
        target: 'https://mock.itxinfei.com/mock/29',
        changeOrigin: true,
        pathRewrite: {
          '^/api': ''
        }
      },
      '/upfile': {
        target: 'http://172.17.0.65/system/upfile',
        changeOrigin: true,
        pathRewrite: {
          '^/upfile': ''
        }
      }
    },
```

### 4. 运行

```sh
npm start
```

## 资源

- 前端 vue
  

- 后端 java
  

- 后端 java 配置中心
  

- UED 产品业务原型
  http://

- API 接口设计与 Mock
  https://mock.itxinfei.com/project/29/interface/api

- 持续集成 外网域名
  http://hrm.

- 代码质量分析
  

---

@心飞研究院-研发部

江苏心飞播客教育科技股份有限公司 &nbsp;版权所有 Copyright 2006-2018, All Rights Reserved
