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

// [START dialogflow_v3_securitysettingsservice_securitysettings_delete]

const {SecuritySettingsServiceClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes the specified security settings.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the security settings are located.
 * @param {string} securitySettingsId - The server-generated ID of the security settings.
 */
async function deleteSecuritySettings(projectId, locationId, securitySettingsId) {
  const client = new SecuritySettingsServiceClient({
    apiEndpoint:
      locationId === 'global'
        ? 'dialogflow.googleapis.com'
        : `${locationId}-dialogflow.googleapis.com`,
  });

  // Construct the resource name for the target security settings
  const name = `projects/${projectId}/locations/${locationId}/securitySettings/${securitySettingsId}`;

  const request = {
    name,
  };

  try {
    await client.deleteSecuritySettings(request);
    console.log(`Deleted security settings: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteSecuritySettings request failed for security settings ${securitySettingsId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_securitysettingsservice_securitysettings_delete]

module.exports = { deleteSecuritySettings };