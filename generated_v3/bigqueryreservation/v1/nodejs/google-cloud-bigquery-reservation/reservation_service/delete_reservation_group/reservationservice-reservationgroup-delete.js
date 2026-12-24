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

// [START bigqueryreservation_v1_reservationservice_reservationgroup_delete]

const {ReservationServiceClient} = require('@google-cloud/bigquery-reservation');
const {status} = require('@grpc/grpc-js');

const client = new ReservationServiceClient();

/**
 * Use the deleteReservationGroup method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The BigQuery location for the reservation group.
 * @param {string} reservationGroupId - The ID of the reservation group to delete.
 */
async function deleteReservationGroup(projectId, locationId, reservationGroupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/reservationGroups/${reservationGroupId}`;

    await client.deleteReservationGroup({name});

    console.log(`Deleted reservation group: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteReservationGroup request failed for reservation group ${reservationGroupId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END bigqueryreservation_v1_reservationservice_reservationgroup_delete]

module.exports = { deleteReservationGroup };