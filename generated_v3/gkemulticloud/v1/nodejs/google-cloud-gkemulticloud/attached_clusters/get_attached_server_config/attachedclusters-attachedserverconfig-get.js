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

// [START gkemulticloud_v1_attachedclusters_attachedserverconfig_get]
'use strict';

const {AttachedClustersClient} = require('@google-cloud/gkemulticloud');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves the server configuration for attached clusters in a given location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for which to retrieve the attached server configuration (for example, 'us-west1').
 */
async function getAttachedServerConfig(projectId, locationId) {
  const client = new AttachedClustersClient({
    apiEndpoint: `${locationId}-gkemulticloud.googleapis.com`,
  });
  try {
    const name = `projects/${projectId}/locations/${locationId}/attachedServerConfig`;
    const request = {
      name,
    };

    const [response] = await client.getAttachedServerConfig(request);
    console.log(`Attached server configuration name: ${response.name}`);
    if (response.validVersions) {
      for (const validVersion of response.validVersions) {
        console.log(`Supported Kubernetes version: ${validVersion.version}`);
      }
    }
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Attached server configuration not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing server configuration: ${err.message}`);
    } else {
      console.error(`Failed to retrieve attached server configuration: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAttachedServerConfig };
// [END gkemulticloud_v1_attachedclusters_attachedserverconfig_get]