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

// [START dialogflow_v3_securitysettingsservice_securitysettings_create]

const {SecuritySettingsServiceClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates security settings.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID, such as 'global' or 'us-central1'.
 */
async function createSecuritySettings(projectId, locationId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new SecuritySettingsServiceClient(clientOptions);

    const parent = `projects/${projectId}/locations/${locationId}`;
    const securitySettings = {
      displayName: 'example-security-settings',
      redactionStrategy: 'REDACT_WITH_SERVICE',
      redactionScope: 'REDACT_DISK_STORAGE',
      retentionWindowDays: 30,
    };

    const request = {
      parent,
      securitySettings,
    };

    const [response] = await client.createSecuritySettings(request);
    console.log(`Created security settings: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the security settings do not already exist: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the project and location exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateSecuritySettings request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_securitysettingsservice_securitysettings_create]

module.exports = {createSecuritySettings};