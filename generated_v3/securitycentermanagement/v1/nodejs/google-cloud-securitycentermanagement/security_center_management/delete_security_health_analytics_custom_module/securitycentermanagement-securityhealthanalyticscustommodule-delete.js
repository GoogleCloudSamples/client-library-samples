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

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_delete]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Security Health Analytics custom module.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the custom module, such as 'global'.
 * @param {string} securityHealthAnalyticsCustomModuleId - The server-generated ID of the Security Health Analytics custom module.
 */
async function deleteSecurityHealthAnalyticsCustomModule(
  projectId,
  locationId,
  securityHealthAnalyticsCustomModuleId
) {
  const client = new SecurityCenterManagementClient(
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-securitycentermanagement.googleapis.com`}
      : {}
  );

  const name = `projects/${projectId}/locations/${locationId}/securityHealthAnalyticsCustomModules/${securityHealthAnalyticsCustomModuleId}`;

  const maxRetries = 5;
  let delayMs = 1000;

  for (let attempt = 1; attempt <= maxRetries; attempt++) {
    try {
      await client.deleteSecurityHealthAnalyticsCustomModule({
        name,
      });
      console.log(`Deleted Security Health Analytics custom module: ${name}`);
      return;
    } catch (err) {
      if (err.code === status.NOT_FOUND) {
        console.error(
          `Error: Check that the resource exists and the ID is correct: ${err.message}`
        );
        return;
      }
      // Retry transient backend errors that occur while newly created modules finish propagating.
      if (
        (err.code === status.INTERNAL || err.code === status.UNAVAILABLE) &&
        attempt < maxRetries
      ) {
        await new Promise(resolve => setTimeout(resolve, delayMs));
        delayMs *= 2;
        continue;
      }
      console.error(
        `Error: deleteSecurityHealthAnalyticsCustomModule request failed for custom module ${securityHealthAnalyticsCustomModuleId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
      return;
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_delete]

module.exports = { deleteSecurityHealthAnalyticsCustomModule };