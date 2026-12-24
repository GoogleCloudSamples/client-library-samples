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

// [START vmmigration_v1_vmmigration_datacenterconnectors_list]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Use the listDatacenterConnectors method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} sourceId - The identifier of the VMware migration Source.
 */
async function listDatacenterConnectors(projectId, locationId, sourceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/sources/${sourceId}`;

    const request = {
      parent,
    };

    const [connectors] = await client.listDatacenterConnectors(request);

    if (!connectors || connectors.length === 0) {
      console.log('No datacenter connectors found.');
      return;
    }

    for (const connector of connectors) {
      console.log(`Datacenter Connector name: ${connector.name}`);
      console.log(`State: ${connector.state}`);
      console.log(`Version: ${connector.version}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the migration source exists and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListDatacenterConnectors failed for source ${sourceId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vmmigration_v1_vmmigration_datacenterconnectors_list]

module.exports = { listDatacenterConnectors };