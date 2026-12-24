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

// [START apihub_v1_apihub_externalapis_list]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Lists external APIs in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 */
async function listExternalApis(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [externalApis] = await client.listExternalApis(request);
    console.log(`Retrieved ${externalApis.length} external API(s).`);
    for (const externalApi of externalApis) {
      console.log(`External API: ${externalApi.name}`);
      console.log(`Display Name: ${externalApi.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to list external APIs for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listExternalApis };
// [END apihub_v1_apihub_externalapis_list]