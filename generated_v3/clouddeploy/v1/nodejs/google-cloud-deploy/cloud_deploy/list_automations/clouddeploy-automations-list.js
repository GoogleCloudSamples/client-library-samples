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

// [START clouddeploy_v1_clouddeploy_automations_list]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Lists automations for a Cloud Deploy delivery pipeline.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region/location ID (for example, 'us-central1').
 * @param {string} deliveryPipelineId - The ID of the DeliveryPipeline (for example, 'example-pipeline').
 */
async function listAutomations(projectId, locationId, deliveryPipelineId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/deliveryPipelines/${deliveryPipelineId}`;
    const request = {
      parent,
    };

    const [automations] = await client.listAutomations(request);

    console.log(`Listed ${automations.length} automation(s):`);
    for (const automation of automations) {
      console.log(`- Name: ${automation.name}`);
      if (automation.createTime) {
        console.log(`  Create Time: ${automation.createTime.seconds}`);
      }
      console.log(`  Description: ${automation.description}`);
      console.log(`  Service Account: ${automation.serviceAccount}`);
      console.log(`  Suspended: ${automation.suspended}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: delivery pipeline not found (projectId=${projectId}, locationId=${locationId}, deliveryPipelineId=${deliveryPipelineId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied listing automations (projectId=${projectId}, locationId=${locationId}, deliveryPipelineId=${deliveryPipelineId}): ${err.message}`);
    } else {
      console.error(`error: failed to list automations (projectId=${projectId}, locationId=${locationId}, deliveryPipelineId=${deliveryPipelineId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listAutomations };
// [END clouddeploy_v1_clouddeploy_automations_list]