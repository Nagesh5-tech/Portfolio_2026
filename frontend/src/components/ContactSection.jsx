import { useState } from 'react';
import { Download, Github, Instagram, Linkedin, Mail, MapPin, Phone, Send } from 'lucide-react';
import { assetUrl, isStaticPagesMode, submitContactMessage } from '../api/portfolioApi';

const INITIAL_FORM = {
  senderName: '',
  senderEmail: '',
  subject: '',
  message: ''
};

export default function ContactSection({ profile }) {
  const [form, setForm] = useState(INITIAL_FORM);
  const [fieldErrors, setFieldErrors] = useState({});
  const [submitting, setSubmitting] = useState(false);
  const [feedback, setFeedback] = useState(null);

  function handleChange(event) {
    const { name, value } = event.target;
    setForm((prev) => ({ ...prev, [name]: value }));
    if (fieldErrors[name]) {
      setFieldErrors((prev) => ({ ...prev, [name]: '' }));
    }
  }

  async function handleSubmit(event) {
    event.preventDefault();
    setSubmitting(true);
    setFeedback(null);
    setFieldErrors({});

    if (isStaticPagesMode()) {
      const subject = encodeURIComponent(form.subject || `Portfolio Inquiry from ${form.senderName}`);
      const body = encodeURIComponent(
        `Name: ${form.senderName}\nEmail: ${form.senderEmail}\n\n${form.message}`
      );
      window.location.href = `mailto:${profile.email}?subject=${subject}&body=${body}`;
      setFeedback({
        type: 'success',
        text: 'Opening your email app to send the message directly.'
      });
      setSubmitting(false);
      return;
    }

    try {
      await submitContactMessage(form);
      setFeedback({
        type: 'success',
        text: 'Thank you! Your message has been saved to the database.'
      });
      setForm(INITIAL_FORM);
    } catch (error) {
      setFieldErrors(error.fieldErrors || {});
      setFeedback({
        type: 'error',
        text: error.message || 'Unable to send message right now. Please make sure the Java backend is running.'
      });
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <section id="contact" className="section">
      <div className="container">
        <div className="section-header">
          <span className="section-eyebrow">Get In Touch</span>
          <h2 className="section-title">Contact Me</h2>
        </div>

        <div className="contact-grid">
          <div className="contact-card">
            <h3>Let&apos;s connect</h3>
            <p style={{ color: 'var(--text-secondary)', marginTop: '8px', fontSize: '0.94rem' }}>
              Open to Java Developer, Full-Stack Developer, and entry-level Software Engineering opportunities.
            </p>

            <div className="contact-info-list">
              <a href={`mailto:${profile.email}`} className="contact-info-item">
                <Mail size={18} />
                <span>{profile.email}</span>
              </a>
              <a href={`tel:${profile.phone}`} className="contact-info-item">
                <Phone size={18} />
                <span>{profile.phone}</span>
              </a>
              <div className="contact-info-item">
                <MapPin size={18} />
                <span>{profile.location}</span>
              </div>
            </div>

            <div className="hero-socials" style={{ marginBottom: '22px', flexWrap: 'wrap' }}>
              <a href={profile.githubUrl} target="_blank" rel="noreferrer" className="social-pill">
                <Github size={16} /> GitHub
              </a>
              <a href={profile.linkedinUrl} target="_blank" rel="noreferrer" className="social-pill">
                <Linkedin size={16} /> LinkedIn
              </a>
              {profile.instagramUrl && (
                <a href={profile.instagramUrl} target="_blank" rel="noreferrer" className="social-pill">
                  <Instagram size={16} /> Instagram
                </a>
              )}
            </div>

            <a href={assetUrl(profile.cvUrl)} download className="btn btn-primary">
              <Download size={18} /> Download Resume (PDF)
            </a>
          </div>

          <form className="contact-card" onSubmit={handleSubmit} noValidate>
            <div className="form-group">
              <label htmlFor="senderName">Your Name</label>
              <input
                id="senderName"
                name="senderName"
                type="text"
                className="form-control"
                placeholder="Enter your name"
                value={form.senderName}
                onChange={handleChange}
                required
              />
              {fieldErrors.senderName && <p className="field-error">{fieldErrors.senderName}</p>}
            </div>

            <div className="form-group">
              <label htmlFor="senderEmail">Your Email</label>
              <input
                id="senderEmail"
                name="senderEmail"
                type="email"
                className="form-control"
                placeholder="you@example.com"
                value={form.senderEmail}
                onChange={handleChange}
                required
              />
              {fieldErrors.senderEmail && <p className="field-error">{fieldErrors.senderEmail}</p>}
            </div>

            <div className="form-group">
              <label htmlFor="subject">Subject</label>
              <input
                id="subject"
                name="subject"
                type="text"
                className="form-control"
                placeholder="Job opportunity / Project collaboration"
                value={form.subject}
                onChange={handleChange}
              />
              {fieldErrors.subject && <p className="field-error">{fieldErrors.subject}</p>}
            </div>

            <div className="form-group">
              <label htmlFor="message">Message</label>
              <textarea
                id="message"
                name="message"
                rows={5}
                className="form-control"
                placeholder="Write your message (at least 10 characters)..."
                value={form.message}
                onChange={handleChange}
                required
              />
              {fieldErrors.message && <p className="field-error">{fieldErrors.message}</p>}
            </div>

            <button type="submit" className="btn btn-primary" disabled={submitting}>
              <Send size={17} /> {submitting ? 'Sending...' : 'Send Message'}
            </button>

            {feedback && <div className={`form-feedback ${feedback.type}`}>{feedback.text}</div>}
          </form>
        </div>
      </div>
    </section>
  );
}
