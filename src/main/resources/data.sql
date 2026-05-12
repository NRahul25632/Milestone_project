-- ─────────────────────────────────────────────────────────────────
-- Seed Data for Smart Campus Event Management System
-- ─────────────────────────────────────────────────────────────────

INSERT INTO events (title, description, event_date, start_time, end_time, location, department, event_type, max_capacity, organizer, image_url, created_at)
VALUES
(
  'National Hackathon 2026',
  'Join us for a 24-hour coding challenge where teams of 2–4 students compete to build innovative solutions to real-world problems. Prizes worth ₹1,00,000 up for grabs! Mentors from top tech companies will guide you throughout the event.',
  DATEADD('DAY', 10, CURRENT_DATE),
  '09:00', '09:00',
  'Innovation Lab, Block A',
  'Computer Science',
  'HACKATHON',
  200,
  'Dr. Ramesh Kumar',
  NULL,
  NOW()
),
(
  'AI & Machine Learning Seminar',
  'Explore the cutting-edge world of Artificial Intelligence and Machine Learning in this hands-on seminar. Industry experts will cover neural networks, deep learning, and practical applications in healthcare and finance.',
  DATEADD('DAY', 15, CURRENT_DATE),
  '10:00', '13:00',
  'Seminar Hall 1, Main Building',
  'Computer Science',
  'SEMINAR',
  150,
  'Prof. Ananya Sharma',
  NULL,
  NOW()
),
(
  'Web Development Workshop',
  'A comprehensive full-day workshop covering modern web development with React.js and Spring Boot. Participants will build a complete web application from scratch. Laptops mandatory. Prerequisites: Basic HTML/CSS knowledge.',
  DATEADD('DAY', 20, CURRENT_DATE),
  '09:00', '17:00',
  'Computer Lab 3, Block B',
  'Information Technology',
  'WORKSHOP',
  60,
  'Mr. Vikram Nair',
  NULL,
  NOW()
),
(
  'Annual Cultural Fest — TechNova 2026',
  'Experience the grandest cultural extravaganza of the year! TechNova 2026 brings music, dance, drama, and art competitions together under one roof. Open to all students. Multiple prizes across all categories.',
  DATEADD('DAY', 25, CURRENT_DATE),
  '11:00', '21:00',
  'Open Air Auditorium',
  'All Departments',
  'CULTURAL',
  1000,
  'Student Council',
  NULL,
  NOW()
),
(
  'IoT & Embedded Systems Conference',
  'A two-day national conference focusing on Internet of Things, embedded systems, and smart device programming. Keynote speakers from IIT and industry leaders. Paper presentations and poster sessions included.',
  DATEADD('DAY', 30, CURRENT_DATE),
  '09:30', '18:00',
  'Conference Hall, Block C',
  'Electronics & Communication',
  'CONFERENCE',
  300,
  'Dr. Meena Pillai',
  NULL,
  NOW()
),
(
  'Inter-College Sports Tournament',
  'Annual inter-college sports meet featuring Cricket, Football, Basketball, Volleyball, and Athletics. Teams from 20+ colleges participating. Registration open for all students who meet eligibility criteria.',
  DATEADD('DAY', 35, CURRENT_DATE),
  '08:00', '18:00',
  'University Sports Complex',
  'Physical Education',
  'SPORTS',
  500,
  'Coach Rajendra Singh',
  NULL,
  NOW()
),
(
  'Data Science & Analytics Workshop',
  'Hands-on workshop on Python-based data analysis using Pandas, NumPy, and Matplotlib. Real datasets from industry will be used. Participants will learn exploratory data analysis, visualization, and basic ML model training.',
  DATEADD('DAY', 40, CURRENT_DATE),
  '10:00', '16:00',
  'Data Lab, Block A',
  'Computer Science',
  'WORKSHOP',
  80,
  'Ms. Priya Iyer',
  NULL,
  NOW()
),
(
  'Entrepreneurship & Startup Seminar',
  'Learn from successful startup founders and venture capitalists about building your own company from scratch. Topics include idea validation, fundraising, team building, and scaling. Networking session included.',
  DATEADD('DAY', 45, CURRENT_DATE),
  '14:00', '17:00',
  'Management Block Auditorium',
  'Management',
  'SEMINAR',
  200,
  'Mr. Arun Menon',
  NULL,
  NOW()
),
(
  'Cloud Computing & DevOps Webinar',
  'Online webinar covering AWS, Azure, and Google Cloud fundamentals. Learn CI/CD pipelines, Docker, and Kubernetes. Certificate of participation will be provided to all attendees.',
  DATEADD('DAY', 12, CURRENT_DATE),
  '16:00', '18:00',
  'Online (Zoom)',
  'Information Technology',
  'WEBINAR',
  500,
  'Dr. Suresh Babu',
  NULL,
  NOW()
),
(
  'Cyber Security & Ethical Hacking Lecture',
  'Guest lecture by a certified ethical hacker on network security, penetration testing, and protecting systems from cyber threats. Live demos of common attack vectors and defenses included.',
  DATEADD('DAY', 18, CURRENT_DATE),
  '11:00', '13:00',
  'Seminar Hall 2, Main Building',
  'Computer Science',
  'LECTURE',
  120,
  'Mr. Deepak Verma',
  NULL,
  NOW()
),
(
  'Cyber Security ',
  'Guest lecture by a certified ethical hacker on network security, penetration testing, and protecting systems from cyber threats. Live demos of common attack vectors and defenses included.',
  DATEADD('DAY', 18, CURRENT_DATE),
  '11:00', '13:00',
  'Seminar Hall 2, Main Building',
  'Computer Science',
  'LECTURE',
  120,
  'Mr. Deepak Verma',
  NULL,
  NOW()
),
(
  'IT',
  'An event focusing on Information Technology.',
  DATEADD('DAY', 5, CURRENT_DATE),
  '10:00', '15:00',
  'IT Lab 1',
  'Information Technology',
  'WORKSHOP',
  50,
  'Prof. IT Head',
  NULL,
  NOW()
)(
  'IT',
  'An event focusing on Information Technology.',
  DATEADD('DAY', 5, CURRENT_DATE),
  '10:00', '15:00',
  'IT Lab 1',
  'Information Technology',
  'WORKSHOP',
  50,
  'Prof. IT Head',
  NULL,
  NOW()
);

-- ─────────────────────────────────────────────────────────────────
-- Sample Registrations
-- ─────────────────────────────────────────────────────────────────

INSERT INTO registrations (student_name, student_email, student_id, phone, department, year_of_study, registration_date, event_id)
VALUES
  ('Arjun Mehta',    'arjun.mehta@college.edu',    'CS2023001', '9876543210', 'Computer Science',         '3rd Year', NOW(), 1),
  ('Sneha Rao',      'sneha.rao@college.edu',       'IT2023045', '9876543211', 'Information Technology',   '2nd Year', NOW(), 1),
  ('Rahul Sharma',   'rahul.sharma@college.edu',    'CS2023078', '9876543212', 'Computer Science',         '3rd Year', NOW(), 2),
  ('Divya Nair',     'divya.nair@college.edu',      'EC2023032', '9876543213', 'Electronics',              '2nd Year', NOW(), 2),
  ('Karan Patel',    'karan.patel@college.edu',     'CS2022010', '9876543214', 'Computer Science',         '4th Year', NOW(), 3),
  ('Meera Pillai',   'meera.pillai@college.edu',    'IT2023061', '9876543215', 'Information Technology',   '2nd Year', NOW(), 4),
  ('Aditya Singh',   'aditya.singh@college.edu',    'ME2023020', '9876543216', 'Mechanical Engineering',   '3rd Year', NOW(), 4),
  ('Pooja Verma',    'pooja.verma@college.edu',     'CS2023099', '9876543217', 'Computer Science',         '3rd Year', NOW(), 5),
  ('Rohan Das',      'rohan.das@college.edu',       'PE2023005', '9876543218', 'Physical Education',       '2nd Year', NOW(), 6),
  ('Anjali Kumar',   'anjali.kumar@college.edu',    'CS2023041', '9876543219', 'Computer Science',         '2nd Year', NOW(), 7),
  ('Vikram Iyer',    'vikram.iyer@college.edu',     'MBA2024001','9876543220', 'Management',               '1st Year', NOW(), 8),
  ('Priya Desai',    'priya.desai@college.edu',     'IT2023072', '9876543221', 'Information Technology',   '3rd Year', NOW(), 9),
  ('Suresh Babu',    'suresh.babu@college.edu',     'CS2022055', '9876543222', 'Computer Science',         '4th Year', NOW(), 10),
  ('Neha Joshi',     'neha.joshi@college.edu',      'CS2023088', '9876543223', 'Computer Science',         '3rd Year', NOW(), 1),
  ('Amit Tiwari',    'amit.tiwari@college.edu',     'EC2023067', '9876543224', 'Electronics',              '3rd Year', NOW(), 3);
