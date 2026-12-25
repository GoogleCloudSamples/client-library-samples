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

// [START clouddeploy_v1_clouddeploy_deploypolicy_update]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');

const client = new CloudDeployClient();

/**
 * Updates an existing deploy policy or creates it if it does not exist.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} deployPolicyId - The ID of the deploy policy to update.
 */
async function updateDeployPolicy(projectId, locationId, deployPolicyId) {
  try {
    const deployPolicy = {
      name: `projects/${projectId}/locations/${locationId}/deployPolicies/${deployPolicyId}`,
      description: 'Updated deploy policy description',
      selectors: [
        {
          deliveryPipeline: {
            id: '*',
          },
        },
      ],
      rules: [
        {
          rolloutRestriction: {
            id: 'restriction-rule',
            actions: ['ADVANCE'],
            timeWindows: {
              timeZone: 'UTC',
              oneTimeWindows: [
                {
                  startDate: {year: 2099, month: 1, day: 1},
                  startTime: {hours: 0, minutes: 0},
                  endDate: {year: 2099, month: 1, day: 2},
                  endTime: {hours: 0, minutes: 0},
                },
              ],
            },
          },
        },
      ],
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateDeployPolicy({
      deployPolicy,
      updateMask,
      allowMissing: true,
    });

    const [response] = await operation.promise();
    console.log(`Updated deploy policy: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to update deploy policy (projectId=${projectId}, locationId=${locationId}, deployPolicyId=${deployPolicyId}, code=${err.code || 'UNKNOWN'}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {updateDeployPolicy};
// [END clouddeploy_v1_clouddeploy_deploypolicy_update]