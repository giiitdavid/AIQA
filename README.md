# SpringBoot 項目初始模板

基於 Java SpringBoot 的項目初始模板，整合了常用框架和主流業務的示例代碼。

只需 1 分鐘即可完成內容網站的後端！！！大家還可以在此基礎上快速開發自己的項目。

[toc]

## 模板特點

### 主流框架 & 特性

- Spring Boot 2.7.x（賊新）
- Spring MVC
- MyBatis + MyBatis Plus 數據訪問（開啓分頁）
- Spring Boot 調試工具和項目處理器
- Spring AOP 切面編程
- Spring Scheduler 定時任務
- Spring 事務註解

### 數據存儲

- MySQL 數據庫
- Redis 內存數據庫
- Elasticsearch 搜索引擎
- 騰訊雲 COS 對象存儲

### 工具類

- Easy Excel 表格處理
- Hutool 工具庫
- Apache Commons Lang3 工具類
- Lombok 註解

### 業務特性

- 業務代碼生成器（支持自動生成 Service、Controller、數據模型代碼）
- Spring Session Redis 分佈式登錄
- 全局請求響應攔截器（記錄日誌）
- 全局異常處理器
- 自定義錯誤碼
- 封裝通用響應類
- Swagger + Knife4j 接口文檔
- 自定義權限註解 + 全局校驗
- 全局跨域處理
- 長整數丟失精度解決
- 多環境配置


## 業務功能

- 提供示例 SQL（用戶、帖子、帖子點贊、帖子收藏表）
- 用戶登錄、註冊、註銷、更新、檢索、權限管理
- 帖子創建、刪除、編輯、更新、數據庫檢索、ES 靈活檢索
- 帖子點贊、取消點贊
- 帖子收藏、取消收藏、檢索已收藏帖子
- 帖子全量同步 ES、增量同步 ES 定時任務
- 支持微信開放平臺登錄
- 支持微信公衆號訂閱、收發消息、設置菜單
- 支持分業務的文件上傳

### 單元測試

- JUnit5 單元測試
- 示例單元測試類

### 架構設計

- 合理分層


## 快速上手

> 所有需要修改的地方魚皮都標記了 `todo`，便於大家找到修改的位置~

### MySQL 數據庫

1）修改 `application.yml` 的數據庫配置爲你自己的：

```yml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/my_db
    username: root
    password: 123456
```

2）執行 `sql/create_table.sql` 中的數據庫語句，自動創建庫表

3）啓動項目，訪問 `http://localhost:8101/api/doc.html` 即可打開接口文檔，不需要寫前端就能在線調試接口了~

![](/Users/david/Documents/AI_project/original_source_backup/springboot-init-master/README.assets/swagger.png)

### Redis 分佈式登錄

1）修改 `application.yml` 的 Redis 配置爲你自己的：

```yml
spring:
  redis:
    database: 1
    host: localhost
    port: 6379
    timeout: 5000
    password: 123456
```

2）修改 `application.yml` 中的 session 存儲方式：

```yml
spring:
  session:
    store-type: redis
```

3）移除 `MainApplication` 類開頭 `@SpringBootApplication` 註解內的 exclude 參數：

修改前：

```java
@SpringBootApplication(exclude = {RedisAutoConfiguration.class})
```

修改後：


```java
@SpringBootApplication
```

### Elasticsearch 搜索引擎

1）修改 `application.yml` 的 Elasticsearch 配置爲你自己的：

```yml
spring:
  elasticsearch:
    uris: http://localhost:9200
    username: root
    password: 123456
```

2）複製 `sql/post_es_mapping.json` 文件中的內容，通過調用 Elasticsearch 的接口或者 Kibana Dev Tools 來創建索引（相當於數據庫建表）

```
PUT post_v1
{
 參數見 sql/post_es_mapping.json 文件
}
```

這步不會操作的話需要補充下 Elasticsearch 的知識，或者自行百度一下~

3）開啓同步任務，將數據庫的帖子同步到 Elasticsearch

找到 job 目錄下的 `FullSyncPostToEs` 和 `IncSyncPostToEs` 文件，取消掉 `@Component` 註解的註釋，再次執行程序即可觸發同步：

```java
// todo 取消註釋開啓任務
//@Component
```

### 業務代碼生成器

支持自動生成 Service、Controller、數據模型代碼，配合 MyBatisX 插件，可以快速開發增刪改查等實用基礎功能。

找到 `generate.CodeGenerator` 類，修改生成參數和生成路徑，並且支持註釋掉不需要的生成邏輯，然後運行即可。

```
// 指定生成參數
String packageName = "com.david.aiqabackend";
String dataName = "用戶評論";
String dataKey = "userComment";
String upperDataKey = "UserComment";
```

生成代碼後，可以移動到實際項目中，並且按照 `// todo` 註釋的提示來針對自己的業務需求進行修改。
