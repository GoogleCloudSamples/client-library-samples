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

// [START bigqueryreservation_v1_reservationservice_assignment_delete]
'use strict';

const {ReservationServiceClient} = require('@google-cloud/bigquery-reservation');
const {status} = require('@grpc/grpc-js');

const client = new ReservationServiceClient();

/**
 * Deletes a BigQuery reservation assignment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The BigQuery location for the reservation (for example, 'US', 'EU', or 'us-central1').
 * @param {string} reservationId - The ID of the reservation containing the assignment.
 * @param {string} assignmentId - The server-generated or assigned ID of the assignment to delete.
 */
async function deleteAssignment(projectId, locationId, reservationId, assignmentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/reservations/${reservationId}/assignments/${assignmentId}`;

    const request = {
      name,
    };

    await client.deleteAssignment(request);
    console.log(`Deleted assignment: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: assignment not found (project=${projectId}, location=${locationId}, reservation=${reservationId}, assignment=${assignmentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting assignment (project=${projectId}, location=${locationId}, reservation=${reservationId}, assignment=${assignmentId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete assignment (project=${projectId}, location=${locationId}, reservation=${reservationId}, assignment=${assignmentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAssignment };
// [END bigqueryreservation_v1_reservationservice_assignment_delete]