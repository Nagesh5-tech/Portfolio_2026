import { useMemo, useState } from 'react';

const CATEGORY_LABELS = {
  LANGUAGES: 'Languages',
  BACKEND: 'Backend Frameworks',
  FRONTEND: 'Frontend & Integrations',
  SECURITY: 'Security & Auth',
  DATABASES: 'Databases',
  TOOLS: 'Developer Tools',
  CONCEPTS: 'Core Concepts'
};

export default function AboutSection({ profile, skills, education, experiences }) {
  const [activeTab, setActiveTab] = useState('skills');

  const groupedSkills = useMemo(() => {
    const groups = {};
    for (const skill of skills) {
      if (!groups[skill.category]) {
        groups[skill.category] = [];
      }
      groups[skill.category].push(skill);
    }
    return groups;
  }, [skills]);

  return (
    <section id="about" className="section about-section">
      <div className="container">
        <div className="section-header">
          <span className="section-eyebrow">Summary</span>
          <h2 className="section-title">About, Skills &amp; Credentials</h2>
        </div>

        <p className="about-bio">{profile.bio}</p>

        <div className="tab-bar" role="tablist" aria-label="About details">
          <button
            type="button"
            role="tab"
            aria-selected={activeTab === 'skills'}
            className={`tab-btn ${activeTab === 'skills' ? 'active' : ''}`}
            onClick={() => setActiveTab('skills')}
          >
            Technical Skills
          </button>
          <button
            type="button"
            role="tab"
            aria-selected={activeTab === 'education'}
            className={`tab-btn ${activeTab === 'education' ? 'active' : ''}`}
            onClick={() => setActiveTab('education')}
          >
            Education
          </button>
          <button
            type="button"
            role="tab"
            aria-selected={activeTab === 'experience'}
            className={`tab-btn ${activeTab === 'experience' ? 'active' : ''}`}
            onClick={() => setActiveTab('experience')}
          >
            Certifications
          </button>
        </div>

        {activeTab === 'skills' && (
          <div className="skills-grid" role="tabpanel">
            {Object.entries(groupedSkills).map(([category, items]) => (
              <div key={category} className="skill-group-card">
                <h3 className="skill-group-title">{CATEGORY_LABELS[category] || category}</h3>
                {items.map((skill) => (
                  <div key={skill.id} className="skill-item">
                    <div className="skill-row">
                      <span>{skill.name}</span>
                      <span>{skill.proficiency}%</span>
                    </div>
                    <div className="skill-track">
                      <div className="skill-fill" style={{ width: `${skill.proficiency}%` }} />
                    </div>
                  </div>
                ))}
              </div>
            ))}
          </div>
        )}

        {activeTab === 'education' && (
          <div className="timeline-grid" role="tabpanel">
            {education.map((item) => (
              <article key={item.id} className="timeline-card">
                <span className="timeline-badge">{item.period}</span>
                <h3>{item.degree}</h3>
                <p className="timeline-org">{item.institution}</p>
                <div className="timeline-meta">
                  <span>{item.location}</span>
                  <strong>{item.score}</strong>
                </div>
              </article>
            ))}
          </div>
        )}

        {activeTab === 'experience' && (
          <div className="timeline-grid" role="tabpanel">
            {experiences.map((item) => (
              <article key={item.id} className="timeline-card">
                <span className="timeline-badge">{item.type}</span>
                <h3>{item.title}</h3>
                <p className="timeline-org">{item.organization}</p>
                <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>{item.description}</p>
              </article>
            ))}
          </div>
        )}
      </div>
    </section>
  );
}
