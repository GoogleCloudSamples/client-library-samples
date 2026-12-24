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

// [START bigqueryreservation_v1_reservationservice_iampolicy_get]

const {ReservationServiceClient} = require('@google-cloud/bigquery-reservation');
const {status} = require('@grpc/grpc-js');

const client = new ReservationServiceClient();

/**
 * Use the getIamPolicy method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location where the reservation is located.
 * @param {string} reservationId - The ID of the BigQuery reservation.
 */
async function getIamPolicy(projectId, locationId, reservationId) {
  try {
    const resource = `projects/${projectId}/locations/${locationId}/reservations/${reservationId}`;

    const [policy] = await client.getIamPolicy({
      resource,
    });

    console.log(`Retrieved IAM policy for resource: ${resource}`);
    console.log(`Policy version: ${policy.version}`);
    if (policy.bindings && policy.bindings.length > 0) {
      for (const binding of policy.bindings) {
        console.log(`Role: ${binding.role}`);
        for (const member of binding.members || []) {
          console.log(`  Member: ${member}`);
        }
      }
    } else {
      console.log('No bindings present in the IAM policy.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the caller has sufficient permissions to view the IAM policy: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetIamPolicy request failed for reservation ${reservationId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END bigqueryreservation_v1_reservationservice_iampolicy_get]

module.exports = { getIamPolicy };