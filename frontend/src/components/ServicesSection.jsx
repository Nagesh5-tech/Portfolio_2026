import { Database, Server, ShieldCheck } from 'lucide-react';

const SERVICES = [
  {
    icon: Server,
    title: 'Modular Spring Boot REST APIs',
    description:
      'Architecting scalable backend services using Controller-Service-Repository layers, Spring Boot, Maven, and clean exception handling.'
  },
  {
    icon: ShieldCheck,
    title: 'JWT Security & Payment Integrations',
    description:
      'Implementing stateless JWT authentication via HttpOnly cookies, Role-Based Access Control (RBAC), BCrypt hashing, and Razorpay checkout flows.'
  },
  {
    icon: Database,
    title: 'Hibernate/JPA & MySQL Engineering',
    description:
      'Designing normalized relational MySQL/Oracle schemas, managing Hibernate ORM sessions and JDBC connections, and connecting React.js frontends.'
  }
];

export default function ServicesSection() {
  return (
    <section id="services" className="section">
      <div className="container">
        <div className="section-header">
          <span className="section-eyebrow">What I Build</span>
          <h2 className="section-title">Backend &amp; Full-Stack Capabilities</h2>
        </div>

        <div className="services-grid">
          {SERVICES.map((service) => {
            const Icon = service.icon;
            return (
              <article key={service.title} className="service-card">
                <div className="service-icon">
                  <Icon size={24} />
                </div>
                <h3>{service.title}</h3>
                <p>{service.description}</p>
              </article>
            );
          })}
        </div>
      </div>
    </section>
  );
}
