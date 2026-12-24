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

// [START run_v2_instances_instance_delete]
'use strict';

const {InstancesClient} = require('@google-cloud/run');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Cloud Run instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance is located (for example, 'us-central1').
 * @param {string} instanceId - The identifier of the Cloud Run instance to delete.
 */
async function deleteInstance(projectId, locationId, instanceId) {
  // Cloud Run API v2 requires regional endpoints.
  const client = new InstancesClient({
    apiEndpoint: `${locationId}-run.googleapis.com`,
  });

  const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

  try {
    // DeleteInstance is a long-running operation; wait for it to complete.
    const [operation] = await client.deleteInstance({name});
    const [response] = await operation.promise();

    const resourceId = response && response.name ? response.name : name;
    console.log(`Resource ID: ${resourceId}`);
    if (response && response.createTime && response.createTime.seconds) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    if (response && response.uid) {
      console.log(`UID: ${response.uid}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: instance not found (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting instance (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete instance (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {deleteInstance};
// [END run_v2_instances_instance_delete]