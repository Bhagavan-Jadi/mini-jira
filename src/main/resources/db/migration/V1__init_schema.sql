-- =========================
-- USERS
-- =========================
CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       username VARCHAR(100) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       email VARCHAR(150) NOT NULL UNIQUE
);

-- =========================
-- ROLES
-- =========================
CREATE TABLE roles (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(50) NOT NULL UNIQUE
);

-- =========================
-- USER_ROLES
-- =========================
CREATE TABLE user_roles (
                            user_id BIGINT NOT NULL,
                            role_id BIGINT NOT NULL,
                            PRIMARY KEY (user_id, role_id),
                            CONSTRAINT fk_user_roles_user
                                FOREIGN KEY (user_id) REFERENCES users(id),
                            CONSTRAINT fk_user_roles_role
                                FOREIGN KEY (role_id) REFERENCES roles(id)
);

-- =========================
-- PROJECTS
-- =========================
CREATE TABLE projects (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(150) NOT NULL UNIQUE,
                          description TEXT,
                          created_by BIGINT NOT NULL,
                          created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          CONSTRAINT fk_projects_created_by
                              FOREIGN KEY (created_by) REFERENCES users(id)
);

-- =========================
-- PROJECT_MEMBERS
-- =========================
CREATE TABLE project_members (
                                 project_id BIGINT NOT NULL,
                                 user_id BIGINT NOT NULL,
                                 PRIMARY KEY (project_id, user_id),
                                 CONSTRAINT fk_project_members_project
                                     FOREIGN KEY (project_id) REFERENCES projects(id),
                                 CONSTRAINT fk_project_members_user
                                     FOREIGN KEY (user_id) REFERENCES users(id)
);

-- =========================
-- ISSUES
-- =========================
CREATE TABLE issues (
                        id BIGSERIAL PRIMARY KEY,
                        title VARCHAR(255) NOT NULL,
                        description VARCHAR(1000),
                        type VARCHAR(50) NOT NULL,
                        status VARCHAR(50) NOT NULL,
                        project_id BIGINT NOT NULL,
                        assignee_id BIGINT,
                        created_by BIGINT NOT NULL,
                        created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        CONSTRAINT fk_issues_project
                            FOREIGN KEY (project_id) REFERENCES projects(id),
                        CONSTRAINT fk_issues_assignee
                            FOREIGN KEY (assignee_id) REFERENCES users(id),
                        CONSTRAINT fk_issues_created_by
                            FOREIGN KEY (created_by) REFERENCES users(id)
);

-- =========================
-- ISSUE_COMMENTS
-- =========================
CREATE TABLE issue_comments (
                                id BIGSERIAL PRIMARY KEY,
                                content VARCHAR(1000) NOT NULL,
                                issue_id BIGINT NOT NULL,
                                user_id BIGINT NOT NULL,
                                created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                CONSTRAINT fk_issue_comments_issue
                                    FOREIGN KEY (issue_id) REFERENCES issues(id),
                                CONSTRAINT fk_issue_comments_user
                                    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- =========================
-- ACTIVITY_LOGS
-- =========================
CREATE TABLE activity_logs (
                               id BIGSERIAL PRIMARY KEY,
                               action VARCHAR(50) NOT NULL,
                               entity_type VARCHAR(50) NOT NULL,
                               entity_id BIGINT,
                               performed_by VARCHAR(100),
                               description TEXT,
                               created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                               ip_address VARCHAR(45)
);
