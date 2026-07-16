INSERT INTO roles (role_name, description)
VALUES
('ADMIN', 'System Administrator'),
('STUDENT', 'Student User'),
('RECRUITER', 'Company Recruiter');

INSERT INTO users
(first_name, last_name, email, password, phone, role_id)
VALUES
('System', 'Admin', 'admin@smartlearning.com', 'admin123', '9999999999', 1),

('Om', 'Raundal', 'om@student.com', 'student123', '8888888888', 2),

('Rahul', 'Sharma', 'rahul@techsolutions.com', 'recruiter123', '7777777777', 3);

INSERT INTO student_profile
(user_id, college_name, department, year_of_study,
semester, roll_number, cgpa, skills, career_goal,
resume_url, linkedin_url, github_url)

VALUES
(
2,
'JESITMR',
'Computer Engineering',
4,
8,
'CO123',
8.75,
'Java, Spring Boot, React',
'Full Stack Java Developer',
'resume.pdf',
'https://linkedin.com/in/student',
'https://github.com/student'
);

INSERT INTO companies
(
company_name,
industry,
website,
email,
phone,
address,
description
)

VALUES
(
'Tech Solutions Pvt Ltd',
'Information Technology',
'https://techsolutions.com',
'info@techsolutions.com',
'9876543210',
'Pune, Maharashtra',
'Software Development Company'
);

INSERT INTO recruiter_profile
(
user_id,
company_id,
recruiter_name,
designation
)

VALUES
(
3,
1,
'Rahul Sharma',
'HR Manager'
);

INSERT INTO job_postings
(
company_id,
recruiter_id,
job_title,
job_description,
required_skills,
experience_required,
salary,
location,
job_type,
application_deadline
)

VALUES
(
1,
1,
'Java Full Stack Developer',
'Develop enterprise web applications using Spring Boot and React.',
'Java, Spring Boot, React, MySQL',
'0-2 Years',
'6 LPA',
'Pune',
'Full-Time',
'2026-12-31'
);

INSERT INTO job_applications
(
student_id,
job_id,
status,
cover_letter,
ai_resume_score
)

VALUES
(
1,
1,
'APPLIED',
'I am interested in this opportunity and have experience with Java and Spring Boot.',
88.50
);

INSERT INTO resume
(
student_id,
file_name,
file_path
)

VALUES
(
1,
'Om_Resume.pdf',
'/uploads/resumes/Om_Resume.pdf'
);

INSERT INTO resume_analysis
(
resume_id,
overall_score,
ats_score,
technical_skills_score,
communication_score,
experience_score,
education_score,
strengths,
weaknesses,
missing_skills,
suggestions
)

VALUES
(
1,
89.50,
91.00,
88.00,
85.00,
82.00,
90.00,
'Strong Java and Spring Boot knowledge',
'Limited industry experience',
'Docker, Kubernetes',
'Improve cloud deployment skills and build more projects'
);

INSERT INTO skills
(
skill_name,
category,
description
)

VALUES
('Java', 'Programming Language', 'Object-Oriented Programming Language'),

('Spring Boot', 'Framework', 'Java Backend Framework'),

('React', 'Frontend', 'JavaScript Frontend Library'),

('MySQL', 'Database', 'Relational Database Management System'),

('Python', 'Programming Language', 'Programming Language for AI and Data Science'),

('Machine Learning', 'AI', 'Machine Learning Algorithms'),

('Deep Learning', 'AI', 'Neural Network Based Learning'),

('HTML', 'Frontend', 'Markup Language'),

('CSS', 'Frontend', 'Styling Language'),

('JavaScript', 'Frontend', 'Programming Language for Web Development');

INSERT INTO career_recommendation
(
student_id,
recommended_role,
confidence_score,
recommended_skills,
recommended_courses,
remarks
)

VALUES
(
1,
'Java Full Stack Developer',
92.50,
'Spring Boot, React, Docker',
'Advanced Spring Boot, React Advanced',
'Excellent backend skills. Improve cloud technologies for better placement opportunities.'
);

INSERT INTO interview_schedule
(
application_id,
interview_round,
interview_date,
interview_time,
interview_mode,
meeting_link,
venue,
interviewer_name,
remarks
)

VALUES
(
1,
'Technical Round',
'2026-08-15',
'10:30:00',
'ONLINE',
'https://meet.google.com/abc-xyz',
NULL,
'Rahul Sharma',
'Bring project portfolio and resume.'
);

INSERT INTO subjects
(
subject_name,
subject_code,
department,
semester,
description
)

VALUES
(
'Data Structures and Algorithms',
'DSA401',
'Computer Engineering',
4,
'Study of data structures, algorithms, and problem-solving techniques.'
),

(
'Database Management System',
'DBMS402',
'Computer Engineering',
4,
'Concepts of relational databases, SQL, normalization, and transactions.'
),

(
'Operating Systems',
'OS403',
'Computer Engineering',
4,
'Process management, memory management, scheduling, and file systems.'
),

(
'Software Engineering',
'SE404',
'Computer Engineering',
4,
'Software development life cycle, design principles, and project management.'
);

INSERT INTO notes
(
subject_id,
uploaded_by,
title,
description,
file_name,
file_path,
file_type,
file_size
)

VALUES
(
1,
1,
'DSA Complete Notes',
'Complete notes for Data Structures and Algorithms',
'DSA_Notes.pdf',
'/uploads/notes/DSA_Notes.pdf',
'pdf',
2048576
),

(
2,
1,
'DBMS Notes',
'Database Management System handwritten notes',
'DBMS_Notes.pdf',
'/uploads/notes/DBMS_Notes.pdf',
'pdf',
1856320
);

INSERT INTO study_plan
(
student_id,
subject_id,
title,
description,
target_date,
completion_status,
priority
)

VALUES
(
1,
1,
'Complete DSA Arrays',
'Study array concepts and solve 20 coding problems.',
'2026-08-10',
'IN_PROGRESS',
'HIGH'
),

(
1,
2,
'Revise DBMS Normalization',
'Revise 1NF, 2NF, 3NF and BCNF concepts.',
'2026-08-12',
'PENDING',
'MEDIUM'
);

INSERT INTO flashcards
(
subject_id,
created_by,
question,
answer,
difficulty
)

VALUES
(
1,
1,
'What is the time complexity of Binary Search?',
'O(log n)',
'EASY'
),

(
2,
1,
'What is normalization in DBMS?',
'Normalization is the process of organizing data to reduce redundancy and improve data integrity.',
'MEDIUM'
);

INSERT INTO quiz
(
subject_id,
created_by,
quiz_title,
description,
total_questions,
total_marks,
duration_minutes,
difficulty
)

VALUES
(
1,
1,
'DSA Basics Quiz',
'Test your knowledge of Arrays, Searching and Sorting.',
20,
20,
30,
'MEDIUM'
),

(
2,
1,
'DBMS Fundamentals',
'Quiz on ER Model, SQL and Normalization.',
15,
15,
25,
'EASY'
);

INSERT INTO quiz_questions
(
quiz_id,
question,
option_a,
option_b,
option_c,
option_d,
correct_option,
marks
)

VALUES
(
1,
'What is the time complexity of Binary Search?',
'O(n)',
'O(log n)',
'O(n log n)',
'O(1)',
'B',
1
),

(
1,
'Which data structure uses FIFO?',
'Stack',
'Queue',
'Tree',
'Graph',
'B',
1
),

(
2,
'Which SQL command is used to retrieve data?',
'INSERT',
'UPDATE',
'SELECT',
'DELETE',
'C',
1
),

(
2,
'Which normal form removes partial dependency?',
'1NF',
'2NF',
'3NF',
'BCNF',
'B',
1
);

INSERT INTO quiz_result
(
quiz_id,
student_id,
score,
total_marks,
percentage,
attempted_questions,
correct_answers,
wrong_answers,
time_taken_minutes
)

VALUES
(
1,
1,
18,
20,
90.00,
20,
18,
2,
24
),

(
2,
1,
13,
15,
86.67,
15,
13,
2,
20
);

INSERT INTO chat_history
(
user_id,
user_message,
ai_response,
model_name,
response_time_ms
)

VALUES
(
2,
'Explain Binary Search in simple language.',
'Binary Search is a searching algorithm that works on sorted arrays by repeatedly dividing the search space into two halves.',
'Gemini 2.5',
1250
),

(
2,
'Generate a DBMS quiz.',
'Here are 5 MCQs based on DBMS normalization...',
'Gemini 2.5',
1580
);

INSERT INTO ai_generated_content
(
user_id,
content_type,
title,
prompt,
generated_content,
generated_by_model
)

VALUES
(
2,
'SUMMARY',
'DBMS Unit 1 Summary',
'Summarize DBMS Unit 1',
'DBMS is a software system used to store, manage and retrieve data efficiently...',
'Gemini 2.5'
),

(
2,
'QUIZ',
'Java OOP Quiz',
'Generate 5 Java OOP questions',
'1. What is Inheritance?...',
'Gemini 2.5'
),

(
2,
'FLASHCARD',
'Operating System Flashcards',
'Generate flashcards for OS',
'Q: What is Deadlock? A: Deadlock occurs when...',
'Gemini 2.5'
);

INSERT INTO notifications
(
user_id,
title,
message,
notification_type,
is_read
)

VALUES
(
2,
'Interview Scheduled',
'Your interview has been scheduled on 15 August 2026 at 10:30 AM.',
'INTERVIEW',
FALSE
),

(
2,
'New Quiz Available',
'A new Java Full Stack quiz has been added.',
'QUIZ',
FALSE
),

(
3,
'New Job Application',
'A student has applied for your Java Full Stack Developer position.',
'PLACEMENT',
FALSE
);

INSERT INTO admin_logs
(
admin_id,
action,
module_name,
reference_id,
description,
ip_address
)

VALUES
(
1,
'CREATE',
'JOB_POSTING',
1,
'Admin created a new Java Full Stack Developer job posting.',
'127.0.0.1'
),

(
1,
'UPDATE',
'SUBJECT',
2,
'Admin updated the DBMS subject description.',
'127.0.0.1'
),

(
1,
'DELETE',
'NOTES',
1,
'Admin deleted outdated study notes.',
'127.0.0.1'
);