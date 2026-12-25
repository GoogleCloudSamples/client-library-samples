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

// [START dialogflow_v3beta1_securitysettingsservice_securitysettings_update]

const {SecuritySettingsServiceClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new SecuritySettingsServiceClient();

/**
 * Use the updateSecuritySettings method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dialogflow location ID (for example, 'global' or 'us-central1').
 * @param {string} securitySettingsId - The server-generated ID of the security settings to update, obtained from an existing security settings resource.
 */
async function updateSecuritySettings(projectId, locationId, securitySettingsId) {
  try {
    const securitySettings = {
      name: `projects/${projectId}/locations/${locationId}/securitySettings/${securitySettingsId}`,
      displayName: 'updated_security_settings',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      securitySettings,
      updateMask,
    };

    const [response] = await client.updateSecuritySettings(request);
    console.log(`Updated security settings: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateSecuritySettings request failed for security settings ${securitySettingsId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_securitysettingsservice_securitysettings_update]

module.exports = { updateSecuritySettings };