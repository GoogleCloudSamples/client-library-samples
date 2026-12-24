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

// [START bigqueryreservation_v1_reservationservice_reservationgroup_get]
'use strict';

const {ReservationServiceClient} = require('@google-cloud/bigquery-reservation');
const {status} = require('@grpc/grpc-js');

const client = new ReservationServiceClient();

/**
 * Use the getReservationGroup method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or multi-region, for example, 'US', 'EU', 'us-central1').
 * @param {string} reservationGroupId - The ID of the reservation group. Must contain only lowercase alphanumeric characters or dashes, start with a letter, not end with a dash, and have a maximum length of 64 characters.
 */
async function getReservationGroup(projectId, locationId, reservationGroupId) {
  const name = `projects/${projectId}/locations/${locationId}/reservationGroups/${reservationGroupId}`;

  try {
    const request = {
      name,
    };

    const [reservationGroup] = await client.getReservationGroup(request);
    console.log(`Reservation group retrieved: ${reservationGroup.name}`);
    return reservationGroup;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Reservation group not found: ${name}`);
    } else {
      console.error(`error: API error retrieving reservation group ${name}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getReservationGroup };
// [END bigqueryreservation_v1_reservationservice_reservationgroup_get]