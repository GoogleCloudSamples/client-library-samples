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

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_get]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

const client = new SecurityCenterManagementClient();

/**
 * Use the getEventThreatDetectionCustomModule method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the custom module, such as 'global' or a supported regional location.
 * @param {string} eventThreatDetectionCustomModuleId - The server-generated identifier of the Event Threat Detection custom module.
 */
async function getEventThreatDetectionCustomModule(projectId, locationId, eventThreatDetectionCustomModuleId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/eventThreatDetectionCustomModules/${eventThreatDetectionCustomModuleId}`;

    const [customModule] = await client.getEventThreatDetectionCustomModule({
      name,
    });

    console.log(`Retrieved Event Threat Detection custom module: ${customModule.name}`);
    console.log(`Display name: ${customModule.displayName}`);
    console.log(`Enablement state: ${customModule.enablementState}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetEventThreatDetectionCustomModule request failed for module ${eventThreatDetectionCustomModuleId} in location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_get]

module.exports = { getEventThreatDetectionCustomModule };