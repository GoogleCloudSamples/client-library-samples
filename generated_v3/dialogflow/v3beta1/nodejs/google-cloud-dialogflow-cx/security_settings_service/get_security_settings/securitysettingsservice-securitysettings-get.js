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

'use strict';

// [START dialogflow_v3beta1_securitysettingsservice_securitysettings_get]

const {SecuritySettingsServiceClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves the security settings for a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the security settings reside.
 * @param {string} securitySettingsId - The server-generated ID of the security settings.
 */
async function getSecuritySettings(projectId, locationId, securitySettingsId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new SecuritySettingsServiceClient(clientOptions);

    const name = `projects/${projectId}/locations/${locationId}/securitySettings/${securitySettingsId}`;

    const request = {
      name,
    };

    const [response] = await client.getSecuritySettings(request);

    console.log(`Security settings name: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: Failed to get security settings ${securitySettingsId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_securitysettingsservice_securitysettings_get]

module.exports = { getSecuritySettings };