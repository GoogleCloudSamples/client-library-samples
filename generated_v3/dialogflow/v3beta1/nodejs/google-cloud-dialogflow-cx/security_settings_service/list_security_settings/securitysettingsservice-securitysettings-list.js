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

// [START dialogflow_v3beta1_securitysettingsservice_securitysettings_list]

const {SecuritySettingsServiceClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new SecuritySettingsServiceClient();

/**
 * Lists security settings for the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project identifier.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 */
async function listSecuritySettings(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [securitySettings] = await client.listSecuritySettings(request);

    for (const setting of securitySettings) {
      console.log(`Security setting: ${setting.displayName} (${setting.name})`);
    }
    if (securitySettings.length === 0) {
      console.log('No security settings found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListSecuritySettings request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_securitysettingsservice_securitysettings_list]

module.exports = { listSecuritySettings };