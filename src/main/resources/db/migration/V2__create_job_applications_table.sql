CREATE TABLE job_applications (
                                  id            BIGSERIAL PRIMARY KEY,
                                  user_id       BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                                  company       VARCHAR(150) NOT NULL,
                                  role_title    VARCHAR(150) NOT NULL,
                                  status        VARCHAR(20)  NOT NULL DEFAULT 'APPLIED'
                                      CHECK (status IN ('WISHLIST','APPLIED','INTERVIEW','OFFER','REJECTED')),
                                  job_url       VARCHAR(500),
                                  location      VARCHAR(150),
                                  applied_date  DATE,
                                  notes         TEXT,
                                  created_at    TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                  updated_at    TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_job_applications_user_id ON job_applications(user_id);