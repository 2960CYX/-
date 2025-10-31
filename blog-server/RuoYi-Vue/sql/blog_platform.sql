-- blog_platform.sql
-- 极简博客库：仅后台管理员发布文章，前台展示 + 评论

CREATE DATABASE IF NOT EXISTS blog_platform DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE blog_platform;

DROP TABLE IF EXISTS blog_category;
CREATE TABLE blog_category (
  category_id   BIGINT UNSIGNED PRIMARY KEY AUTO_INCREMENT COMMENT '分类ID',
  parent_id     BIGINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '父分类ID',
  name          VARCHAR(80) NOT NULL COMMENT '分类名称',
  alias         VARCHAR(64) NOT NULL COMMENT '分类别名/Slug',
  sort          INT NOT NULL DEFAULT 0 COMMENT '排序值(越小越靠前)',
  status        CHAR(1) NOT NULL DEFAULT '1' COMMENT '状态(0停用1正常)',
  visible       CHAR(1) NOT NULL DEFAULT '1' COMMENT '前台是否显示(0隐藏1显示)',
  created_by    BIGINT NULL COMMENT '创建人',
  created_time  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_by    BIGINT NULL COMMENT '更新人',
  updated_time  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  remark        VARCHAR(255) NULL COMMENT '备注',
  UNIQUE KEY uk_blog_category_alias (alias),
  KEY idx_blog_category_parent (parent_id),
  KEY idx_blog_category_status (status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '博客分类(别名: cate)';

DROP TABLE IF EXISTS blog_tag;
CREATE TABLE blog_tag (
  tag_id        BIGINT UNSIGNED PRIMARY KEY AUTO_INCREMENT COMMENT '标签ID',
  name          VARCHAR(64) NOT NULL COMMENT '标签名称',
  alias         VARCHAR(64) NOT NULL COMMENT '标签别名/Slug',
  sort          INT NOT NULL DEFAULT 0 COMMENT '排序',
  status        CHAR(1) NOT NULL DEFAULT '1' COMMENT '状态(0停用1正常)',
  created_by    BIGINT NULL COMMENT '创建人',
  created_time  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_by    BIGINT NULL COMMENT '更新人',
  updated_time  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  remark        VARCHAR(255) NULL COMMENT '备注',
  UNIQUE KEY uk_blog_tag_alias (alias),
  KEY idx_blog_tag_status (status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '博客标签(别名: tag)';

DROP TABLE IF EXISTS blog_article;
CREATE TABLE blog_article (
  article_id       BIGINT UNSIGNED PRIMARY KEY AUTO_INCREMENT COMMENT '文章ID',
  title            VARCHAR(150) NOT NULL COMMENT '标题',
  alias            VARCHAR(64) NOT NULL COMMENT 'URL 别名',
  category_id      BIGINT UNSIGNED NOT NULL COMMENT '分类ID',
  cover_url        VARCHAR(255) NULL COMMENT '封面图地址',
  summary          VARCHAR(300) NULL COMMENT '摘要',
  content_md       MEDIUMTEXT NOT NULL COMMENT 'Markdown 内容',
  content_html     MEDIUMTEXT NOT NULL COMMENT '渲染后的 HTML',
  status           CHAR(1) NOT NULL DEFAULT '0' COMMENT '发布状态(0草稿1发布2下线)',
  allow_comment    CHAR(1) NOT NULL DEFAULT '1' COMMENT '允许评论(0否1是)',
  view_count       INT UNSIGNED NOT NULL DEFAULT 0 COMMENT '浏览量',
  publish_time     DATETIME NULL COMMENT '发布时间',
  created_by       BIGINT NULL COMMENT '创建人',
  created_time     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_by       BIGINT NULL COMMENT '更新人',
  updated_time     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  remark           VARCHAR(255) NULL COMMENT '备注',
  UNIQUE KEY uk_blog_article_alias (alias),
  KEY idx_blog_article_category (category_id),
  KEY idx_blog_article_status_publish (status, publish_time)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '博客文章(别名: art)';

DROP TABLE IF EXISTS blog_article_tag;
CREATE TABLE blog_article_tag (
  article_id    BIGINT UNSIGNED NOT NULL COMMENT '文章ID',
  tag_id        BIGINT UNSIGNED NOT NULL COMMENT '标签ID',
  PRIMARY KEY (article_id, tag_id),
  KEY idx_blog_article_tag_tag (tag_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '文章标签关联(别名: at)';

DROP TABLE IF EXISTS blog_comment;
CREATE TABLE blog_comment (
  comment_id     BIGINT UNSIGNED PRIMARY KEY AUTO_INCREMENT COMMENT '评论ID',
  article_id     BIGINT UNSIGNED NOT NULL COMMENT '文章ID',
  parent_id      BIGINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '父评论ID',
  root_id        BIGINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '根评论ID',
  content        TEXT NOT NULL COMMENT '评论内容',
  nickname       VARCHAR(80) NOT NULL COMMENT '昵称',
  email          VARCHAR(120) NULL COMMENT '邮箱',
  status         CHAR(1) NOT NULL DEFAULT '1' COMMENT '状态(0待审1通过2屏蔽)',
  created_time   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
  updated_time   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  remark         VARCHAR(255) NULL COMMENT '备注',
  KEY idx_blog_comment_article (article_id),
  KEY idx_blog_comment_root (root_id),
  KEY idx_blog_comment_status (status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '评论(别名: cmt)';

DROP TABLE IF EXISTS blog_setting;
CREATE TABLE blog_setting (
  setting_id     BIGINT UNSIGNED PRIMARY KEY AUTO_INCREMENT COMMENT '配置ID',
  config_key     VARCHAR(120) NOT NULL COMMENT '配置键',
  config_value   TEXT NOT NULL COMMENT '配置值',
  status         CHAR(1) NOT NULL DEFAULT '1' COMMENT '状态(0禁用1启用)',
  remark         VARCHAR(255) NULL COMMENT '备注',
  created_by     BIGINT NULL COMMENT '创建人',
  created_time   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_by     BIGINT NULL COMMENT '更新人',
  updated_time   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  UNIQUE KEY uk_blog_setting_key (config_key),
  KEY idx_blog_setting_status (status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '站点配置(别名: conf)';
