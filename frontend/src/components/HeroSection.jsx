import { Download, Github, Linkedin, Mail, ArrowRight } from 'lucide-react';
import { assetUrl } from '../api/portfolioApi';

export default function HeroSection({ profile }) {
  const heroBg = assetUrl(
    profile.avatarUrl && profile.avatarUrl !== '/images/hero-bg.jpg'
      ? profile.avatarUrl
      : '/images/background.png'
  );

  return (
    <section
      id="home"
      className="hero hero-with-bg"
      style={{
        backgroundImage: `url('${heroBg}')`
      }}
    >
      <div className="container hero-content">
        <div className="hero-text-col">
          <span className="hero-badge">{profile.headline}</span>
          <h1 className="hero-title">
            Hi, I&apos;m <span>Nagesh</span>
            <br />
            from Andhra Pradesh
          </h1>
          <p className="hero-subtitle">{profile.subHeadline}</p>

          <div className="hero-actions">
            <a href="#projects" className="btn btn-primary">
              Explore Projects <ArrowRight size={18} />
            </a>
            <a href={assetUrl(profile.cvUrl)} download className="btn btn-outline">
              <Download size={18} /> Download CV
            </a>
          </div>

          <div className="hero-socials">
            <a
              href={profile.githubUrl}
              target="_blank"
              rel="noreferrer"
              className="social-pill"
              aria-label="GitHub profile"
            >
              <Github size={16} /> GitHub
            </a>
            <a
              href={profile.linkedinUrl}
              target="_blank"
              rel="noreferrer"
              className="social-pill"
              aria-label="LinkedIn profile"
            >
              <Linkedin size={16} /> LinkedIn
            </a>
            <a href={`mailto:${profile.email}`} className="social-pill" aria-label="Email Nagesh">
              <Mail size={16} /> Email
            </a>
          </div>
        </div>
      </div>
    </section>
  );
}
