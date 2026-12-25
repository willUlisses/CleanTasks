CREATE TABLE tb_refresh_tokens (
   id BIGSERIAL PRIMARY KEY,
   token VARCHAR(512) NOT NULL UNIQUE,
   user_id BIGINT NOT NULL,
   expires_at TIMESTAMP WITH TIME ZONE NOT NULL,
   revoked BOOLEAN NOT NULL DEFAULT FALSE,
   CONSTRAINT fk_refresh_tokens_user
       FOREIGN KEY (user_id)
           REFERENCES tb_users (id)
           ON DELETE CASCADE
);

CREATE INDEX idx_refresh_tokens_token ON tb_refresh_tokens (token);
CREATE INDEX idx_refresh_tokens_user_id ON tb_refresh_tokens (user_id);