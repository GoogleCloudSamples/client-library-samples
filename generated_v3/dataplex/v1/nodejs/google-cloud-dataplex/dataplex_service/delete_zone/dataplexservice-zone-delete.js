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

// [START dataplex_v1_dataplexservice_zone_delete]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Deletes a Dataplex zone.
 *
 * @param {string} locationId - The Google Cloud region where the Dataplex lake and zone reside (for example, 'us-central1').
 * @param {string} lakeId - The identifier of the parent Dataplex lake (for example, 'example-lake').
 * @param {string} zoneId - The identifier of the Dataplex zone to delete (for example, 'example-zone').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteZone(locationId, lakeId, zoneId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}`;

    // DeleteZone is a long-running operation.
    // Ensure all assets within the zone are deleted prior to invocation.
    const [operation] = await client.deleteZone({
      name,
    });

    await operation.promise();
    console.log(`Zone deleted successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Zone not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Precondition failed: ${err.message}`);
    } else {
      console.error(`Failed to delete zone: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteZone };
// [END dataplex_v1_dataplexservice_zone_delete]