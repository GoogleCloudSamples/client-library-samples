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

// [START datafusion_v1beta1_datafusion_instance_delete]
'use strict';

const {DataFusionClient} = require('@google-cloud/data-fusion');
const {status} = require('@grpc/grpc-js');

const client = new DataFusionClient();

/**
 * Use the deleteInstance method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - The ID of the Data Fusion instance to delete (for example, 'example-instance').
 */
async function deleteInstance(projectId, locationId, instanceId) {
  try {
    const name = client.instancePath(projectId, locationId, instanceId);
    const request = {
      name,
    };

    const [operation] = await client.deleteInstance(request);
    console.log(`Waiting for operation ${operation.name} to complete...`);
    await operation.promise();
    console.log(`Instance deleted successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance does not exist (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Service error during instance deletion (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteInstance };
// [END datafusion_v1beta1_datafusion_instance_delete]