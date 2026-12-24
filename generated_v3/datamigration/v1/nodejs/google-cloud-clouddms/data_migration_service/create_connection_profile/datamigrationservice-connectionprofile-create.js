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

// [START datamigration_v1_datamigrationservice_connectionprofile_create]

const {DataMigrationServiceClient} = require('@google-cloud/dms');
const {status} = require('@grpc/grpc-js');

const client = new DataMigrationServiceClient();

/**
 * Use the createConnectionProfile method
 *
 * @param {string} connectionProfileId - The caller-chosen identifier for the connection profile to create. Must start with a letter and contain only lowercase letters, digits, and hyphens.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Database Migration Service region or location ID.
 */
async function createConnectionProfile(connectionProfileId, projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const connectionProfile = {
      displayName: 'Example MySQL Connection Profile',
      mysql: {
        host: '10.0.0.1',
        port: 3306,
        username: 'example-user',
        password: 'example-password',
      },
    };

    const request = {
      parent,
      connectionProfileId,
      connectionProfile,
    };

    // Initiate the long-running operation to create the connection profile.
    const [operation] = await client.createConnectionProfile(request);

    // Wait for the operation to complete.
    const [response] = await operation.promise();

    console.log(`Created connection profile: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Error: Verify that the connection profile ID does not conflict with an existing profile: ${err.message}`);
    } else {
      console.error(`Error: createConnectionProfile failed for connection profile ${connectionProfileId} in project ${projectId} and location ${locationId}: ${err.message}`);
    }
  }
}

// [END datamigration_v1_datamigrationservice_connectionprofile_create]

module.exports = { createConnectionProfile };