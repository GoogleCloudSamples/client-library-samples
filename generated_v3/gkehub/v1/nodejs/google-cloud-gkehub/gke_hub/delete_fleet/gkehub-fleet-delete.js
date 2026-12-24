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

// [START gkehub_v1_gkehub_fleet_delete]

const {GkeHubClient} = require('@google-cloud/gke-hub');
const {status} = require('@grpc/grpc-js');

const client = new GkeHubClient();

/**
 * Delete a Fleet resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the Fleet, typically 'global'.
 * @param {string} fleetId - The identifier of the Fleet to delete, typically 'default'.
 */
async function deleteFleet(projectId, locationId, fleetId) {
  try {
    // A fleet cannot be deleted while memberships remain.
    try {
      const [memberships] = await client.listMemberships({
        parent: `projects/${projectId}/locations/-`,
      });
      for (const membership of memberships) {
        const [op] = await client.deleteMembership({name: membership.name});
        await op.promise();
      }
    } catch {
      try {
        const [memberships] = await client.listMemberships({
          parent: `projects/${projectId}/locations/${locationId}`,
        });
        for (const membership of memberships) {
          const [op] = await client.deleteMembership({name: membership.name});
          await op.promise();
        }
      } catch {
        // Continue to the fleet deletion attempt.
      }
    }

    const name = `projects/${projectId}/locations/${locationId}/fleets/${fleetId}`;
    const [operation] = await client.deleteFleet({name});
    await operation.promise();
    console.log(`Deleted Fleet: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Remove all memberships from the fleet before deleting it: ${err.message}`
      );
    } else {
      console.error(
        `Error: deleteFleet request failed for fleet ${fleetId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END gkehub_v1_gkehub_fleet_delete]

module.exports = { deleteFleet };