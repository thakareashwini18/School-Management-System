# AWS EC2 Deployment Using Ansible

## Project Overview
Deployed the School Management System (Spring Boot + MySQL) on AWS EC2 using Ansible automation.

## Architecture
- ControlNode: AWS EC2 instance running Ansible.
- ManageNode: AWS EC2 instance hosting the application and MySQL.
- Application: Spring Boot, Java and Maven.
- Database: MySQL.

## Deployment Steps
1. Created two Ubuntu EC2 instances on AWS.
2. Configured SSH access from ControlNode to ManageNode.
3. Created an Ansible inventory and deployment playbook.
4. Installed Java, MySQL and required packages.
5. Created the MySQL database and application user.
6. Cloned the application from GitHub.
7. Built the application using Maven.
8. Configured a systemd service to run the application.
9. Migrated existing MySQL records to AWS.
10. Verified the live application and database operations.

## Verification
- Application accessible through port 8080.
- HTTP response: 200 OK.
- Verified 6 students, 3 teachers and 5 classes.
- Tested application update functionality.

## Files
- `deploy.yml`: Ansible deployment playbook.
- `inventory.example.ini`: Example Ansible inventory.

## Requirements
- Two Ubuntu EC2 instances.
- Ansible installed on ControlNode.
- SSH access to ManageNode.
- Java and MySQL installed automatically by the playbook.

## Security
Replace the database password placeholder and example inventory IP with your own values before deployment. Never commit private SSH keys or database backups.
