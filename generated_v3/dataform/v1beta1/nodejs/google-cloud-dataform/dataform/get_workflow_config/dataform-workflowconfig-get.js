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

// [START dataform_v1beta1_dataform_workflowconfig_get]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Retrieves a workflow configuration from a Dataform repository.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Dataform repository.
 * @param {string} locationId - The Google Cloud region where the Dataform repository is hosted.
 * @param {string} repositoryId - The ID of the existing Dataform repository.
 * @param {string} workflowConfigId - The ID of the existing Dataform workflow configuration to fetch.
 */
async function getWorkflowConfig(projectId, locationId, repositoryId, workflowConfigId) {
  const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workflowConfigs/${workflowConfigId}`;

  try {
    const [workflowConfig] = await client.getWorkflowConfig({name});

    console.log(`Workflow config name: ${workflowConfig.name}`);
    console.log(`Release config: ${workflowConfig.releaseConfig}`);
    console.log(`Cron schedule: ${workflowConfig.cronSchedule}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Workflow config not found: ${name}`);
    } else {
      console.error(`error: Error retrieving workflow config ${name}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getWorkflowConfig};
// [END dataform_v1beta1_dataform_workflowconfig_get]