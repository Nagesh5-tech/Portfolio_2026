import { useEffect, useState } from 'react';
import { fetchPortfolioOverview, fetchProjects } from './api/portfolioApi';
import { FALLBACK_PORTFOLIO } from './data/fallbackPortfolio';
import Navbar from './components/Navbar';
import HeroSection from './components/HeroSection';
import AboutSection from './components/AboutSection';
import ServicesSection from './components/ServicesSection';
import ProjectsSection from './components/ProjectsSection';
import ContactSection from './components/ContactSection';
import Footer from './components/Footer';

export default function App() {
  const [portfolio, setPortfolio] = useState(FALLBACK_PORTFOLIO);
  const [projects, setProjects] = useState(FALLBACK_PORTFOLIO.projects);
  const [activeCategory, setActiveCategory] = useState('ALL');
  const [projectsLoading, setProjectsLoading] = useState(false);
  const [apiConnected, setApiConnected] = useState(false);

  useEffect(() => {
    let ignore = false;
    async function loadPortfolio() {
      try {
        const data = await fetchPortfolioOverview();
        if (!ignore && data) {
          setPortfolio(data);
          setProjects(data.projects || []);
          setApiConnected(true);
        }
      } catch {
        if (!ignore) {
          setApiConnected(false);
        }
      }
    }
    loadPortfolio();
    return () => {
      ignore = true;
    };
  }, []);

  async function handleCategoryChange(category) {
    setActiveCategory(category);
    if (!apiConnected) {
      const filtered =
        category === 'ALL'
          ? FALLBACK_PORTFOLIO.projects
          : FALLBACK_PORTFOLIO.projects.filter((p) => p.category === category);
      setProjects(filtered);
      return;
    }

    setProjectsLoading(true);
    try {
      const list = await fetchProjects(category);
      setProjects(list);
    } catch {
      const filtered =
        category === 'ALL'
          ? portfolio.projects
          : portfolio.projects.filter((p) => p.category === category);
      setProjects(filtered);
    } finally {
      setProjectsLoading(false);
    }
  }

  return (
    <>
      <Navbar />
      <main>
        <HeroSection profile={portfolio.profile} />
        <AboutSection
          profile={portfolio.profile}
          skills={portfolio.skills}
          education={portfolio.education}
          experiences={portfolio.experiences}
        />
        <ServicesSection />
        <ProjectsSection
          projects={projects}
          activeCategory={activeCategory}
          onCategoryChange={handleCategoryChange}
          loading={projectsLoading}
        />
        <ContactSection profile={portfolio.profile} />
      </main>
      <Footer fullName={portfolio.profile.fullName} />
    </>
  );
}
