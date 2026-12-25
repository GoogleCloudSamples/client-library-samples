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

// [START securitycentermanagement_v1_securitycentermanagement_descendanteventthreatdetectioncustommodules_list]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

const client = new SecurityCenterManagementClient();

/**
 * Use the listDescendantEventThreatDetectionCustomModules method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for Security Center Management (for example, 'global' or 'us-central1').
 */
async function listDescendantEventThreatDetectionCustomModules(projectId, locationId) {
  const parent = `projects/${projectId}/locations/${locationId}`;

  try {
    const request = {
      parent,
    };

    const [modules] =
      await client.listDescendantEventThreatDetectionCustomModules(request);

    for (const customModule of modules) {
      console.log(`Custom module: ${customModule.name}`);
      console.log(`Display name: ${customModule.displayName}`);
      console.log(`Enablement state: ${customModule.enablementState}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the account has sufficient permissions: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListDescendantEventThreatDetectionCustomModules request failed for parent ${parent} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_descendanteventthreatdetectioncustommodules_list]

module.exports = { listDescendantEventThreatDetectionCustomModules };