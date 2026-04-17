-- Expanded data examples (approximately 2 times more)

-- Table task (was 4, now 9)
INSERT INTO task (title, description, status) VALUES
('Develop REST API', 'Create endpoints for task management', 'IN_PROGRESS'),
('Write documentation', 'Document all endpoints in Swagger', 'NEW'),
('Conduct code review', 'Review colleagues'' code and leave comments', 'DONE'),
('Set up CI/CD', 'Configure pipelines in GitLab', 'IN_PROGRESS'),
('Optimize SQL queries', 'Improve report performance', 'NEW'),
('Set up monitoring', 'Connect Prometheus and Grafana', 'IN_PROGRESS'),
('Update dependencies', 'Update library versions to latest', 'DONE'),
('Conduct load testing', 'Test system under high load', 'NEW'),
('Write DB migrations', 'Create scripts for schema updates', 'IN_PROGRESS');

-- Table time_record (was 5, now 11)
INSERT INTO time_record (employee_id, task_id, start_time, end_time, description) VALUES
(101, 1, '2025-04-10 09:00:00', '2025-04-10 12:30:00', 'Writing controllers'),
(102, 1, '2025-04-11 10:00:00', '2025-04-11 11:30:00', 'Configuring routes'),
(101, 2, '2025-04-12 14:00:00', '2025-04-12 16:00:00', 'Creating openapi.yaml'),
(103, 3, '2025-04-09 11:00:00', '2025-04-09 12:00:00', NULL),
(102, 4, '2025-04-10 13:00:00', '2025-04-10 15:30:00', 'Configuring runners'),
(104, 5, '2025-04-13 09:30:00', '2025-04-13 11:00:00', 'Analyzing slow queries'),
(101, 5, '2025-04-14 14:00:00', '2025-04-14 17:00:00', 'Rewriting JOINs'),
(105, 6, '2025-04-11 15:00:00', '2025-04-11 16:30:00', 'Installing exporters'),
(103, 6, '2025-04-12 10:00:00', '2025-04-12 12:00:00', 'Configuring dashboards'),
(102, 7, '2025-04-08 11:00:00', '2025-04-08 12:00:00', 'Updating Spring Boot'),
(104, 9, '2025-04-13 08:00:00', '2025-04-13 09:30:00', 'Writing migration for users');