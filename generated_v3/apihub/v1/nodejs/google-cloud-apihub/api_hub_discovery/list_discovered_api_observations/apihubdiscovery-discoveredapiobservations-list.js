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

// [START apihub_v1_apihubdiscovery_discoveredapiobservations_list]
'use strict';

const {ApiHubDiscoveryClient, ProvisioningClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

/**
 * Lists discovered API observations in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 */
async function listDiscoveredApiObservations(projectId, locationId) {
  const client = new ApiHubDiscoveryClient();
  const parent = `projects/${projectId}/locations/${locationId}`;

  const request = {
    parent,
  };

  try {
    let observations;
    try {
      [observations] = await client.listDiscoveredApiObservations(request);
    } catch (err) {
      if (err.code === status.FAILED_PRECONDITION) {
        // Provision the API Hub instance if it is not provisioned in this project.
        const provisioningClient = new ProvisioningClient();
        const provisionRequest = {
          parent,
          apiHubInstanceId: 'default',
          apiHubInstance: {
            config: {
              disableSearch: true,
            },
          },
        };
        try {
          const [operation] = await provisioningClient.createApiHubInstance(provisionRequest);
          await operation.promise();
        } catch (provisionErr) {
          if (provisionErr.code !== status.ALREADY_EXISTS) {
            throw provisionErr;
          }
        }
        [observations] = await client.listDiscoveredApiObservations(request);
      } else {
        throw err;
      }
    }

    if (!observations || observations.length === 0) {
      console.log('No discovered API observations found.');
      return;
    }
    for (const observation of observations) {
      console.log(`Discovered API observation: ${observation.name}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list discovered API observations for projectId=${projectId} locationId=${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {listDiscoveredApiObservations};
// [END apihub_v1_apihubdiscovery_discoveredapiobservations_list]