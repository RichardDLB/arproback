-- =============================================================================
-- Seed de datos reales 2026 — Portfolio Richard López (Argentina Programa)
-- Motor: MySQL 8 (ejecutar DESPUÉS del primer arranque de Spring Boot,
-- cuando Hibernate ya haya creado/actualizado las tablas con ddl-auto=update).
-- Idempotente: puede ejecutarse varias veces sin duplicar registros.
-- =============================================================================

-- 0. Ampliar columnas existentes (Hibernate ddl-auto=update NO modifica el largo de VARCHAR ya creados)
ALTER TABLE persona
    MODIFY nombre_persona VARCHAR(120),
    MODIFY apellido_persona VARCHAR(120),
    MODIFY profesion_persona VARCHAR(200),
    MODIFY img_banner_persona VARCHAR(500),
    MODIFY img_perfil_persona VARCHAR(500),
    MODIFY email_persona VARCHAR(180),
    MODIFY tex_pre_persona VARCHAR(1000);

ALTER TABLE experiencia
    MODIFY nombre_experiencia VARCHAR(200),
    MODIFY descripcion_experiencia VARCHAR(1000);

ALTER TABLE educacion
    MODIFY nombre_educacion VARCHAR(200),
    MODIFY descripcion_educacion VARCHAR(1000);

ALTER TABLE proyecto
    MODIFY nombre_proyecto VARCHAR(200),
    MODIFY descripcion_proyecto VARCHAR(1000),
    MODIFY img1proyecto VARCHAR(500),
    MODIFY img2proyecto VARCHAR(500),
    MODIFY img3proyecto VARCHAR(500);

-- 1. PERSONA (Perfil principal)
INSERT INTO persona (
    nombre_persona,
    apellido_persona,
    profesion_persona,
    img_banner_persona,
    img_perfil_persona,
    email_persona,
    tex_pre_persona
)
SELECT
    'Richard',
    'López',
    'Desarrollador Frontend | React · Angular · TypeScript · Node.js',
    'assets/img/bannerImg.jpg',
    'https://github.com/RichardDLB.png',
    'richardlopezbolivar.ar@gmail.com',
    'Desarrollador Web enfocado en Frontend (React, Angular, TypeScript) con experiencia práctica en Backend con Node.js y Express. Estudiante del último año de la Tecnicatura Superior en Desarrollo de Software (IFTS N°18) y Licenciado en Comunicación Social, con experiencia freelance (ArCo Estudio Web) y como Workshop Leader en TUMO Buenos Aires.'
WHERE NOT EXISTS (
    SELECT 1 FROM persona WHERE nombre_persona = 'Richard' AND apellido_persona = 'López'
);

-- 2. EXPERIENCIA
INSERT INTO experiencia (nombre_experiencia, descripcion_experiencia)
SELECT
    'Desarrollador Web Freelance — ArCo Estudio Web (Dic 2023 – Actualidad)',
    'Diseño y desarrollo de sitios web y landing pages responsive para comercios y empresas locales (Carlitos Performance, M. Rubio Topografía, El Ingeniero C&L, Tintico Cafetería y ArCo Estudio Web). Maquetación semántica, catálogos, selectores de moneda y flujos de contacto a WhatsApp con foco en rendimiento móvil.'
WHERE NOT EXISTS (
    SELECT 1 FROM experiencia WHERE nombre_experiencia = 'Desarrollador Web Freelance — ArCo Estudio Web (Dic 2023 – Actualidad)'
);

INSERT INTO experiencia (nombre_experiencia, descripcion_experiencia)
SELECT
    'Workshop Leader de Programación — TUMO Buenos Aires (Feb 2026 – Dic 2026)',
    'Dictado de talleres prácticos de JavaScript (fundamentos, condicionales, funciones, temporizadores) con proyecto final en turtle.js, además de POO, arrays y objetos acompañando a estudiantes en la creación de videojuegos con p5.js.'
WHERE NOT EXISTS (
    SELECT 1 FROM experiencia WHERE nombre_experiencia = 'Workshop Leader de Programación — TUMO Buenos Aires (Feb 2026 – Dic 2026)'
);

-- 3. EDUCACIÓN Y CERTIFICACIONES (CV 2026 + LinkedIn)
INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'Tecnicatura Superior en Desarrollo de Software — IFTS N°18 (2024 – En curso)',
    'CABA, Argentina. Último año (6 materias restantes). Formación práctica en POO, bases de datos relacionales, arquitectura backend, desarrollo móvil y gestión de proyectos.'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'Tecnicatura Superior en Desarrollo de Software — IFTS N°18 (2024 – En curso)'
);

INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'Licenciatura en Comunicación Social y Periodismo — Univ. del Quindío (2012)',
    'Colombia. Base estratégica en redacción clara, comunicación digital, síntesis de información y trabajo con usuarios y clientes.'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'Licenciatura en Comunicación Social y Periodismo — Univ. del Quindío (2012)'
);

INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'Innova Lab 2026 · 2.ª Edición — GCBA / Talento Tech (Dic 2026)',
    'Laboratorio interdisciplinario de 13 semanas (30 equipos, Scrum). Equipo N° 20 (Habilitación Inteligente): seleccionado entre 12 equipos finalistas para el Demo Day en el Auditorio Uspallata y publicado en innovalab.bue.edu.ar.'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'Innova Lab 2026 · 2.ª Edición — GCBA / Talento Tech (Dic 2026)'
);

INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'Back-End / Node.js (80 hs) — Talento Tech (Dic 2026)',
    'Ministerio de Educación GCBA. Desarrollo de APIs REST con Node.js y Express, arquitectura en capas, autenticación JWT, bcryptjs y persistencia en Firebase Firestore.'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'Back-End / Node.js (80 hs) — Talento Tech (Dic 2026)'
);

INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'Google AI: Gemini, GenAI y Agentes con ADK (Dic 2026)',
    '4 certificaciones de Google: Introduction to Generative AI, Create Your First Gemini Application, Enterprise Agents and Use Cases y Build Your First Agent with Agent Development Kit (ADK).'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'Google AI: Gemini, GenAI y Agentes con ADK (Dic 2026)'
);

INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'React JS (80 hs) — Talento Tech (Jul 2026)',
    'Ministerio de Educación GCBA. Componentes reutilizables, hooks, manejo de estado, React Router e integración con Firebase.'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'React JS (80 hs) — Talento Tech (Jul 2026)'
);

INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'Power BI (8 hs) — Santander Open Academy (Sep 2025)',
    'Transformación de datos, modelado básico y tableros visuales. ID de credencial: OA-2025-0917001728747.'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'Power BI (8 hs) — Santander Open Academy (Sep 2025)'
);

INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'JavaScript Essentials 1 (JSE) — Cisco Networking Academy (Mar 2024)',
    'Fundamentos de JavaScript, estructuras de control, funciones y resolución algorítmica.'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'JavaScript Essentials 1 (JSE) — Cisco Networking Academy (Mar 2024)'
);

INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'Codo a Codo 4.0 · Full Stack Java — GCBA (Ene 2024)',
    'Desarrollo web full-stack con HTML, CSS, JavaScript, Bootstrap, Java y bases de datos MySQL.'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'Codo a Codo 4.0 · Full Stack Java — GCBA (Ene 2024)'
);

INSERT INTO educacion (nombre_educacion, descripcion_educacion)
SELECT
    'Argentina Programa · #YoProgramo (Jul 2023)',
    'Perfil Web Full Stack Junior (Ministerio de Economía de la Nación). Aplicación web SPA con Angular, API REST con Spring Boot, JWT y MySQL.'
WHERE NOT EXISTS (
    SELECT 1 FROM educacion WHERE nombre_educacion = 'Argentina Programa · #YoProgramo (Jul 2023)'
);

-- 4. HABILIDADES (Hard & Soft)
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'HTML5 & CSS3', '90' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'HTML5 & CSS3');
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'JavaScript (ES6+)', '85' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'JavaScript (ES6+)');
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'React', '80' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'React');
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'Angular', '80' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'Angular');
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'TypeScript', '78' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'TypeScript');
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'Node.js & Express', '75' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'Node.js & Express');
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'Java & Spring Boot', '68' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'Java & Spring Boot');
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'SQL (MySQL / SQLite)', '75' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'SQL (MySQL / SQLite)');
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'Git & GitHub', '85' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'Git & GitHub');
INSERT INTO habilidad (nombre_habilidad, porcentaje_habilidad)
SELECT 'Comunicación & UX', '95' WHERE NOT EXISTS (SELECT 1 FROM habilidad WHERE nombre_habilidad = 'Comunicación & UX');

-- 5. PROYECTOS
INSERT INTO proyecto (nombre_proyecto, descripcion_proyecto, img1proyecto, img2proyecto, img3proyecto)
SELECT
    'Habilitación Inteligente (Innova Lab 2026)',
    'React 19, Vite, Tailwind CSS, MapLibre GL, Obelisco V2 y FastAPI. Seleccionado entre 12 de 30 equipos para el Demo Day (Auditorio Uspallata, GCBA). Demo: https://habilitacioninteligente.vercel.app/',
    'https://arcoestudioweb.com/assets/img/og-arco-estudio.png',
    '',
    ''
WHERE NOT EXISTS (
    SELECT 1 FROM proyecto WHERE nombre_proyecto = 'Habilitación Inteligente (Innova Lab 2026)'
);

INSERT INTO proyecto (nombre_proyecto, descripcion_proyecto, img1proyecto, img2proyecto, img3proyecto)
SELECT
    'TAR Aula (App de escritorio macOS)',
    'Electron 43, Node.js y SSH2. Control remoto centralizado para aulas de Macs en TUMO Núñez (equipo de 3 personas): silenciar, limpiar escritorios, abrir apps y reiniciar equipos.',
    'assets/img/bannerImg.jpg',
    '',
    ''
WHERE NOT EXISTS (
    SELECT 1 FROM proyecto WHERE nombre_proyecto = 'TAR Aula (App de escritorio macOS)'
);

INSERT INTO proyecto (nombre_proyecto, descripcion_proyecto, img1proyecto, img2proyecto, img3proyecto)
SELECT
    'ArCo Estudio Web',
    'HTML5, CSS3 modular, JS vanilla, SEO y Schema.org JSON-LD. Landing page comercial en producción para diseño web y comunicación. Demo: https://arcoestudioweb.com/',
    'https://arcoestudioweb.com/assets/img/og-arco-estudio.png',
    '',
    ''
WHERE NOT EXISTS (
    SELECT 1 FROM proyecto WHERE nombre_proyecto = 'ArCo Estudio Web'
);

INSERT INTO proyecto (nombre_proyecto, descripcion_proyecto, img1proyecto, img2proyecto, img3proyecto)
SELECT
    'API REST de Productos (Talento Tech)',
    'Node.js, Express, Firebase Firestore, JWT y bcryptjs. Arquitectura en capas con despliegue en Vercel. Repo: https://github.com/richarddlb/BackEnd-Node.js-Express-TalentoTech',
    'assets/img/bannerImg.jpg',
    '',
    ''
WHERE NOT EXISTS (
    SELECT 1 FROM proyecto WHERE nombre_proyecto = 'API REST de Productos (Talento Tech)'
);

INSERT INTO proyecto (nombre_proyecto, descripcion_proyecto, img1proyecto, img2proyecto, img3proyecto)
SELECT
    'E-commerce Web SPA (Talento Tech)',
    'React 19, Vite, React Router y Firebase. Tienda interactiva desplegada en GitHub Pages: https://richarddlb.github.io/Ecommerce-React-Js-Talento-Tech/',
    'assets/img/bannerImg.jpg',
    '',
    ''
WHERE NOT EXISTS (
    SELECT 1 FROM proyecto WHERE nombre_proyecto = 'E-commerce Web SPA (Talento Tech)'
);

INSERT INTO proyecto (nombre_proyecto, descripcion_proyecto, img1proyecto, img2proyecto, img3proyecto)
SELECT
    'Portfolio Interactivo estilo Terminal',
    'Angular 19, TypeScript, Angular Signals y CSS3 puro con sistema de ventanas interactivas. Demo: https://richarddlb.github.io/portfolio/',
    'assets/img/bannerImg.jpg',
    '',
    ''
WHERE NOT EXISTS (
    SELECT 1 FROM proyecto WHERE nombre_proyecto = 'Portfolio Interactivo estilo Terminal'
);
