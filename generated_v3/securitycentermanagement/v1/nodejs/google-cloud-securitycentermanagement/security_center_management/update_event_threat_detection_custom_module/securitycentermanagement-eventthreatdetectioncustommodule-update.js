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

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_update]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

const client = new SecurityCenterManagementClient();

/**
 * Updates an Event Threat Detection custom module.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location (for example, 'global').
 * @param {string} eventThreatDetectionCustomModuleId - The ID of the Event Threat Detection custom module to update.
 */
async function updateEventThreatDetectionCustomModule(projectId, locationId, eventThreatDetectionCustomModuleId) {
  try {
    const eventThreatDetectionCustomModule = {
      name: `projects/${projectId}/locations/${locationId}/eventThreatDetectionCustomModules/${eventThreatDetectionCustomModuleId}`,
      displayName: 'updated_custom_module',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updateEventThreatDetectionCustomModule({
      eventThreatDetectionCustomModule,
      updateMask,
    });

    console.log(`Updated Event Threat Detection custom module: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the custom module exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: UpdateEventThreatDetectionCustomModule failed for module ${eventThreatDetectionCustomModuleId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_update]

module.exports = { updateEventThreatDetectionCustomModule };