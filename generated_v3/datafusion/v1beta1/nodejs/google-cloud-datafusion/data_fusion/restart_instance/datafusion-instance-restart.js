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

// [START datafusion_v1beta1_datafusion_restart_instance]
'use strict';

const {v1beta1} = require('@google-cloud/data-fusion');

const client = new v1beta1.DataFusionClient();

/**
 * Restarts an existing Cloud Data Fusion instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} instanceId - The ID of the existing Data Fusion instance (for example, 'example-instance').
 */
async function restartInstance(projectId, locationId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const request = {
      name,
    };

    // RestartInstance initiates a long-running operation; await its completion.
    const [operation] = await client.restartInstance(request);
    const [response] = await operation.promise();

    console.log(`Restarted instance: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      console.log(
        `Create Time: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    console.log(`State: ${response.state}`);
    console.log(`Type: ${response.type}`);
    if (response.version) {
      console.log(`Version: ${response.version}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to restart Data Fusion instance ${instanceId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { restartInstance };
// [END datafusion_v1beta1_datafusion_restart_instance]