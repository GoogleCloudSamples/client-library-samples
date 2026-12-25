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

// [START securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodule_get]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

const client = new SecurityCenterManagementClient();

/**
 * Use the getEffectiveEventThreatDetectionCustomModule method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} effectiveEventThreatDetectionCustomModuleId - The ID of the effective Event Threat Detection custom module (for example, 'module123').
 */
async function getEffectiveEventThreatDetectionCustomModule(projectId, locationId, effectiveEventThreatDetectionCustomModuleId) {
  try {
    // Construct the resource name for the effective Event Threat Detection custom module.
    const name = `projects/${projectId}/locations/${locationId}/effectiveEventThreatDetectionCustomModules/${effectiveEventThreatDetectionCustomModuleId}`;

    const [response] = await client.getEffectiveEventThreatDetectionCustomModule({
      name,
    });

    console.log(`Effective Event Threat Detection custom module: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Enablement state: ${response.enablementState}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the effective Event Threat Detection custom module exists and that the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetEffectiveEventThreatDetectionCustomModule request failed for module ${effectiveEventThreatDetectionCustomModuleId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodule_get]

module.exports = { getEffectiveEventThreatDetectionCustomModule };