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

// [START bigqueryreservation_v1_reservationservice_assignment_update]

const {ReservationServiceClient} = require('@google-cloud/bigquery-reservation');
const {status} = require('@grpc/grpc-js');

const client = new ReservationServiceClient();

/**
 * Use the updateAssignment method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The BigQuery location for the reservation (for example, 'us-central1' or 'US').
 * @param {string} reservationId - The ID of the reservation that contains the assignment.
 * @param {string} assignmentId - The ID of the assignment to update.
 */
async function updateAssignment(projectId, locationId, reservationId, assignmentId) {
  try {
    const assignment = {
      name: `projects/${projectId}/locations/${locationId}/reservations/${reservationId}/assignments/${assignmentId}`,
      precedence: 10,
    };
    const updateMask = {
      paths: ['precedence'],
    };

    const [response] = await client.updateAssignment({
      assignment,
      updateMask,
    });

    console.log(`Updated assignment: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the assignment and reservation exist and that the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateAssignment request failed for assignment ${assignmentId} in reservation ${reservationId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END bigqueryreservation_v1_reservationservice_assignment_update]

module.exports = { updateAssignment };