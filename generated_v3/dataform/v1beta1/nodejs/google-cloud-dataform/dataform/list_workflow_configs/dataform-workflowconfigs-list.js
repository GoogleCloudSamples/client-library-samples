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

// [START dataform_v1beta1_dataform_workflowconfigs_list]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Use the listWorkflowConfigs method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dataform repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Dataform repository (for example, 'example-repository-id').
 */
async function listWorkflowConfigs(projectId, locationId, repositoryId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

    const [workflowConfigs] = await client.listWorkflowConfigs({
      parent,
    });

    console.log(`Listing workflow configurations for repository: ${repositoryId}`);
    for (const config of workflowConfigs) {
      console.log(`Workflow Config: ${config.name}`);
      console.log(`Release Config: ${config.releaseConfig}`);
      console.log(`Cron Schedule: ${config.cronSchedule}`);
      console.log(`Time Zone: ${config.timeZone}`);
    }

    return workflowConfigs;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Repository was not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`API call failed: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listWorkflowConfigs };
// [END dataform_v1beta1_dataform_workflowconfigs_list]