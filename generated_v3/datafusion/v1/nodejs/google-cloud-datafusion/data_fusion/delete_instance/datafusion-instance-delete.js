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

// [START datafusion_v1_datafusion_instance_delete]
'use strict';

const {DataFusionClient} = require('@google-cloud/data-fusion');

const client = new DataFusionClient();

/**
 * Deletes a Cloud Data Fusion instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} instanceId - The identifier of the Data Fusion instance to delete (for example, 'example-instance').
 */
async function deleteInstance(projectId, locationId, instanceId) {
  try {
    const name = client.instancePath(projectId, locationId, instanceId);

    // DeleteInstance is a long-running operation; wait for it to complete.
    const [operation] = await client.deleteInstance({name});
    await operation.promise();

    console.log(`Deleted instance: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete Data Fusion instance ${instanceId} in project ${projectId}, location ${locationId}: ${err.message || err}`,
    );
    throw err;
  }
}

module.exports = { deleteInstance };
// [END datafusion_v1_datafusion_instance_delete]