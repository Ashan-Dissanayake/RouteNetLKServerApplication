-- ============================================================================
-- RouteNetLK - DAST Authenticated Test User & Full Privileges Seed Script
-- ============================================================================

-- Ensure password column supports BCrypt (60 chars) in test DB
ALTER TABLE `user` MODIFY COLUMN `password` VARCHAR(255) DEFAULT NULL;

-- 1. Insert Master Branch
INSERT IGNORE INTO `branch` (`id`, `name`, `code`, `address`, `telephone`, `email`, `docreated`, `branchtype_id`, `remarks`, `branchstatus_id`, `deleted`, `regionaloffice_id`)
VALUES (1, 'Colombo Central Depot', 'CLM0001', 'Colombo 11', '0112345678', 'colombo@routenet.lk', '2025-01-01', 1, 'DAST Test Branch', 1, b'0', 1);

-- 2. Insert Master Employee
INSERT IGNORE INTO `employee` (`id`, `number`, `fullname`, `callingname`, `nic`, `gender_id`, `mobile`, `email`, `address`, `emergencycontact`, `branch_id`, `department_id`, `designation_id`, `employeetype_id`, `doj`, `employeestatus_id`, `deleted`)
VALUES (1, 'EMP0000001', 'System Administrator', 'Admin', '199012345678', 1, '0771234567', 'admin@routenet.lk', 'Colombo', '0777654321', 1, 3, 4, 1, '2025-01-01', 1, b'0');

-- 3. Ensure Operation record exists for Privilege FK
INSERT IGNORE INTO `operation` (`id`, `displayname`, `operation`, `module_id`) VALUES (1, 'MANAGE', 'MANAGE', 1);

-- 4. Insert Admin User (Password: testAdminPassword@2026)
-- Note: Uses BCrypt hash of 'testAdminPassword@2026'
INSERT IGNORE INTO `user` (`id`, `employee_id`, `username`, `password`, `usertype_id`, `userstatus_id`, `accountlocked`, `recoverycodeused`, `remarks`)
VALUES (1, 1, 'admin', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', 3, 1, b'0', b'0', 'DAST Automated Scan User');

-- 5. Assign Role (id=1 from data.sql) to Admin User
INSERT IGNORE INTO `userrole` (`id`, `user_id`, `role_id`) VALUES (1, 1, 1);

-- 6. Insert Full SYSTEM_ADMIN Privileges for Role 1
INSERT IGNORE INTO `privilege` (`authority`, `role_id`, `module_id`, `operation_id`) VALUES
('branch-add', 1, 2, 1), ('branch-delete', 1, 2, 1), ('branch-update', 1, 2, 1), ('branch-view', 1, 2, 1),
('conductor-add', 1, 4, 1), ('conductor-update', 1, 4, 1), ('conductor-view', 1, 4, 1),
('driver-view', 1, 4, 1), ('report-view', 1, 18, 1),
('employee-add', 1, 3, 1), ('employee-delete', 1, 3, 1), ('employee-update', 1, 3, 1), ('employee-view', 1, 3, 1),
('fare-collection-add', 1, 13, 1), ('fare-collection-reconcile', 1, 13, 1), ('fare-collection-view', 1, 13, 1),
('grn-update', 1, 16, 1), ('grn-view', 1, 16, 1),
('incident-add', 1, 11, 1), ('incident-close', 1, 11, 1), ('incident-pending-allocation', 1, 11, 1),
('incident-resolve', 1, 11, 1), ('incident-start', 1, 11, 1),
('incident-vehicle-allocation-add', 1, 12, 1), ('incident-vehicle-allocation-cancelled', 1, 12, 1),
('incident-vehicle-allocation-in-progress', 1, 12, 1), ('incident-vehicle-allocation-released', 1, 12, 1),
('incident-vehicle-allocation-view', 1, 12, 1), ('incident-vehicle-recovery', 1, 12, 1), ('incident-view', 1, 11, 1),
('part-request-add', 1, 15, 1), ('part-request-approve', 1, 15, 1), ('part-request-reject', 1, 15, 1),
('part-request-update', 1, 15, 1), ('part-request-view', 1, 15, 1),
('part-add', 1, 14, 1), ('part-delete', 1, 14, 1), ('part-update', 1, 14, 1), ('part-view', 1, 14, 1),
('permit-add', 1, 7, 1), ('permit-transfer', 1, 7, 1), ('permit-view', 1, 7, 1),
('privilege-assign', 1, 1, 1), ('privilege-revoke', 1, 1, 1), ('privilege-view', 1, 1, 1),
('roster-add', 1, 10, 1), ('roster-view', 1, 10, 1),
('roster-shift-assignment-approved', 1, 10, 1), ('roster-shift-assignment-cancelled', 1, 10, 1),
('roster-shift-assignment-generate', 1, 10, 1), ('roster-shift-assignment-view', 1, 10, 1),
('trip-activate', 1, 8, 1), ('trip-add', 1, 8, 1), ('trip-discontinue', 1, 8, 1), ('trip-suspend', 1, 8, 1), ('trip-view', 1, 8, 1),
('trip-execution-arrived', 1, 9, 1), ('trip-execution-breakdown', 1, 9, 1), ('trip-execution-cancelled', 1, 9, 1),
('trip-execution-checked-in', 1, 9, 1), ('trip-execution-completed', 1, 9, 1), ('trip-execution-dispatched', 1, 9, 1),
('trip-execution-generate-assignments', 1, 9, 1), ('trip-execution-initialize', 1, 9, 1), ('trip-execution-view', 1, 9, 1),
('user-add', 1, 1, 1), ('user-change-password', 1, 1, 1), ('user-delete', 1, 1, 1), ('user-reset-password', 1, 1, 1),
('user-role-assign', 1, 1, 1), ('user-role-replace', 1, 1, 1), ('user-role-revoke', 1, 1, 1), ('user-role-view', 1, 1, 1),
('user-update', 1, 1, 1), ('user-view', 1, 1, 1),
('vehicle-add', 1, 5, 1), ('vehicle-update', 1, 5, 1), ('vehicle-delete', 1, 5, 1), ('vehicle-view', 1, 5, 1),
('vehicle-service-add', 1, 17, 1), ('vehicle-service-complete', 1, 17, 1), ('vehicle-service-hold', 1, 17, 1),
('vehicle-service-start', 1, 17, 1), ('vehicle-service-view', 1, 17, 1);
