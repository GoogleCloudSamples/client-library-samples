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

// [START securesourcemanager_v1_securesourcemanager_instance_get]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a Secure Source Manager instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance is located (for example, 'us-central1').
 * @param {string} instanceId - The caller-chosen ID of the Secure Source Manager instance to retrieve.
 */
async function getInstance(projectId, locationId, instanceId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const [instance] = await client.getInstance({name});

    console.log(`Instance name: ${instance.name}`);
    console.log(`Instance state: ${instance.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance not found (project=${projectId}, location=${locationId}, instance=${instanceId})`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, instance=${instanceId})`);
    } else {
      console.error(`error: Failed to retrieve instance (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getInstance };
// [END securesourcemanager_v1_securesourcemanager_instance_get]