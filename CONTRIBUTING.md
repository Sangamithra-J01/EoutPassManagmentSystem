# Contributing to EOutpass

Thank you for your interest in contributing to EOutpass! This document provides guidelines for contributing.

## Code of Conduct

- Be respectful and inclusive
- Provide constructive feedback
- Help others learn and grow

## Getting Started

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit changes: `git commit -m 'Add your feature'`
4. Push to branch: `git push origin feature/your-feature`
5. Open a Pull Request

## Development Setup

### Backend
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```

## Coding Standards

### Java (Backend)
- Follow Google Java Style Guide
- Use meaningful variable names
- Add JavaDoc for public methods
- Keep methods focused and small
- Use dependency injection
- Handle exceptions appropriately

### JavaScript (Frontend)
- Use ES6+ syntax
- Use functional components and hooks
- Prop validation with PropTypes
- Meaningful component and function names
- Keep components reusable
- Use consistent formatting

## Git Workflow

### Branch Naming
- `feature/description` - New features
- `bugfix/description` - Bug fixes
- `hotfix/description` - Critical fixes
- `docs/description` - Documentation

### Commit Messages
```
Type: Brief description

Detailed explanation if needed

Fixes #123
```

Types: `feat`, `fix`, `docs`, `style`, `refactor`, `test`, `chore`

## Testing

### Backend
```bash
mvn test
```

### Frontend
```bash
npm run lint
```

## Pull Request Process

1. Update documentation if needed
2. Add tests for new features
3. Ensure all tests pass
4. Keep commits clean and meaningful
5. Request review from maintainers
6. Address feedback promptly

## Issues

- Check existing issues before creating new ones
- Be descriptive and include steps to reproduce
- Include error messages and logs
- Suggest solutions if possible

## Documentation

- Update README for new features
- Add inline comments for complex code
- Document API changes
- Keep docs up-to-date

## Release Process

1. Update version in pom.xml and package.json
2. Update CHANGELOG
3. Create release tag
4. Build and deploy
5. Update documentation

## Questions?

- Open an issue for discussion
- Email: support@eoutpass.com

## License

By contributing, you agree that your contributions will be licensed under MIT.

---

We appreciate your contributions!
