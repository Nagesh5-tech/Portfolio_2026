export const FALLBACK_PORTFOLIO = {
  profile: {
    id: 1,
    fullName: 'Hanumantharayappa Gari Nagesh',
    headline: 'Java Backend Developer',
    subHeadline:
      'Architecting modular RESTful APIs with Java, Spring Boot, Spring Security, Hibernate/JPA, and MySQL—with stateless JWT auth and payment gateway integrations.',
    bio: 'Motivated Java Backend Developer (2025 B.Tech CSE graduate) with hands-on experience in Java, Spring Boot, Spring Security, Hibernate/JPA, and MySQL. Skilled in architecting modular RESTful APIs, implementing stateless JWT authentication with role-based access control, and integrating third-party payment gateways to deliver scalable, production-ready web applications.',
    location: 'Bangalore, Karnataka, India',
    email: 'yajamanhanumantharayappa@gmail.com',
    phone: '+91 7032576931',
    githubUrl: 'https://github.com/Nagesh5-tech',
    linkedinUrl: 'https://www.linkedin.com/in/nagesh1357',
    instagramUrl: 'https://www.instagram.com/nature_lover_nagesh/',
    cvUrl: '/my-cv.pdf',
    avatarUrl: '/images/background.png'

  },
  skills: [
    { id: 1, name: 'Java', category: 'LANGUAGES', proficiency: 92, displayOrder: 1 },
    { id: 2, name: 'SQL', category: 'LANGUAGES', proficiency: 88, displayOrder: 2 },
    { id: 3, name: 'Spring Boot', category: 'BACKEND', proficiency: 90, displayOrder: 3 },
    { id: 4, name: 'Spring Security', category: 'BACKEND', proficiency: 86, displayOrder: 4 },
    { id: 5, name: 'Spring Data JPA', category: 'BACKEND', proficiency: 88, displayOrder: 5 },
    { id: 6, name: 'Hibernate ORM', category: 'BACKEND', proficiency: 88, displayOrder: 6 },
    { id: 7, name: 'JDBC & RESTful APIs', category: 'BACKEND', proficiency: 90, displayOrder: 7 },
    { id: 8, name: 'React.js', category: 'FRONTEND', proficiency: 82, displayOrder: 8 },
    { id: 9, name: 'Razorpay Payment Gateway', category: 'FRONTEND', proficiency: 85, displayOrder: 9 },
    { id: 10, name: 'CORS & HttpOnly Cookies', category: 'FRONTEND', proficiency: 85, displayOrder: 10 },
    { id: 11, name: 'JWT Authentication', category: 'SECURITY', proficiency: 88, displayOrder: 11 },
    { id: 12, name: 'Role-Based Access Control (RBAC)', category: 'SECURITY', proficiency: 86, displayOrder: 12 },
    { id: 13, name: 'BCrypt Password Hashing', category: 'SECURITY', proficiency: 88, displayOrder: 13 },
    { id: 14, name: 'MySQL', category: 'DATABASES', proficiency: 90, displayOrder: 14 },
    { id: 15, name: 'Oracle', category: 'DATABASES', proficiency: 78, displayOrder: 15 },
    { id: 16, name: 'IntelliJ IDEA & Eclipse', category: 'TOOLS', proficiency: 88, displayOrder: 16 },
    { id: 17, name: 'VS Code', category: 'TOOLS', proficiency: 86, displayOrder: 17 },
    { id: 18, name: 'Git & GitHub', category: 'TOOLS', proficiency: 88, displayOrder: 18 },
    { id: 19, name: 'Maven, Postman & Tomcat', category: 'TOOLS', proficiency: 86, displayOrder: 19 },
    { id: 20, name: 'Object-Oriented Programming (OOP)', category: 'CONCEPTS', proficiency: 92, displayOrder: 20 },
    { id: 21, name: 'MVC Architecture', category: 'CONCEPTS', proficiency: 90, displayOrder: 21 },
    { id: 22, name: 'Exception Handling & Multi-Threading', category: 'CONCEPTS', proficiency: 85, displayOrder: 22 }
  ],
  education: [
    {
      id: 1,
      institution: 'Rajeev Gandhi Memorial College of Engineering and Technology',
      degree: 'Bachelor of Technology in Computer Science and Engineering',
      period: '2020 - 2025',
      location: 'Nandyal, Andhra Pradesh',
      score: 'CGPA: 7.0 / 10.0',
      displayOrder: 1
    },
    {
      id: 2,
      institution: 'Government Junior College',
      degree: 'Senior Secondary / Intermediate',
      period: '2018 - 2020',
      location: 'Madakasira, Andhra Pradesh',
      score: 'Percentage: 87.0%',
      displayOrder: 2
    },
    {
      id: 3,
      institution: 'Zilla Parishad High School',
      degree: 'Secondary School Certificate',
      period: '2016 - 2018',
      location: 'Morubagal, Andhra Pradesh',
      score: 'Percentage: 85.0%',
      displayOrder: 3
    }
  ],
  experiences: [
    {
      id: 1,
      title: 'Java Full Stack Developer',
      organization: 'AWS EduSkills',
      period: 'Certification',
      type: 'CERTIFICATION',
      description:
        'Issued in collaboration with AWS EduSkills, covering end-to-end Java full-stack web application development.',
      displayOrder: 1
    },
    {
      id: 2,
      title: 'Soft Skills Certification',
      organization: 'NPTEL',
      period: 'Certification',
      type: 'CERTIFICATION',
      description:
        'Issued in collaboration with NPTEL, focusing on professional communication and teamwork.',
      displayOrder: 2
    }
  ],
  projects: [
    {
      id: 1,
      title: 'E-Commerce Platform',
      summary:
        'Architected a modular e-commerce backend organized into six independent services (Authentication, User Management, Product Catalog, Cart, Order, Payment) with stateless JWT via HttpOnly cookies, Admin/Customer RBAC, BCrypt hashing, normalized MySQL JPA schema, Razorpay checkout integration, and a React.js frontend.',
      techStack: ['Java', 'Spring Boot', 'Spring Security', 'Spring Data JPA', 'JWT', 'MySQL', 'React.js', 'Razorpay'],
      category: 'FULLSTACK',
      githubUrl: 'https://github.com/Nagesh5-tech/E-Commerce-Project-2026',
      liveUrl: 'https://github.com/Nagesh5-tech/E-Commerce-Project-2026',
      imageUrl: '/images/ecommerce-preview.svg',
      featured: true,
      displayOrder: 1
    },
    {
      id: 2,
      title: 'Employee Management System',
      summary:
        'Built a modular console-based CRUD application in Java using Hibernate ORM and MySQL for persistent employee record management. Modeled domain entities with Hibernate annotations and Java wrapper classes, managed explicit transaction boundaries via Hibernate Session API and native JDBC, and enforced deterministic connection closure.',
      techStack: ['Java', 'Hibernate ORM', 'MySQL', 'JDBC', 'OOP'],
      category: 'BACKEND',
      githubUrl: 'https://github.com/Nagesh5-tech/employeeapi',
      liveUrl: 'https://github.com/Nagesh5-tech/employeeapi',
      imageUrl: '/images/ems-preview.svg',
      featured: true,
      displayOrder: 2
    }
  ]
};
