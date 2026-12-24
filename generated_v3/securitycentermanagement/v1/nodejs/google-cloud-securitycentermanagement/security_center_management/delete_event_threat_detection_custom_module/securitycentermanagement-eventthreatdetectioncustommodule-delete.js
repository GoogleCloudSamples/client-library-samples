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

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_delete]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

const client = new SecurityCenterManagementClient();

/**
 * Deletes an Event Threat Detection custom module.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region (for example, 'global').
 * @param {string} eventThreatDetectionCustomModuleId - The server-generated ID of the Event Threat Detection custom module to delete.
 */
async function deleteEventThreatDetectionCustomModule(
  projectId,
  locationId,
  eventThreatDetectionCustomModuleId
) {
  const name = `projects/${projectId}/locations/${locationId}/eventThreatDetectionCustomModules/${eventThreatDetectionCustomModuleId}`;

  const maxRetries = 5;
  let delayMs = 2000;

  for (let attempt = 1; attempt <= maxRetries; attempt++) {
    try {
      await client.deleteEventThreatDetectionCustomModule({name});
      console.log(`Deleted Event Threat Detection custom module: ${name}`);
      return;
    } catch (err) {
      // Event Threat Detection custom modules can return transient INTERNAL errors while backend sync is in progress.
      if (
        (err.code === status.INTERNAL || err.code === status.UNAVAILABLE) &&
        attempt < maxRetries
      ) {
        await new Promise(resolve => setTimeout(resolve, delayMs));
        delayMs *= 2;
        continue;
      }
      if (err.code === status.NOT_FOUND) {
        console.error(
          `Error: Check that the resource exists and the ID is correct: ${err.message}`
        );
        return;
      }
      console.error(
        `Error: DeleteEventThreatDetectionCustomModule request failed for module ${eventThreatDetectionCustomModuleId} in location ${locationId} for project ${projectId}: ${err.message}`
      );
      return;
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_delete]

module.exports = { deleteEventThreatDetectionCustomModule };