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

// [START bigqueryreservation_v1_reservationservice_reservationgroup_create]
'use strict';

const {ReservationServiceClient} = require('@google-cloud/bigquery-reservation');

const client = new ReservationServiceClient();

/**
 * Creates a BigQuery reservation group.
 *
 * @param {string} reservationGroupId - The caller-assigned identifier for the reservation group (for example, 'example-reservation-group').
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The BigQuery location (for example, 'US', 'EU', or 'us-central1').
 */
async function createReservationGroup(reservationGroupId, projectId, locationId) {
  const parent = `projects/${projectId}/locations/${locationId}`;
  const reservationGroup = {};

  const request = {
    parent,
    reservationGroupId,
    reservationGroup,
  };

  try {
    const [response] = await client.createReservationGroup(request);
    console.log(`Created reservation group: ${response.name}`);
  } catch (err) {
    console.error(
      `error: createReservationGroup failed for project=${projectId}, location=${locationId}, reservationGroupId=${reservationGroupId}:`,
      err
    );
    throw err;
  }
}

module.exports = { createReservationGroup };
// [END bigqueryreservation_v1_reservationservice_reservationgroup_create]