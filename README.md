# Java Project with GitHub Actions CI/CD

[![Java CI/CD Pipeline](https://github.com/tanay-telsinge-opus/github-actions-demo/actions/workflows/java-ci.yml/badge.svg)](https://github.com/tanay-telsinge-opus/github-actions-demo/actions)

A comprehensive demonstration of GitHub Actions CI/CD pipeline for Java projects.

## 📁 Project Structure

```
.
├── src/
│   ├── main/java/com/example/
│   │   ├── Application.java      # Entry point
│   │   └── Calculator.java       # Business logic
│   └── test/java/com/example/
│       └── CalculatorTest.java   # Unit tests
├── .github/workflows/
│   └── java-ci.yml               # CI/CD workflow
├── pom.xml                       # Maven configuration
├── Dockerfile                    # Docker build
└── README.md                     # Documentation
```

## 🚀 Workflow Overview

The GitHub Actions workflow (`java-ci.yml`) includes 5 jobs:

### 1. Build & Test 🔨
- Runs on **Ubuntu latest**
- Tests on **Java 11 and 17** (matrix build)
- Builds with Maven
- Runs JUnit tests
- Generates code coverage with JaCoCo
- Uploads test and coverage reports

### 2. Code Quality 📊
- Runs **after** build job (job dependency)
- SpotBugs analysis (bug detection)
- Checkstyle (code style checking)
- Non-blocking (doesn't fail pipeline)

### 3. Docker Build 🐳
- Builds Docker image
- **Only runs on main branch push** (conditional)
- Multi-stage build for optimization

### 4. Deploy 🚀
- Builds executable JAR
- **Only on main branch push**
- Placeholder for deployment commands

### 5. Summary 📋
- Shows final pipeline status
- **Always runs**, even if jobs fail

## 🎯 Key GitHub Actions Concepts

| Concept | Usage |
|---------|-------|
| **Events** | Triggered by push, pull_request, workflow_dispatch |
| **Matrix** | Tests on Java 11 & 17 simultaneously |
| **Job Dependencies** | `needs: build` |
| **Conditional Execution** | `if: github.ref == 'refs/heads/main'` |
| **Artifacts** | Upload test/coverage reports |
| **Caching** | Cache Maven dependencies for speed |
| **Environment Variables** | JAVA_VERSION, MAVEN_VERSION |
| **Contexts** | ${{ github.ref }}, ${{ matrix.java-version }} |

## 💻 Local Development

### Prerequisites
- Java 11+
- Maven 3.8.1+

### Build
```bash
mvn clean package
```

### Run Tests
```bash
mvn test
```

### Generate Coverage Report
```bash
mvn jacoco:report
```

### Run Application
```bash
java -jar target/java-app-1.0.0-jar-with-dependencies.jar
```

## 🐳 Docker

### Build Image
```bash
docker build -t java-app:latest .
```

### Run Container
```bash
docker run -it java-app:latest
```

## 📊 Workflow Triggers

The workflow runs automatically on:
- ✅ Push to `main` or `develop` branch
- ✅ Pull request to `main` branch
- ✅ Manual trigger (Actions tab → "Run workflow")

## 📈 Monitoring Runs

1. Go to **Actions** tab in GitHub
2. Click on a workflow run to see details
3. Click on a job to see step-by-step output
4. Download artifacts (test results, coverage reports)

## 🔐 Adding Secrets

For deployment, add secrets to repo settings:

1. Settings → Secrets and variables → Actions
2. Click "New repository secret"
3. Use in workflow: `${{ secrets.MY_SECRET }}`

## 🎓 Learning Outcomes

This project demonstrates:
- Setting up Java environment in GitHub Actions
- Running Maven builds in CI/CD
- Matrix builds (multiple configurations)
- Job dependencies and orchestration
- Conditional execution based on branch/event
- Artifact management
- Code quality analysis
- Docker integration
- Deployment automation

## 📚 Resources

- [GitHub Actions Documentation](https://docs.github.com/en/actions)
- [Workflow Syntax](https://docs.github.com/en/actions/using-workflows/workflow-syntax-for-github-actions)
- [GitHub Marketplace](https://github.com/marketplace?type=actions)

## 🤝 Next Steps

1. **Customize for your project** - Replace Calculator with your code
2. **Add more quality checks** - SonarQube, Checkstyle, SpotBugs
3. **Configure deployment** - AWS, GCP, Azure, Heroku
4. **Add notifications** - Slack, email on failures
5. **Add security scanning** - Snyk, OWASP dependency check

## 📝 License

MIT