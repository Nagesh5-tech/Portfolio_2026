USE portfolio_db;

INSERT INTO profile (full_name, headline, sub_headline, bio, location, email, phone, github_url, linkedin_url, instagram_url, cv_url, avatar_url)
SELECT
    'Hanumantharayappa Gari Nagesh',
    'Java Backend Developer',
    'Architecting modular RESTful APIs with Java, Spring Boot, Spring Security, Hibernate/JPA, and MySQL—with stateless JWT auth and payment gateway integrations.',
    'Motivated Java Backend Developer (2025 B.Tech CSE graduate) with hands-on experience in Java, Spring Boot, Spring Security, Hibernate/JPA, and MySQL. Skilled in architecting modular RESTful APIs, implementing stateless JWT authentication with role-based access control, and integrating third-party payment gateways to deliver scalable, production-ready web applications.',
    'Nandyal, Andhra Pradesh, India',
    'yajamanhanumantharayappa@gmail.com',
    '+91 7032576931',
    'https://github.com/Nagesh5-tech',
    'https://www.linkedin.com/in/nagesh1357',
    'https://www.instagram.com/nature_lover_nagesh/',
    '/my-cv.pdf',
    '/images/background.png'
WHERE NOT EXISTS (SELECT 1 FROM profile);
