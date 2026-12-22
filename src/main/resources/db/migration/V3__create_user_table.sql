CREATE TABLE tb_users (
  id BIGSERIAL PRIMARY KEY,
  email VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL
);

ALTER TABLE tb_tasks
    ADD COLUMN user_id BIGINT NOT NULL;

ALTER TABLE tb_tasks
    ADD CONSTRAINT fk_tasks_user
        FOREIGN KEY (user_id)
            REFERENCES tb_users(id)
            ON DELETE CASCADE;