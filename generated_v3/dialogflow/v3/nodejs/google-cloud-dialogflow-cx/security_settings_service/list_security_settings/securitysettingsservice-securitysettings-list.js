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

// [START dialogflow_v3_securitysettingsservice_securitysettings_list]

const {SecuritySettingsServiceClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Lists security settings for a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or 'global' where the security settings are located.
 */
async function listSecuritySettings(projectId, locationId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new SecuritySettingsServiceClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [settings] = await client.listSecuritySettings(request);
    for (const setting of settings) {
      console.log(`Security setting: ${setting.name}`);
      console.log(`Display name: ${setting.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the location exists and the project ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListSecuritySettings failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_securitysettingsservice_securitysettings_list]

module.exports = { listSecuritySettings };