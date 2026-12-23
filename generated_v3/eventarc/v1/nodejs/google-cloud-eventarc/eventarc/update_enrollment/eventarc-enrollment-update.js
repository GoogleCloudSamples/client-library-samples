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

// [START eventarc_v1_eventarc_enrollment_update]

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Use the updateEnrollment method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} enrollmentId - The caller-chosen resource ID of the existing enrollment.
 */
async function updateEnrollment(projectId, locationId, enrollmentId) {
  try {
    const enrollment = {
      name: `projects/${projectId}/locations/${locationId}/enrollments/${enrollmentId}`,
      displayName: 'Updated Sample Enrollment',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [operation] = await client.updateEnrollment({
      enrollment,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated enrollment: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateEnrollment request failed for enrollment ${enrollmentId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END eventarc_v1_eventarc_enrollment_update]

module.exports = { updateEnrollment };