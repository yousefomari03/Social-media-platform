CREATE TABLE IF NOT EXISTS "users"(
        Id SERIAL  PRIMARY KEY,
        name VARCHAR(100) NOT NULL,
        email varchar (255)  not null unique,
        password varchar (255) not null,
        date_of_birth DATE NOT NULL
    );
CREATE TABLE IF NOT EXISTS "post"(
    postId SERIAL  PRIMARY KEY,
    user_Id INT NOT NULL,
    content varchar (255)  not null,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW(),
    CONSTRAINT fk_user
        FOREIGN KEY (user_id)
        REFERENCES "users" (id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS "comment"(
    CommentId SERIAL  PRIMARY KEY,
    post_Id INT NOT NULL,
    content varchar (255)  not null,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW(),
    CONSTRAINT fk_post
        FOREIGN KEY (post_id)
        REFERENCES "post" (postId)
        ON DELETE CASCADE
    );
CREATE TABLE IF NOT EXISTS friendships (
    id SERIAL PRIMARY KEY,
    sender_id INT NOT NULL,
    receiver_id INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_sender FOREIGN KEY (sender_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_receiver FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE
);

