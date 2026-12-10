import { ExternalLink, Github } from 'lucide-react';
import { assetUrl } from '../api/portfolioApi';

const CATEGORIES = ['ALL', 'FULLSTACK', 'BACKEND'];

export default function ProjectsSection({ projects, activeCategory, onCategoryChange, loading }) {
  return (
    <section id="projects" className="section projects-section">
      <div className="container">
        <div className="projects-toolbar">
          <div>
            <span className="section-eyebrow">Featured Work</span>
            <h2 className="section-title">Projects</h2>
          </div>

          <div className="filter-pills" role="group" aria-label="Filter projects by category">
            {CATEGORIES.map((category) => (
              <button
                key={category}
                type="button"
                className={`filter-pill ${activeCategory === category ? 'active' : ''}`}
                onClick={() => onCategoryChange(category)}
              >
                {category}
              </button>
            ))}
          </div>
        </div>

        {loading ? (
          <p style={{ color: 'var(--text-secondary)' }}>Loading projects...</p>
        ) : (
          <div className="projects-grid">
            {projects.map((project) => (
              <article key={project.id} className="project-card">
                <div className="project-thumb">
                  <img
                    src={assetUrl(project.imageUrl || '/images/ecommerce-preview.svg')}
                    alt={`${project.title} preview`}
                    loading="lazy"
                  />
                  <span className="project-category-tag">{project.category}</span>
                </div>

                <div className="project-body">
                  <h3>{project.title}</h3>
                  <p>{project.summary}</p>

                  <div className="tech-chips">
                    {(project.techStack || []).map((tech) => (
                      <span key={tech} className="tech-chip">
                        {tech}
                      </span>
                    ))}
                  </div>

                  <div className="project-links">
                    {project.githubUrl && (
                      <a
                        href={project.githubUrl}
                        target="_blank"
                        rel="noreferrer"
                        className="project-link"
                      >
                        <Github size={16} /> Source Code
                      </a>
                    )}
                    {project.liveUrl && (
                      <a
                        href={project.liveUrl}
                        target="_blank"
                        rel="noreferrer"
                        className="project-link"
                      >
                        <ExternalLink size={16} /> View Project
                      </a>
                    )}
                  </div>
                </div>
              </article>
            ))}
          </div>
        )}
      </div>
    </section>
  );
}
