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

// [START apihub_v1_provisioning_apihubinstance_get]
'use strict';

const {ProvisioningClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves details of an API Hub instance in a Google Cloud project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (for example, 'us-central1').
 * @param {string} apiHubInstanceId - The identifier of the API Hub instance.
 */
async function getApiHubInstance(projectId, locationId, apiHubInstanceId) {
  const client = new ProvisioningClient();

  const name = `projects/${projectId}/locations/${locationId}/apiHubInstances/${apiHubInstanceId}`;

  try {
    const [instance] = await client.getApiHubInstance({name});

    console.log(`Instance: ${instance.name}`);
    console.log(`State: ${instance.state}`);
    console.log(
      `Create time: ${instance.createTime ? instance.createTime.seconds : 'N/A'}`
    );
    return instance;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`API Hub instance not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Permission denied accessing API Hub instance: ${err.message}`
      );
    } else {
      console.error(`API error retrieving API Hub instance: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getApiHubInstance};
// [END apihub_v1_provisioning_apihubinstance_get]