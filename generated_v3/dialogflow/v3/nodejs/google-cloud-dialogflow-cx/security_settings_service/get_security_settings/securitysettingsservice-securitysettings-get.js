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

// [START dialogflow_v3_securitysettingsservice_securitysettings_get]
'use strict';

const {SecuritySettingsServiceClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves the specified security settings for Dialogflow CX.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location of the security settings (for example, 'global' or 'us-central1').
 * @param {string} securitySettingsId - The server-generated ID of the SecuritySettings resource (obtained from a CreateSecuritySettings or ListSecuritySettings response).
 */
async function getSecuritySettings(projectId, locationId, securitySettingsId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new SecuritySettingsServiceClient(clientOptions);

  try {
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
        `error: Security settings resource not found (projectId=${projectId}, locationId=${locationId}, securitySettingsId=${securitySettingsId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied accessing security settings (projectId=${projectId}, locationId=${locationId}, securitySettingsId=${securitySettingsId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to retrieve security settings (projectId=${projectId}, locationId=${locationId}, securitySettingsId=${securitySettingsId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getSecuritySettings };
// [END dialogflow_v3_securitysettingsservice_securitysettings_get]