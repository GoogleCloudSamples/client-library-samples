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

'use strict';

// [START auditmanager_v1_auditmanager_enroll_resource]

const {AuditManagerClient} = require('@google-cloud/auditmanager');
const {status} = require('@grpc/grpc-js');

const client = new AuditManagerClient();

/**
 * Enrolls a Google Cloud resource into Audit Manager with an eligible Cloud Storage destination.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for Audit Manager, such as 'global'.
 * @param {string} bucketId - The Cloud Storage bucket to configure as an eligible destination.
 */
async function enrollResource(projectId, locationId, bucketId) {
  try {
    const scope = `projects/${projectId}/locations/${locationId}`;
    const destinations = [
      {
        eligibleGcsBucket: bucketId.startsWith('gs://')
          ? bucketId
          : `gs://${bucketId}`,
      },
    ];

    const [response] = await client.enrollResource({
      scope,
      destinations,
    });

    console.log(`Enrolled resource: ${response.name || scope}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify the resource enrollment state or unenroll before enrolling again: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: EnrollResource request failed for resource projects/${projectId}/locations/${locationId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END auditmanager_v1_auditmanager_enroll_resource]

module.exports = { enrollResource };