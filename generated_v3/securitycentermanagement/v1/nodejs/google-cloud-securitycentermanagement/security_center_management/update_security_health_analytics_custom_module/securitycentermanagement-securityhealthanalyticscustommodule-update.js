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

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_update]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

const client = new SecurityCenterManagementClient();

/**
 * Use the updateSecurityHealthAnalyticsCustomModule method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} securityHealthAnalyticsCustomModuleId - The ID of the Security Health Analytics custom module to update.
 */
async function updateSecurityHealthAnalyticsCustomModule(projectId, locationId, securityHealthAnalyticsCustomModuleId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/securityHealthAnalyticsCustomModules/${securityHealthAnalyticsCustomModuleId}`;
    const securityHealthAnalyticsCustomModule = {
      name,
      enablementState: 'DISABLED',
    };
    const updateMask = {
      paths: ['enablement_state'],
    };

    const request = {
      securityHealthAnalyticsCustomModule,
      updateMask,
    };

    const [response] = await client.updateSecurityHealthAnalyticsCustomModule(request);

    console.log(`Updated custom module: ${response.name}`);
    console.log(`Enablement state: ${response.enablementState}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateSecurityHealthAnalyticsCustomModule request failed for custom module ${securityHealthAnalyticsCustomModuleId} in location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_update]

module.exports = { updateSecurityHealthAnalyticsCustomModule };