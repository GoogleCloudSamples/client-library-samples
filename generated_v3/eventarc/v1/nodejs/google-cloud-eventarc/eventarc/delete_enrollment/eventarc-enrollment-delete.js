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

// [START eventarc_v1_eventarc_enrollment_delete]
'use strict';

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Deletes an Eventarc enrollment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location.
 * @param {string} enrollmentId - The identifier of the enrollment to delete.
 */
async function deleteEnrollment(projectId, locationId, enrollmentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/enrollments/${enrollmentId}`;

    const [operation] = await client.deleteEnrollment({name});
    await operation.promise();

    console.log(`Deleted enrollment: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Enrollment not found (projectId=${projectId}, locationId=${locationId}, enrollmentId=${enrollmentId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied to delete enrollment (projectId=${projectId}, locationId=${locationId}, enrollmentId=${enrollmentId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to delete enrollment (projectId=${projectId}, locationId=${locationId}, enrollmentId=${enrollmentId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteEnrollment };
// [END eventarc_v1_eventarc_enrollment_delete]