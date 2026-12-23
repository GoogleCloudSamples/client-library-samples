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

// [START securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodule_get]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

const client = new SecurityCenterManagementClient();

/**
 * Use the getEffectiveSecurityHealthAnalyticsCustomModule method
 *
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} effectiveSecurityHealthAnalyticsCustomModuleId - The identifier of the effective Security Health Analytics custom module to retrieve. Read this value from an existing custom module or a list response.
 */
async function getEffectiveSecurityHealthAnalyticsCustomModule(locationId, projectId, effectiveSecurityHealthAnalyticsCustomModuleId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/effectiveSecurityHealthAnalyticsCustomModules/${effectiveSecurityHealthAnalyticsCustomModuleId}`;

    const [response] = await client.getEffectiveSecurityHealthAnalyticsCustomModule({
      name,
    });

    console.log(`Retrieved effective custom module: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Enablement state: ${response.enablementState}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetEffectiveSecurityHealthAnalyticsCustomModule failed for module ${effectiveSecurityHealthAnalyticsCustomModuleId} in project ${projectId} at location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodule_get]

module.exports = { getEffectiveSecurityHealthAnalyticsCustomModule };