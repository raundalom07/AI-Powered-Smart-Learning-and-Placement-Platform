CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(30) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(15) UNIQUE,
    role_id BIGINT NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_user_role
        FOREIGN KEY (role_id)
        REFERENCES roles(id)
        ON DELETE CASCADE
);

CREATE TABLE student_profile (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL UNIQUE,

    college_name VARCHAR(150),

    department VARCHAR(100),

    year_of_study INT
    CHECK (year_of_study BETWEEN 1 AND 4),

    semester INT
    CHECK (semester BETWEEN 1 AND 8),

    roll_number VARCHAR(30),

    cgpa DECIMAL(3,2)
    CHECK (cgpa >= 0 AND cgpa <= 10),

    skills TEXT,

    career_goal VARCHAR(255),

    resume_url VARCHAR(255),

    linkedin_url VARCHAR(255) UNIQUE,

    github_url VARCHAR(255) UNIQUE,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_student_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

CREATE TABLE companies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    company_name VARCHAR(150) NOT NULL UNIQUE,

    industry VARCHAR(100),

    website VARCHAR(255),

    email VARCHAR(150),

    phone VARCHAR(15),

    address TEXT,

    description TEXT,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE recruiter_profile (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL UNIQUE,

    company_id BIGINT NOT NULL,

    recruiter_name VARCHAR(100) NOT NULL,

    designation VARCHAR(100),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_recruiter_user
        FOREIGN KEY (user_id)
        REFERENCES users(id),

    CONSTRAINT fk_recruiter_company
        FOREIGN KEY (company_id)
        REFERENCES companies(id)
);


CREATE TABLE job_postings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    company_id BIGINT NOT NULL,

    recruiter_id BIGINT NOT NULL,

    job_title VARCHAR(150) NOT NULL,

    job_description TEXT,

    required_skills TEXT,

    experience_required VARCHAR(50),

    salary VARCHAR(50),

    location VARCHAR(150) NOT NULL,

    job_type VARCHAR(50) NOT NULL,

    application_deadline DATE NOT NULL,

    status VARCHAR(20) DEFAULT 'OPEN',

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_job_company
        FOREIGN KEY (company_id)
        REFERENCES companies(id),

    CONSTRAINT fk_job_recruiter
        FOREIGN KEY (recruiter_id)
        REFERENCES recruiter_profile(id)
);

CREATE TABLE job_applications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    student_id BIGINT NOT NULL,

    job_id BIGINT NOT NULL,

    application_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    status VARCHAR(30) DEFAULT 'APPLIED',

    cover_letter TEXT,

    ai_resume_score DECIMAL(5,2),

    recruiter_feedback TEXT,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_application_student
        FOREIGN KEY (student_id)
        REFERENCES student_profile(id),

    CONSTRAINT fk_application_job
        FOREIGN KEY (job_id)
        REFERENCES job_postings(id)
);

CREATE TABLE resume (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    student_id BIGINT NOT NULL,

    file_name VARCHAR(255),

    file_path VARCHAR(500),

    upload_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_resume_student
        FOREIGN KEY (student_id)
        REFERENCES student_profile(id)
        ON DELETE CASCADE
);

CREATE TABLE resume_analysis (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    resume_id BIGINT NOT NULL,

    overall_score DECIMAL(5,2)
        CHECK (overall_score BETWEEN 0 AND 100),
    
    ats_score DECIMAL(5,2),

    technical_skills_score DECIMAL(5,2),

    communication_score DECIMAL(5,2),

    experience_score DECIMAL(5,2),

    education_score DECIMAL(5,2),

    strengths TEXT,

    weaknesses TEXT,

    missing_skills TEXT,

    suggestions TEXT,

    analyzed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_analysis_resume
        FOREIGN KEY (resume_id)
        REFERENCES resume(id)
        ON DELETE CASCADE
);

CREATE TABLE skills (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    skill_name VARCHAR(100) NOT NULL UNIQUE,

    category VARCHAR(100),

    description TEXT,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE career_recommendation (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    student_id BIGINT NOT NULL,

    recommended_role VARCHAR(100) NOT NULL,

    confidence_score DECIMAL(5,2)
        CHECK (confidence_score BETWEEN 0 AND 100),

    recommended_skills TEXT,

    recommended_courses TEXT,

    remarks TEXT,

    generated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_career_student
        FOREIGN KEY (student_id)
        REFERENCES student_profile(id)
);

CREATE TABLE interview_schedule (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    application_id BIGINT NOT NULL,

    interview_round VARCHAR(100),

    interview_date DATE NOT NULL,

    interview_time TIME NOT NULL,

    interview_mode ENUM('ONLINE', 'OFFLINE') NOT NULL,

    meeting_link VARCHAR(255),

    venue VARCHAR(255),

    interviewer_name VARCHAR(100),

    status ENUM('SCHEDULED', 'COMPLETED', 'CANCELLED', 'RESCHEDULED')
        DEFAULT 'SCHEDULED',

    remarks TEXT,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_interview_application
        FOREIGN KEY (application_id)
        REFERENCES job_applications(id)
);

CREATE TABLE subjects (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    subject_name VARCHAR(100) NOT NULL,

    subject_code VARCHAR(20) NOT NULL UNIQUE,

    department VARCHAR(100) NOT NULL,

    semester INT NOT NULL,

    description TEXT,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE notes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    subject_id BIGINT NOT NULL,

    uploaded_by BIGINT NOT NULL,

    title VARCHAR(200) NOT NULL,

    description TEXT,

    file_name VARCHAR(255) NOT NULL,

    file_path VARCHAR(500) NOT NULL,

    file_type VARCHAR(50),

    file_size BIGINT,

    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_notes_subject
        FOREIGN KEY (subject_id)
        REFERENCES subjects(id),

    CONSTRAINT fk_notes_user
        FOREIGN KEY (uploaded_by)
        REFERENCES users(id)
);

CREATE TABLE study_plan (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    student_id BIGINT NOT NULL,

    subject_id BIGINT NOT NULL,

    title VARCHAR(150) NOT NULL,

    description TEXT,

    target_date DATE NOT NULL,

    completion_status ENUM('PENDING', 'IN_PROGRESS', 'COMPLETED')
        DEFAULT 'PENDING',

    priority ENUM('LOW', 'MEDIUM', 'HIGH')
        DEFAULT 'MEDIUM',

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_studyplan_student
        FOREIGN KEY (student_id)
        REFERENCES student_profile(id),

    CONSTRAINT fk_studyplan_subject
        FOREIGN KEY (subject_id)
        REFERENCES subjects(id)
);

CREATE TABLE flashcards (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    subject_id BIGINT NOT NULL,

    created_by BIGINT NOT NULL,

    question TEXT NOT NULL,

    answer TEXT NOT NULL,

    difficulty ENUM('EASY', 'MEDIUM', 'HARD')
        DEFAULT 'MEDIUM',

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_flashcard_subject
        FOREIGN KEY (subject_id)
        REFERENCES subjects(id),

    CONSTRAINT fk_flashcard_user
        FOREIGN KEY (created_by)
        REFERENCES users(id)
);

CREATE TABLE quiz (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    subject_id BIGINT NOT NULL,

    created_by BIGINT NOT NULL,

    quiz_title VARCHAR(200) NOT NULL,

    description TEXT,

    total_questions INT NOT NULL,

    total_marks INT NOT NULL,

    duration_minutes INT NOT NULL,

    difficulty ENUM('EASY', 'MEDIUM', 'HARD')
        DEFAULT 'MEDIUM',

    status ENUM('ACTIVE', 'INACTIVE')
        DEFAULT 'ACTIVE',

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_quiz_subject
        FOREIGN KEY (subject_id)
        REFERENCES subjects(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_quiz_user
        FOREIGN KEY (created_by)
        REFERENCES users(id)
        ON DELETE CASCADE
);

CREATE TABLE quiz_questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    quiz_id BIGINT NOT NULL,

    question TEXT NOT NULL,

    option_a VARCHAR(255) NOT NULL,

    option_b VARCHAR(255) NOT NULL,

    option_c VARCHAR(255) NOT NULL,

    option_d VARCHAR(255) NOT NULL,

    correct_option CHAR(1) NOT NULL,

    marks INT DEFAULT 1,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_quiz_question
        FOREIGN KEY (quiz_id)
        REFERENCES quiz(id)
        ON DELETE CASCADE
);

CREATE TABLE quiz_result (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    quiz_id BIGINT NOT NULL,

    student_id BIGINT NOT NULL,

    score DECIMAL(5,2) NOT NULL,

    total_marks DECIMAL(5,2) NOT NULL,

    percentage DECIMAL(5,2),

    attempted_questions INT NOT NULL,

    correct_answers INT NOT NULL,

    wrong_answers INT NOT NULL,

    time_taken_minutes INT,

    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_result_quiz
        FOREIGN KEY (quiz_id)
        REFERENCES quiz(id),

    CONSTRAINT fk_result_student
        FOREIGN KEY (student_id)
        REFERENCES student_profile(id)
);

CREATE TABLE chat_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL,

    user_message TEXT NOT NULL,

    ai_response LONGTEXT NOT NULL,

    model_name VARCHAR(100),

    response_time_ms INT,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_chat_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

CREATE TABLE ai_generated_content (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL,

    content_type ENUM(
        'SUMMARY',
        'QUIZ',
        'FLASHCARD',
        'INTERVIEW_QUESTION',
        'CAREER_RECOMMENDATION',
        'ROADMAP',
        'OTHER'
    ) NOT NULL,

    title VARCHAR(255),

    prompt TEXT NOT NULL,

    generated_content LONGTEXT NOT NULL,

    generated_by_model VARCHAR(100),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_ai_content_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL,

    title VARCHAR(200) NOT NULL,

    message TEXT NOT NULL,

    notification_type ENUM(
        'GENERAL',
        'PLACEMENT',
        'INTERVIEW',
        'QUIZ',
        'AI',
        'SYSTEM'
    ) DEFAULT 'GENERAL',

    is_read BOOLEAN DEFAULT FALSE,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_notification_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

CREATE TABLE admin_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    admin_id BIGINT NOT NULL,

    action VARCHAR(255) NOT NULL,

    module_name VARCHAR(100) NOT NULL,

    reference_id BIGINT,

    description TEXT,

    ip_address VARCHAR(45),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_adminlog_user
        FOREIGN KEY (admin_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);