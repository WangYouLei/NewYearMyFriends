# 马年祝福生成系统

一个基于Spring Boot + Vue 3 + AI的智能马年祝福生成系统。

## 技术栈

### 后端
- Spring Boot 3.2.0
- MyBatis Plus 3.5.5
- Spring AI Alibaba (通义千问)
- MySQL 8.0+
- JDK 17+

### 前端
- Vue 3.4.0
- Vite 5.0
- Axios
- 霞鹜文楷字体

## 功能特性

- 根据姓名智能生成个性化马年祝福语
- 支持基于昵称和关系的定制化祝福
- 自动保存祝福语并统计访问次数
- 现代化东方美学风格UI设计
- 响应式布局，支持PC和移动端

## 快速开始

### 1. 数据库配置

创建数据库并执行SQL脚本：

```bash
mysql -u root -p < backend/src/main/resources/sql/init.sql
```

### 2. 后端配置

修改 `backend/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/newyear_blessing
    username: your_username
    password: your_password

  ai:
    alibaba:
      api-key: your_dashscope_api_key
```

申请API密钥：https://dashscope.aliyun.com/

### 3. 启动后端

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

后端将在 http://localhost:8080 启动

### 4. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端将在 http://localhost:3000 启动

## 项目结构

```
NewYearMyFriends/
├── backend/                    # 后端项目
│   ├── src/main/java/
│   │   └── com/newyear/blessing/
│   │       ├── controller/    # 控制器
│   │       ├── service/       # 业务层
│   │       ├── mapper/        # 数据访问层
│   │       ├── entity/        # 实体类
│   │       ├── dto/           # 数据传输对象
│   │       ├── config/        # 配置类
│   │       └── common/        # 公共类
│   └── src/main/resources/
│       ├── application.yml    # 配置文件
│       └── sql/               # SQL脚本
├── frontend/                   # 前端项目
│   ├── src/
│   │   ├── api/              # API接口
│   │   ├── components/       # 组件
│   │   ├── assets/           # 静态资源
│   │   ├── App.vue           # 主组件
│   │   └── main.js           # 入口文件
│   ├── index.html            # HTML模板
│   ├── package.json          # 依赖配置
│   └── vite.config.js        # Vite配置
└── 开发文档.md                # 开发文档
```

## API接口

### 生成祝福语

**接口**: `POST /api/blessing/generate`

**请求参数**:
```json
{
  "name": "张三"
}
```

**响应参数**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "name": "张三",
    "school": "清华大学",
    "relationship": "朋友",
    "nickname": "老张",
    "blessingText": "马年大吉，祝老张在新的一年里马到成功，前程似锦！",
    "visitCount": 1
  }
}
```

## 设计特色

### 视觉风格
- 现代简雅 × 东方喜庆 × 高级感
- 暖金(#D4AF37)、朱砂红(#C00000)与柔白(#F9F7F2)渐变
- 留白充足、字体考究
- 微动效（按钮悬停光晕、祝福语淡入）

### 传统元素
- 祥云轮廓（SVG绘制）
- 灯笼剪影（CSS实现）
- 丝带流线（SVG贝塞尔曲线）
- 篆体"福"字负空间设计

## 注意事项

1. 需要申请阿里云DashScope API密钥
2. 确保MySQL数据库已创建并配置正确
3. 前端开发环境需要Node.js 16+
4. 后端开发环境需要JDK 17+

## 许可证

MIT License
