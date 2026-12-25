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

// [START datafusion_v1_datafusion_instance_update]
'use strict';

const {DataFusionClient} = require('@google-cloud/data-fusion');
const {status} = require('@grpc/grpc-js');

const client = new DataFusionClient();

/**
 * Updates labels on an existing Cloud Data Fusion instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} instanceId - The ID of the Data Fusion instance to update.
 */
async function updateInstance(projectId, locationId, instanceId) {
  try {
    const instance = {
      name: `projects/${projectId}/locations/${locationId}/instances/${instanceId}`,
      labels: {
        env: 'test',
      },
    };

    // UpdateInstance is a long-running operation.
    const [operation] = await client.updateInstance({
      instance,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Updated instance: ${response.name}`);
    if (response.displayName) {
      console.log(`Display name: ${response.displayName}`);
    }
    if (response.labels) {
      console.log(`Labels: ${JSON.stringify(response.labels)}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Instance ${instanceId} not found in project ${projectId}, location ${locationId}: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument for instance ${instanceId} in project ${projectId}, location ${locationId}: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Precondition failed for instance ${instanceId} in project ${projectId}, location ${locationId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to update instance ${instanceId} in project ${projectId}, location ${locationId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateInstance };
// [END datafusion_v1_datafusion_instance_update]