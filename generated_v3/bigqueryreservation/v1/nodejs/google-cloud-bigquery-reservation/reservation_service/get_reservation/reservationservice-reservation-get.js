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

// [START bigqueryreservation_v1_reservationservice_reservation_get]
'use strict';

const {ReservationServiceClient} = require('@google-cloud/bigquery-reservation');
const {status} = require('@grpc/grpc-js');

const client = new ReservationServiceClient();

/**
 * Use the getReservation method
 *
 * @param {string} projectId - The Google Cloud project ID that owns the reservation.
 * @param {string} locationId - The geographic location where the reservation resides (for example, 'US', 'EU', or 'us-central1').
 * @param {string} reservationId - The identifier of the reservation. Caller-chosen during creation; must contain only lowercase alphanumeric characters or dashes, start with a letter, and not end with a dash (up to 64 characters).
 */
async function getReservation(projectId, locationId, reservationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/reservations/${reservationId}`;

    const request = {
      name,
    };

    const [reservation] = await client.getReservation(request);

    console.log(`Reservation Name: ${reservation.name}`);
    console.log(`Slot Capacity: ${reservation.slotCapacity}`);
    console.log(`Edition: ${reservation.edition}`);
    console.log(`Ignore Idle Slots: ${reservation.ignoreIdleSlots}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Reservation not found (projectId=${projectId}, locationId=${locationId}, reservationId=${reservationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing reservation (projectId=${projectId}, locationId=${locationId}, reservationId=${reservationId}): ${err.message}`);
    } else {
      console.error(`error: Error retrieving reservation (projectId=${projectId}, locationId=${locationId}, reservationId=${reservationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getReservation };
// [END bigqueryreservation_v1_reservationservice_reservation_get]