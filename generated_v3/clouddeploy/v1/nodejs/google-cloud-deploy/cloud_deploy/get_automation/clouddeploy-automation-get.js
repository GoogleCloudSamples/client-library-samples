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

// [START clouddeploy_v1_clouddeploy_automation_get]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Retrieves a Cloud Deploy automation for a delivery pipeline.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} automationId - The ID of the Cloud Deploy automation to retrieve.
 * @param {string} locationId - The Google Cloud region where the Cloud Deploy resources reside (for example, 'us-central1').
 * @param {string} deliveryPipelineId - The ID of the Cloud Deploy delivery pipeline.
 */
async function getAutomation(projectId, automationId, locationId, deliveryPipelineId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/deliveryPipelines/${deliveryPipelineId}/automations/${automationId}`;

    const [automation] = await client.getAutomation({name});

    console.log(`Retrieved automation: ${automation.name}`);
    if (automation.createTime && automation.createTime.seconds) {
      console.log(`Create time: ${new Date(Number(automation.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Service account: ${automation.serviceAccount}`);
    console.log(`Suspended: ${automation.suspended}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Automation not found (projectId=${projectId}, locationId=${locationId}, deliveryPipelineId=${deliveryPipelineId}, automationId=${automationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing automation (projectId=${projectId}, locationId=${locationId}, deliveryPipelineId=${deliveryPipelineId}, automationId=${automationId}): ${err.message}`);
    } else {
      console.error(`error: getAutomation failed (projectId=${projectId}, locationId=${locationId}, deliveryPipelineId=${deliveryPipelineId}, automationId=${automationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAutomation };
// [END clouddeploy_v1_clouddeploy_automation_get]