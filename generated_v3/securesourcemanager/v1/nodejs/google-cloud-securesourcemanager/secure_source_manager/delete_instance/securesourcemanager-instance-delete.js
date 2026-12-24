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

// [START securesourcemanager_v1_securesourcemanager_instance_delete]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Secure Source Manager instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance is located.
 * @param {string} instanceId - The ID of the Secure Source Manager instance to delete.
 */
async function deleteInstance(projectId, locationId, instanceId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    // Initiates the long-running operation to delete the instance
    const [operation] = await client.deleteInstance({name});
    console.log(`Deletion initiated for instance: ${name}`);
    console.log(`Operation: ${operation.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance not found (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed deleting instance (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete instance (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    }
    throw err;
  } finally {
    await client.close();
  }
}

module.exports = { deleteInstance };
// [END securesourcemanager_v1_securesourcemanager_instance_delete]