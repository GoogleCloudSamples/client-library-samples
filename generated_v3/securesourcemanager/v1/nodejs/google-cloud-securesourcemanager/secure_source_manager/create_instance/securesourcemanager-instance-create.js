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

// [START securesourcemanager_v1_securesourcemanager_instance_create]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a Secure Source Manager instance in the specified project and location.
 *
 * @param {string} instanceId - The unique identifier for the instance.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 */
async function createInstance(instanceId, projectId, locationId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const instance = {
      labels: {
        environment: 'example-environment',
      },
    };

    const [operation] = await client.createInstance({
      parent,
      instanceId,
      instance,
    });

    console.log(`Waiting for operation ${operation.name} to complete...`);
    const [response] = await operation.promise();

    console.log(`Instance Name: ${response.name}`);
    if (response.createTime && response.createTime.seconds !== undefined) {
      console.log(`Create Time: ${response.createTime.seconds}`);
    }
    if (response.state !== undefined) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Instance '${instanceId}' already exists in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied creating instance '${instanceId}' in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create instance '${instanceId}' in projects/${projectId}/locations/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createInstance };
// [END securesourcemanager_v1_securesourcemanager_instance_create]