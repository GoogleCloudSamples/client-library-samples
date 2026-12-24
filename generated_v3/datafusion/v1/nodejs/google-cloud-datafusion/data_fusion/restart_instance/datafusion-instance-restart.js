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

// [START datafusion_v1_datafusion_restart_instance]
'use strict';

const {DataFusionClient} = require('@google-cloud/data-fusion');
const {status} = require('@grpc/grpc-js');

const client = new DataFusionClient();

/**
 * Restarts a Cloud Data Fusion instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - ID of the Cloud Data Fusion instance to restart (for example, 'example-instance')
 */
async function restartInstance(projectId, locationId, instanceId) {
  const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

  try {
    const request = {
      name,
    };

    // Initiate the long-running restart operation
    const [operation] = await client.restartInstance(request);
    console.log(`Operation started: ${operation.name}`);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();
    console.log(`Instance restarted successfully: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Instance not found at ${name}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Operation rejected due to current instance state: ${err.message}`);
    } else if (err.code) {
      console.error(`API request failed with gRPC status ${err.code}: ${err.message}`);
    } else {
      console.error(`Failed to restart instance: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { restartInstance };
// [END datafusion_v1_datafusion_restart_instance]