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

// [START bigqueryreservation_v1_reservationservice_move_assignment]

const {ReservationServiceClient} = require('@google-cloud/bigquery-reservation');
const {status} = require('@grpc/grpc-js');

const client = new ReservationServiceClient();

/**
 * Use the moveAssignment method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The BigQuery location of the reservation and assignment.
 * @param {string} sourceReservationId - The caller-chosen ID of the source BigQuery reservation from which the assignment is being moved.
 * @param {string} assignmentId - The server-generated ID of the BigQuery reservation assignment to move. Read from an existing assignment resource.
 * @param {string} destinationReservationId - The caller-chosen ID of the target BigQuery reservation to move the assignment into.
 */
async function moveAssignment(projectId, locationId, sourceReservationId, assignmentId, destinationReservationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/reservations/${sourceReservationId}/assignments/${assignmentId}`;
    const destinationId = `projects/${projectId}/locations/${locationId}/reservations/${destinationReservationId}`;

    const request = {
      name,
      destinationId,
    };

    const [response] = await client.moveAssignment(request);
    console.log(`Assignment moved successfully to target reservation: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the assignment and destination reservation exist and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: MoveAssignment request failed for assignment ${assignmentId} in reservation ${sourceReservationId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END bigqueryreservation_v1_reservationservice_move_assignment]

module.exports = { moveAssignment };