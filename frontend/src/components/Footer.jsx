export default function Footer({ fullName }) {
  return (
    <footer className="footer">
      <div className="container footer-inner">
        <p>© {new Date().getFullYear()} {fullName}. Built with React.js, Java Spring Boot &amp; MySQL.</p>
        <a href="#home">Back to top ↑</a>
      </div>
    </footer>
  );
}
