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

// [START sqladmin_v1_sqlconnectservice_connectsettings_get]
'use strict';

const {SqlConnectServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlConnectServiceClient({fallback: 'rest'});

/**
 * Retrieves connect settings for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID (caller-chosen during creation, excluding the project ID).
 */
async function getConnectSettings(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    // Retrieve connectivity settings for the specified instance
    const [response] = await client.getConnectSettings(request);

    console.log(`Database version: ${response.databaseVersion}`);
    console.log(`Region: ${response.region}`);
    if (response.ipAddresses) {
      for (const ip of response.ipAddresses) {
        console.log(`IP address: ${ip.ipAddress} (${ip.type})`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND || err.code === 404) {
      console.error(`error: Instance ${instanceId} not found in project ${projectId}.`);
    } else if (err.code === status.PERMISSION_DENIED || err.code === 403) {
      console.error(`error: Permission denied while accessing instance ${instanceId} in project ${projectId}.`);
    } else {
      console.error(`error: Failed to retrieve connect settings for instance ${instanceId} in project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getConnectSettings };
// [END sqladmin_v1_sqlconnectservice_connectsettings_get]