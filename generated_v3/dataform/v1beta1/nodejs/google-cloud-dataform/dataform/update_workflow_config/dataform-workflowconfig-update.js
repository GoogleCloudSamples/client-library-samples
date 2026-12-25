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

// [START dataform_v1beta1_dataform_workflowconfig_update]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Updates a Dataform workflow configuration.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Dataform repository.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1') hosting the Dataform repository.
 * @param {string} repositoryId - The ID of the Dataform repository containing the workflow config.
 * @param {string} workflowConfigId - The ID of the WorkflowConfig resource to update.
 */
async function updateWorkflowConfig(projectId, locationId, repositoryId, workflowConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workflowConfigs/${workflowConfigId}`;
    const [existing] = await client.getWorkflowConfig({ name });

    const workflowConfig = {
      name,
      releaseConfig: existing.releaseConfig,
      timeZone: 'America/New_York',
    };
    const updateMask = {
      paths: ['time_zone'],
    };

    const request = {
      workflowConfig,
      updateMask,
    };

    const [response] = await client.updateWorkflowConfig(request);
    console.log(`Updated workflow config: ${response.name}`);
    console.log(`Time zone: ${response.timeZone}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Workflow config not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateWorkflowConfig };
// [END dataform_v1beta1_dataform_workflowconfig_update]