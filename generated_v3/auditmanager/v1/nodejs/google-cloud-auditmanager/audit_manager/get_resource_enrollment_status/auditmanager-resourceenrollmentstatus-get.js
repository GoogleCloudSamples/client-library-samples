/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// [START auditmanager_v1_auditmanager_resourceenrollmentstatus_get]
'use strict';

const {AuditManagerClient} = require('@google-cloud/auditmanager');

const client = new AuditManagerClient();

/**
 * Retrieves the enrollment status for a Google Cloud resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 * @param {string} resourceEnrollmentStatusId - The resource enrollment status ID.
 */
async function getResourceEnrollmentStatus(projectId, locationId, resourceEnrollmentStatusId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/resourceEnrollmentStatuses/${resourceEnrollmentStatusId}`;
    const [response] = await client.getResourceEnrollmentStatus({name});

    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Enrollment State: ${response.enrollmentState}`);
  } catch (err) {
    console.error(
      `error: Failed to get resource enrollment status for project=${projectId}, location=${locationId}, resourceEnrollmentStatusId=${resourceEnrollmentStatusId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {getResourceEnrollmentStatus};
// [END auditmanager_v1_auditmanager_resourceenrollmentstatus_get]