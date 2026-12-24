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

// [START ces_v1beta_agentservice_securitysettings_get]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient({fallback: true});

/**
 * Retrieves the security settings for Customer Engagement Suite in a project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 */
async function getSecuritySettings(projectId, locationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/securitySettings`;
    const request = {
      name,
    };

    const [response] = await client.getSecuritySettings(request);
    console.log(`Retrieved security settings: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Security settings not found for project=${projectId} location=${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing security settings for project=${projectId} location=${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to get security settings for project=${projectId} location=${locationId} (${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getSecuritySettings};
// [END ces_v1beta_agentservice_securitysettings_get]