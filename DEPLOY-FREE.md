# Publish the database-free demo with GitHub Pages

1. Push the updated repository to GitHub.
2. Open the repository → **Settings** → **Pages**.
3. Under **Build and deployment**, choose **Deploy from a branch**.
4. Select branch **main** and folder **/docs**, then click **Save**.
5. Wait for the Pages deployment to finish. Open the URL shown in the Pages section.

The demo is static HTML/CSS/JavaScript. It uses fictional sample data stored only in the visitor's browser via localStorage. It does not require Render, Supabase, PostgreSQL, MariaDB or a server process.

The original Spring Boot and SQL source remains in the repository as project source/SQL demonstration.
