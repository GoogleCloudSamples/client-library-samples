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

// [START clouddeploy_v1_clouddeploy_automation_update]

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Use the updateAutomation method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 * @param {string} deliveryPipelineId - The DeliveryPipeline ID.
 * @param {string} automationId - The Automation ID.
 */
async function updateAutomation(projectId, locationId, deliveryPipelineId, automationId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const automation = {
      name: `projects/${projectId}/locations/${locationId}/deliveryPipelines/${deliveryPipelineId}/automations/${automationId}`,
      description: 'Updated automation description',
    };

    const [operation] = await client.updateAutomation({
      updateMask,
      automation,
    });
    const [response] = await operation.promise();

    console.log(`Updated automation: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateAutomation request failed for automation ${automationId} in delivery pipeline ${deliveryPipelineId}, project ${projectId}, location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END clouddeploy_v1_clouddeploy_automation_update]

module.exports = { updateAutomation };