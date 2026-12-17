# MyFinance — Personal Financial Management System

A portfolio project built with Java 17, Spring Boot, MariaDB, HTML, CSS and JavaScript. It demonstrates a personal-finance dashboard concept: income and expenses, loan tracking, savings goals and monthly budgets in LKR.

## Online portfolio demo (database-free)
The `docs/` folder contains a static demo version suitable for GitHub Pages. It uses sample data and browser `localStorage`; it does not call the Spring Boot API or require a hosted database. Changes made in the demo stay in that browser only and can be cleared by clearing the site's storage.

To enable GitHub Pages: open repository **Settings → Pages**, choose **Deploy from a branch**, select **main** and folder **/docs**, then Save. After publishing, GitHub provides the public website URL.

## Source code and SQL
- `src/` — original Spring Boot REST API and frontend source.
- `database/schema.sql` — MariaDB schema design for transactions, loans, savings goals and budgets. This is included for source-code/SQL demonstration; the hosted static demo does not connect to it.
- `docs/` — database-free portfolio demo website.

## Technologies
Java 17 · Spring Boot · Spring Data JPA · MariaDB / SQL · HTML5 · CSS3 · JavaScript · Chart.js · GitHub Pages

## Important demo note
This is a single-user learning/portfolio demonstration, not a production financial service. The online demo uses fictional sample data only. Do not enter real financial information.
