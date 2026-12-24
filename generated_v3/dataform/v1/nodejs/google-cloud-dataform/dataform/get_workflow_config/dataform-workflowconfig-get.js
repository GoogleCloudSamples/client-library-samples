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

// [START dataform_v1_dataform_workflowconfig_get]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Retrieves a workflow configuration from a Dataform repository.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Dataform repository.
 * @param {string} locationId - The Google Cloud region where the Dataform repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Dataform repository. Use lowercase letters, numbers, and hyphens.
 * @param {string} workflowConfigId - The ID of the workflow configuration to fetch. Use lowercase letters, numbers, and hyphens.
 */
async function getWorkflowConfig(projectId, locationId, repositoryId, workflowConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workflowConfigs/${workflowConfigId}`;

    const request = {
      name,
    };

    const [response] = await client.getWorkflowConfig(request);

    console.log(`Workflow configuration retrieved: ${response.name}`);
    console.log(`Release configuration: ${response.releaseConfig}`);
    if (response.cronSchedule) {
      console.log(`Cron schedule: ${response.cronSchedule}`);
    }

    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Workflow configuration not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while accessing workflow configuration: ${err.message}`);
    } else {
      console.error(`Error retrieving workflow configuration: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getWorkflowConfig };
// [END dataform_v1_dataform_workflowconfig_get]