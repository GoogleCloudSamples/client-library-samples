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

// [START clouddeploy_v1_clouddeploy_automation_delete]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Deletes a Cloud Deploy automation resource.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} deliveryPipelineId - The ID of the DeliveryPipeline that owns the Automation.
 * @param {string} automationId - The ID of the Automation to delete.
 * @param {string} locationId - The Google Cloud location (region) of the DeliveryPipeline and Automation, for example 'us-central1'.
 */
async function deleteAutomation(projectId, deliveryPipelineId, automationId, locationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/deliveryPipelines/${deliveryPipelineId}/automations/${automationId}`;

    // Initiates the long-running operation to delete the automation
    const [operation] = await client.deleteAutomation({name});

    // Waits for the operation to complete
    await operation.promise();

    console.log(`Deleted automation: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: automation not found (projectId=${projectId}, locationId=${locationId}, deliveryPipelineId=${deliveryPipelineId}, automationId=${automationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting automation (projectId=${projectId}, locationId=${locationId}, deliveryPipelineId=${deliveryPipelineId}, automationId=${automationId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete automation (projectId=${projectId}, locationId=${locationId}, deliveryPipelineId=${deliveryPipelineId}, automationId=${automationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAutomation };
// [END clouddeploy_v1_clouddeploy_automation_delete]