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

// [START vmmigration_v1_vmmigration_source_create]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Use the createSource method
 *
 * @param {string} sourceId - The caller-specified identifier for the migration source.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the migration source will be created.
 */
async function createSource(sourceId, projectId, locationId) {
  try {
    const parent = client.locationPath(projectId, locationId);
    const source = {
      description: 'VMware vCenter source migration',
      labels: {
        environment: 'staging',
      },
      vmware: {
        vcenterIp: '10.0.0.10',
        username: 'example-user@vsphere.local',
        password: 'example-password',
      },
    };

    const [operation] = await client.createSource({
      parent,
      sourceId,
      source,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Migration source created: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the source ID is unique within the location: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CreateSource request failed for source ${sourceId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END vmmigration_v1_vmmigration_source_create]

module.exports = { createSource };